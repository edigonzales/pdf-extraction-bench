// Java 25: java DownloadRrb.java --help
import java.security.MessageDigest;
import static java.nio.charset.StandardCharsets.*;

final String header = "RRB;Gruppe;Sollseiten;Testseite;Kurzbezeichnung;URL";

record Rrb(String id, String group, String pages, String title, URI url, String csv) {
    Path file(Path dir) { return dir.resolve("RRB_" + id + ".pdf"); }
}

void main(String[] args) {
    try {
        if (!run(args)) System.exit(1);
    } catch (IOException | IllegalArgumentException e) {
        System.err.println("Fehler: " + e.getMessage());
        System.exit(2);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.exit(130);
    }
}

boolean run(String[] args) throws IOException, InterruptedException {
    Path csv = Path.of("rrb_katalog.csv"), dir = Path.of("rrb");
    String group = null;
    boolean list = false;
    var options = Arrays.asList(args).iterator();
    while (options.hasNext()) {
        String option = options.next();
        switch (option) {
            case "-h", "--help" -> {
                IO.println("""
                    java DownloadRrb.java [--csv rrb_katalog.csv] [-o rrb] [--group NAME] [--list]
                      --list       Nur die Auswahl anzeigen
                      --group      Ortsplanung, Beschwerde, Tabelle, Fussnote, Kurz oder Archiv
                      --csv        Pfad zum UTF-8-Katalog
                      -o, --out    Zielverzeichnis für PDFs und manifest.csv""");
                return true;
            }
            case "--list" -> list = true;
            case "--group", "--csv", "-o", "--out" -> {
                if (!options.hasNext()) throw new IllegalArgumentException("Wert fehlt für " + option);
                String value = options.next();
                if (option.equals("--group")) group = value;
                else if (option.equals("--csv")) csv = Path.of(value);
                else dir = Path.of(value);
            }
            default -> throw new IllegalArgumentException("Unbekannte Option: " + option);
        }
    }
    var all = readCatalog(csv);
    var selected = new ArrayList<Rrb>();
    for (var r : all) if (group == null || group.equals(r.group())) selected.add(r);
    if (selected.isEmpty()) throw new IllegalArgumentException("Keine Treffer. Siehe --help");
    if (list) {
        for (var r : selected)
            System.out.printf("%-10s %-14s %3s S.  %s%n", r.id(), r.group(), r.pages(), r.title());
        return true;
    }

    Files.createDirectories(dir);
    int n = 0, failed = 0;
    for (var r : selected) {
        var file = r.file(dir);
        System.out.printf("[%d/%d] %s %s%n", ++n, selected.size(), r.id(), r.title());
        if (valid(file)) continue;
        for (int attempt = 1, delay = 600; attempt <= 3; attempt++, delay *= 3) {
            Thread.sleep(delay);
            try {
                download(r.url(), file);
                break;
            } catch (IOException e) {
                System.err.printf("%s (Versuch %d/3): %s%n", r.id(), attempt, e.getMessage());
                if (attempt == 3) failed++;
            }
        }
    }
    // Auch bei Gruppenläufen alle bereits vorhandenen Katalogeinträge berücksichtigen.
    var manifest = new StringBuilder("\uFEFF" + header + ";Datei;SHA256\r\n");
    for (var r : all) {
        var file = r.file(dir);
        if (valid(file)) manifest.append(r.csv()).append(';').append(file.getFileName())
                .append(';').append(sha256(file)).append("\r\n");
    }
    Files.writeString(dir.resolve("manifest.csv"), manifest);
    System.out.printf("%d von %d verfügbar, %d Fehler.%n", n - failed, n, failed);
    return failed == 0;
}

List<Rrb> readCatalog(Path csv) throws IOException {
    var lines = Files.readAllLines(csv);
    if (lines.isEmpty() || !lines.getFirst().replace("\uFEFF", "").equals(header))
        throw new IOException("Unerwartete Kopfzeile in " + csv);
    var rows = new ArrayList<Rrb>();
    var ids = new HashSet<String>();
    for (String line : lines.subList(1, lines.size())) {
        if (line.isBlank()) continue;
        // Ein Datensatz pro Zeile, Semikolons in Anführungszeichen bleiben erhalten.
        String[] f = line.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
        for (int i = 0; i < f.length; i++)
            if (f[i].length() >= 2 && f[i].startsWith("\"") && f[i].endsWith("\""))
                f[i] = f[i].substring(1, f[i].length() - 1).replace("\"\"", "\"");
        if (f.length != 6 || !f[0].matches("[0-9]{4}_[0-9]+") || !ids.add(f[0]))
            throw new IOException("Ungültiger oder doppelter Eintrag: " + line);
        URI url = URI.create(f[5]);
        if (!Set.of("https", "http").contains(String.valueOf(url.getScheme())) || url.getHost() == null)
            throw new IOException("Ungültige Download-URL: " + url);
        rows.add(new Rrb(f[0], f[1], f[2], f[4], url, line));
    }
    return rows;
}

void download(URI url, Path file) throws IOException {
    var connection = url.toURL().openConnection();
    connection.setConnectTimeout(60_000);
    connection.setReadTimeout(60_000);
    Path tmp = Files.createTempFile(file.getParent(), file.getFileName().toString(), ".part");
    try {
        try (var in = connection.getInputStream()) {
            long bytes = Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
            long expected = connection.getContentLengthLong();
            if (expected >= 0 && bytes != expected) throw new IOException("Unvollständiger Download");
        }
        if (!valid(tmp)) throw new IOException("Keine vollständige PDF-Datei");
        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
    } finally {
        Files.deleteIfExists(tmp);
    }
}

boolean valid(Path file) throws IOException {
    if (!Files.isRegularFile(file)) return false;
    try (var in = new RandomAccessFile(file.toFile(), "r")) {
        if (in.length() < 10) return false;
        byte[] start = new byte[5];
        in.readFully(start);
        if (!new String(start, US_ASCII).equals("%PDF-")) return false;
        byte[] end = new byte[(int) Math.min(4096, in.length())];
        in.seek(in.length() - end.length);
        in.readFully(end);
        return new String(end, ISO_8859_1).contains("%%EOF");
    }
}

String sha256(Path file) throws IOException {
    try (var in = Files.newInputStream(file)) {
        var digest = MessageDigest.getInstance("SHA-256");
        byte[] block = new byte[65536];
        for (int n; (n = in.read(block)) != -1;) digest.update(block, 0, n);
        return HexFormat.of().formatHex(digest.digest());
    } catch (java.security.NoSuchAlgorithmException e) {
        throw new AssertionError(e);
    }
}
