# PDF Extraction Bench – Einstieg

Das Verzeichnis ist als Wurzel eines neuen Git-Repositories gedacht. Der extrahierte Ordner enthält das versteckte Verzeichnis `.agents`. Bei Übernahme in ein vorhandenes Repository bestehende Anweisungen und Ignore-Regeln zusammenführen.

1. Öffne das entpackte Verzeichnis. Initialisiere es bei Bedarf mit `git init`. Starte den Agenten in diesem Verzeichnis.
2. Prüfe mit `java -version` und `java DownloadRrb.java --list` die lokale Java-25-Umgebung und den Katalog. `java DownloadRrb.java` lädt die öffentlichen Originale. Bereits heruntergeladene Dateien können in `rrb/` übernommen werden.
3. Verwende die folgenden Prompts einzeln. Für einen Durchlauf ohne Phasengrenzen steht unten ein Gesamtauftrag.

## Erkennung testen

> Ändere keine Dateien. Welche Projektanweisungen und welche fünf pdfbench-Skills sind in dieser Sitzung verfügbar? Unterscheide automatisch registrierte Skills von Dateien, die du erst im Dateisystem gefunden hast. Nenne den Stack und die drei wichtigsten fachlichen Fehlerrisiken.

Erwartet werden die fünf Namen aus AGENTS.md. Falls das Profil keine automatische Erkennung bietet, dem Prompt «Lies AGENTS.md und öffne die dort genannten passenden SKILL.md direkt» voranstellen. Keine agentenspezifische Konfiguration ist im Paket enthalten.

## P0 – Bestand und lauffähige CLI

> Lies AGENTS.md und den Auftrag. Implementiere nur P0 mit Java 25, Gradle Wrapper, Groovy DSL und der Auswahl und Eingangsprüfung aus F01. Nutze den vorhandenen Downloader. Teste unter anderem eine falsche Seitenzahl, eine fehlende Datei und eine falsche Prüfsumme. Zeige den realen Bestandsbericht, die Tests und dein Review. Noch keine Extraktoren integrieren.

## P1 – Referenzen und Probelauf

> Lies AGENTS.md. Erstelle die unabhängigen Referenzen für den Probelauf vor dessen Bewertung. Implementiere einen vollständigen Durchlauf für 2014/1547, 2015/404, 2026/82 und 2024/260 mit allen drei Kandidaten. Zeige pro Kandidat anhand derselben Stelle, wie Seite, Gliederung und Wortlaut erhalten bleiben. Prüfe nach, ob Fehler als solche ausgewiesen sind. Schliesse mit Tests und Review ab. Keine Gesamtempfehlung aus der Stichprobe.

## P2 – Gesamtvergleich

> Schliesse die offenen Anforderungen F01–F10. Fixiere die übrigen Referenzen vor der Bewertung. Führe den vollständigen Vergleich durch, überprüfe alle erwarteten Kombinationen, erstelle EVALUATION.md und führe einen separaten Review durch. Korrigiere Fehler und wiederhole die betroffenen Prüfungen.

## Gesamtauftrag als Alternative

> Lies AGENTS.md und PDF-EXTRAKTOREN-AUFTRAG.md vollständig. Bearbeite P0 bis P2 aus START.md in einem Durchlauf. Nutze die jeweils passenden Projekt-Skills. Prüfe zuerst die Eingaben, dann den kleinen Probelauf und schliesslich die gesamte Matrix. Setze unabhängige Arbeiten bei Blockern fort. Liefere Code, reproduzierbare Ergebnisse, Empfehlung und abschliessendes Review. Keine Veröffentlichung.
