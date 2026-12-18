# Coding-Auftrag – PDF-Extraktion für Solothurner Regierungsratsbeschlüsse

## 1. Auftrag und Entscheidungsfrage

Baue eine kleine, lokal ausführbare Vergleichsanwendung und führe damit die Evaluation von **Kreuzberg, OpenDataLoader PDF und Docling** durch. Liefere den Code, reproduzierbare Testergebnisse und eine begründete Empfehlung. Ein Gerüst mit drei Adaptern allein genügt nicht.

Der Rechtsdienst des Bau- und Justizdepartements soll später in Open WebUI nach der Praxis des Regierungsrates recherchieren können. Ein Treffer muss zum Original führen und erkennen lassen, wer welche Aussage gemacht hat. Eine korrekt extrahierte Beschwerdebegründung, die unter «Würdigung» landet, wäre ein fachlich schwerwiegender Fehler.

Beantworte anhand der Ergebnisse drei Fragen.

1. Welcher Extraktor liefert die verlässlichste Grundlage für zitierfähige Texte, Gliederung und Fundstellen?
2. Welche Informationen liefert er von sich aus? Welche lassen sich mit einfachen, für alle Kandidaten gleichen Regeln ergänzen? Was bleibt ungeklärt?
3. Reicht ein Extraktor für den gesamten Bestand? Empfiehl eine zweite Verarbeitung nur bei nachgewiesenem Nutzen für erkennbare Problemfälle.

## 2. Eingaben und Abgrenzung

Verwende den vorhandenen Katalog `rrb_katalog.csv` und die mit `DownloadRrb.java` heruntergeladenen Originale. Verwende das Downloadprogramm unverändert, sofern möglich. Die Standardablage ist `rrb/RRB_<Jahr>_<Nummer>.pdf`. Der Katalog ist UTF-8 mit optionaler BOM, Semikolon als Trennzeichen und den Spalten `RRB;Gruppe;Sollseiten;Testseite;Kurzbezeichnung;URL`. Eine vorhandene `rrb/manifest.csv` enthält zusätzlich Dateinamen und SHA-256.

| Hauptgruppe | RRB | Fachlicher Schwerpunkt |
|---|---:|---|
| Ortsplanung | 10 | lange Dokumente, tiefe Gliederung, Seitenwechsel |
| Beschwerde | 8 | Vorbringen, Würdigung und Entscheid auseinanderhalten |
| Tabelle | 5 | Zuordnung von Beträgen, Zeilen und Spalten |
| Fussnote | 7 | Fussnotenzeichen, Fussnotentext und Lesereihenfolge |
| Kurz | 7 | Standardbeschlüsse, ein- und zweiseitige Dokumente |
| Archiv | 5 | ältere Layouts, Zeichensätze und Trennungen |
| **Total** | **42** | **676 Sollseiten, 2009–2026** |

Die Zahlen beschreiben den mitgelieferten Bestand. Ermittle sie beim Lauf aus dem Katalog. Die Gruppen bezeichnen den Testschwerpunkt. Ein RRB kann weitere relevante Merkmale besitzen.

Der Auftrag endet bei der Evaluation der Extraktion. Kein MCP-Server, keine Open-WebUI-Integration, keine Datenbank, kein INTERLIS-Modell, keine Embeddings, kein RAG und keine juristische Interpretation. Die Erhaltung von Rechtszitaten ist zu prüfen. Deren Auflösung gegen BGS oder Fedlex gehört in einen späteren Auftrag.

## 3. Funktionale Anforderungen

### F01 – Bestand prüfen und auswählen

- Unterstütze den Gesamtbestand, eine Gruppe und einzelne RRB-IDs. Lasse zusätzlich die Auswahl eines oder mehrerer Extraktoren zu. Ein Vorschaumodus zeigt die Auswahl ohne Extraktion.
- Prüfe eindeutige IDs, Dateiverfügbarkeit, PDF-Lesbarkeit, SHA-256, physische Seitenzahl und Gültigkeit der Testseite. Vergleiche den Hash mit dem Manifest, sofern vorhanden. Prüfe die Seitenzahl unabhängig von den Kandidaten, beispielsweise mit PDFBox.
- Melde fehlende, geänderte und beschädigte Dateien einzeln. Verarbeite alle übrigen weiter. Alle Kandidaten müssen dieselben Eingabebytes erhalten. Mische keine Ergebnisse verschiedener PDF-Stände.
- Die Testseite ist eine **physische PDF-Seite, gezählt ab 1**. Sie markiert einen Prüfpunkt. Extrahiere immer das ganze Dokument, damit Hierarchie und Seitenübergänge erhalten bleiben.

### F02 – Drei echte Extraktionen durchführen

- Implementiere für jeden Kandidaten einen schmalen Adapter. Prüfe vor der Implementierung die verfügbaren stabilen Versionen, Lizenzen, Schnittstellen und tatsächlich verfügbaren Ausgabeformate. Halte die verwendeten Versionen fest.
- Verwende die bestgeeignete dokumentierte strukturierte Ausgabe des jeweiligen Kandidaten. Nutze für alle dieselben PDFs. Vermeide eine Beschränkung auf Markdown oder reinen Fliesstext, wenn die API mehr Struktur liefert.
- Lege pro Kandidat eine feste, dokumentierte Konfiguration für digital erzeugte RRB fest. Aktiviere die für Gliederung, Layout und Tabellen nötigen Funktionen. Halte Modellgewichte und Laufzeitoptionen fest. Keine Sonderbehandlung einzelner RRB.
- Sichere die native Ausgabe vor der gemeinsamen Verarbeitung. Bei Bibliotheksobjekten ohne serialisierbare Gesamtausgabe sichere die zugänglichen Felder und dokumentiere Verluste.
- Bei fehlenden Fähigkeiten kennzeichne das Merkmal als nicht unterstützt. Bei Fehlern protokolliere Ursache, betroffene Datei und Konfiguration. Ein Ersatzextraktor darf keine Lücken im Ergebnis eines Kandidaten verdecken.

### F03 – Text und Lesereihenfolge erhalten

Prüfe insbesondere folgende Eigenschaften am sichtbaren Original.

- Vollständigkeit von Titel, Datum, Beschlussnummer, Absätzen, Listen, Beschlussziffern und Verteiler.
- Reihenfolge bei eingerückten Absätzen, mehrzeiligen Überschriften, Listen und tabellarischen Passagen.
- Umlaute, «Anführungszeichen», Apostrophe, Ligaturen, § und §§, Gedankenstriche, Minuszeichen, Prozentwerte, Datumsangaben und Schweizer Geldbeträge.
- Trennungen am Zeilen- und Seitenende, echte Bindestriche, doppelte oder ausgelassene Textpassagen sowie mitten im Satz eingefügte Seitenzahlen.
- Erkennbarkeit wiederkehrender Kopf- und Fusszeilen. Bewahre deren Inhalt im Rohresultat. Eine bereinigte Ansicht muss erkennen lassen, was entfernt oder zusammengeführt wurde.

Unterscheide Originalausgabe und abgeleiteten Lesetext. Ändere keine Beträge, Normnummern oder Wörter stillschweigend. Bewahre bei zusammengesetzten Absätzen die Zuordnung der Textteile zu den ursprünglichen Seiten.

### F04 – Gliederung und Abschnittsgrenzen rekonstruieren

- Ermittle, ob Überschriften, Nummerierung, Ebene, übergeordneter Abschnitt und Reihenfolge erkennbar sind. Prüfe auch unnummerierte Titel und über mehrere Zeilen verteilte Überschriften.
- Prüfe, ob der folgende Absatz beim richtigen Abschnitt bleibt und ob ein Seitenwechsel unbeabsichtigt einen neuen Abschnitt eröffnet. Eine Nummer in einer Gesetzesreferenz oder Tabellenzelle darf nicht zur Kapitelnummer werden.
- Prüfe an Beschwerdeentscheiden besonders die Trennung von Parteivorbringen, Stellungnahme der Vorinstanz, Würdigung und Dispositiv. Verwende sichtbare Überschriften als Beleg. Erfinde bei unklarer Zuordnung keine fachliche Rolle.
- Bei Bedarf ergänze eine kleine gemeinsame Regel für nummerierte Überschriften. Weise die Ergebnisse vor und nach dieser Regel getrennt aus. Ein aus der Nummerierung rekonstruierter Elternknoten zählt nicht als native Extraktorleistung.

### F05 – Fundstellen nachweisen

Für einen Texttreffer müssen RRB-ID, Original-URL, physische PDF-Seite beziehungsweise Seitenbereich und soweit vorhanden der vollständige Gliederungspfad abrufbar sein. Gib auch den Textausschnitt aus, damit eine Person die Stelle kontrollieren kann.

- Halte gedruckte Seitennummern getrennt vom physischen Seitenindex.
- Bewahre vorhandene Bounding Boxes mit Seitenbezug, Einheit, Ursprung und gegebenenfalls Rotation. Berechne keine vermeintlich exakten Positionen aus der Textlänge.
- Prüfe anhand ausgewählter Treffer, ob die Fundstelle beim Öffnen des Originals tatsächlich zur betreffenden Passage führt. Bewerte Seitenzuordnung und optionale geometrische Positionierung getrennt.

### F06 – Tabellen und Abrechnungen prüfen

Prüfe auf allen fünf ausgewiesenen Testseiten, ob die Tabellen als solche erkannt werden und ob sich ein Betrag eindeutig seiner Zeile, Spalte und gegebenenfalls Einheit zuordnen lässt. Beurteile auch Zwischensummen, leere Zellen, mehrzeilige Bezeichnungen und negative Werte, soweit vorhanden.

Unterscheide drei Ergebnisse je Prüfwert.

1. Wert und Zuordnung stimmen.
2. Wert ist vorhanden, die Zuordnung ging verloren.
3. Wert fehlt, ist verändert oder einer falschen Position zugeordnet.

Zeige mindestens eine problematische Tabelle im Bericht mit einem direkten Vergleich der Extraktoren, sofern Fehler auftreten. Eine reine Liste richtiger Zahlen genügt für eine korrekte Tabelle nicht.

### F07 – Fussnoten prüfen

Prüfe alle sieben ausgewiesenen Testseiten auf Fussnotenzeichen, zugehörigen Text, Seitenbezug und Zuordnung zur Textstelle. Erfasse separat, wenn der Text zwar vorhanden ist, aber mitten im Fliesstext erscheint oder als Kapitelnummer gelesen wird. Unterscheide echte Fussnoten von wiederkehrenden Fusszeilen.

### F08 – Juristische Zitate erhalten

Prüfe, ob im Original sichtbare Verweise in der richtigen Reihenfolge und vollständig extrahiert werden. Berücksichtige Paragrafen, Artikel, Absätze, Buchstaben, BGS- und SR-Nummern sowie RRB- und Gerichtsverweise, soweit im Bestand vorhanden.

Dokumentiere besonders Verwechslungen wie §/S, 1/l, verschwundene Dezimalpunkte, aufgetrennte Erlassnummern und falsch verbundene Zeilen. Prüfe die Zitate unabhängig von der allgemeinen Textähnlichkeit. Schon eine einzelne falsche Ziffer kann eine Fundstelle unbrauchbar machen.

### F09 – Scans und OCR getrennt behandeln

- Im Katalog ist bisher kein reiner Scan bestätigt. Identifiziere Seiten mit wenig Text und grossem Bildanteil als Kandidaten und prüfe sie visuell. Eine fast leere Schlussseite ist kein Scanbeleg.
- Führe bei bestätigten Bildseiten einen separaten OCR-Versuch durch. Protokolliere Sprache, OCR-Engine und die betroffenen Seiten. Wiederhole den Vergleich am selben Original.
- Falls keine geeigneten Seiten vorliegen, melde «OCR am Originalbestand nicht beurteilt». Optional dürfen rasterisierte Kopien für einen separat ausgewiesenen Funktionstest verwendet werden. Diese zählen nicht zu den 42 Originalen und nicht zur Hauptbewertung.

### F10 – Resultate überprüfen und wiederverwenden

- Erzeuge pro Kandidat und RRB mindestens eine native Ausgabe, ein gemeinsames strukturiertes JSON und eine unkompliziert lesbare Ansicht, beispielsweise Markdown mit Seitenmarken.
- Das gemeinsame Format soll nur die tatsächlich benötigten Informationen abbilden. Die kleinste sinnvolle Einheit ist ein geordneter Text- oder Layoutblock mit Typ, Text, Seitenbezug und optionaler Gliederung, Tabellenstruktur, Fussnotenbeziehung oder Position.
- Halte fest, welche Informationen nativ, abgeleitet, nicht unterstützt oder nicht erkennbar sind. Erhalte unbekannte Werte als solche. Keine künstlichen Platzhalter für Seiten oder Kapitel.
- Die gespeicherten Extraktionen müssen sich erneut auswerten lassen, ohne die PDF-Extraktion wiederholen zu müssen. Überschreibe keine bereits bewerteten Ergebnisse unbemerkt.

## 4. Verbindliche Referenzfälle

Verwende diese Stellen als Einstieg und überprüfe die Angaben vor Übernahme in die Referenz am Original. Die Katalog-Testseite allein reicht bei langen Dokumenten nicht aus.

| RRB | PDF-Seite | Prüfauftrag |
|---|---:|---|
| 2024/260, Solothurn | 1 | Einführung von PBG mit BGS 711.1 und RPG mit SR 700 |
| 2024/260 | 32 | Erhaltung von «§ 9 Abs. 2 PBG», «§ 16 Abs. 3 PBG» und «§ 3 Abs. 2 lit. b nZR» |
| 2024/260 | 168–169 | Ziff. 3.3.18.2 mit Unterziffern .1 und .2, Wechsel von Vorbringen zu Würdigung, Fortsetzung über den Seitenwechsel |
| 2024/260 | 212 | Letzte Seite tatsächlich verarbeitet, kein stiller Abbruch |
| 2024/460, Balsthal | 1, Mitte und 64 | Zweiter Langtext, Gliederung und Ende unabhängig prüfen |
| 2015/404, Hofstetten-Flüh | 2 | Mehrere Geldbeträge derselben Tabellenzeile den richtigen Spalten zuordnen |
| 2011/1298, Sozialhilfe | 2 | Zahlen der Zeilen BBL und Dorneck einschliesslich Spaltenzuordnung |
| 2025/1920, Voranschlag | 2 | Beträge in nebeneinanderliegenden Spalten, wiederholte Werte |
| 2026/82 | 2 | Fussnote zum Schweizerischen Gesundheitsobservatorium |
| 2025/1357 | 1 | Fussnote mit Verweis auf das Bundesblatt |
| 2014/1547 | 1 | Kurzer einseitiger Standardbeschluss, keine erfundene Untergliederung |
| 2009/2370 | 1–4 | Ältestes Dokument, Zeichenqualität, Reihenfolge und Vollständigkeit |

## 5. Wie die Qualität nachgewiesen wird

### 5.1 Referenzdaten unabhängig erstellen

Erstelle eine kleine, versionierte und manuell überprüfbare Referenzdatei, beispielsweise `reference.jsonl`. Verwende die gerenderten Originalseiten als Grundlage. Kein Extraktor, auch PDFBox nicht, gilt als Wahrheit. Ein übereinstimmender Fehler aller drei Kandidaten bleibt sonst unsichtbar.

- Erfasse für alle 42 Beschlüsse mindestens eine konkrete, am Original geprüfte Erwartung auf der Katalog-Testseite. Ordne sie einem Qualitätsmerkmal zu. Die blosse Existenz einer Datei reicht nicht.
- Ergänze die obigen Referenzfälle, mindestens drei überprüfte Tabellenwerte mit Zeilen- und Spaltenbezug pro Tabellendokument sowie mindestens eine Zeichen-Text-Zuordnung pro Fussnotendokument, sofern das Original dies hergibt.
- Prüfe für beide langen Dokumente zusätzlich je einen inneren Abschnitt mit vollständigem Gliederungspfad und die letzte Seite. Berücksichtige bei Beschwerden mindestens einen Übergang zwischen unterschiedlichen Rollen, sofern vorhanden.
- Pro Prüfpunkt genügen ID, RRB-ID, PDF-Hash, Seite, Merkmal, erwarteter Wert oder Beziehung und Prüfmethode. Halte die verwendeten Normalisierungen fest.
- Erstelle und fixiere die Erwartungen vor der vergleichenden Bewertung. Markiere unlesbare oder ungeprüfte Stellen offen. Falls eine visuelle Kontrolle technisch nicht möglich ist, liefere die betroffenen Seiten und eine Prüfliste zur Nachkontrolle. Führe die übrigen Tests weiter und kennzeichne das Urteil als vorläufig.

### 5.2 Vollprüfung und Stichprobe unterscheiden

| Umfang | Messung |
|---|---|
| Alle 42 × 3 Kombinationen | Status, Seitenzahl, leere oder auffällige Seiten, Laufzeit, Warnungen und Fehler |
| Geprüfte Textpassagen | Texttreue anhand von Zeichenfehlern relativ zum Referenztext, Auslassungen und Reihenfolge |
| Geprüfte Gliederungen | Überschrift, richtige Ebene, Elternbezug und Abschnittsgrenze jeweils separat |
| Geprüfte Fundstellen | Treffer auf korrekter physischer Seite und im korrekten Abschnitt |
| Geprüfte Tabellen und Fussnoten | korrekte Zuordnungen im Verhältnis zu den geprüften Zuordnungen |
| Geprüfte Rechtszitate | vollständige korrekte Zitate im Verhältnis zu allen erwarteten Zitaten |

Bei Textvergleichen sind Unicode-NFC und die Vereinheitlichung von Leerraum zulässig. Bewerte weitergehende Bereinigung separat. Erhalte Satzzeichen, Normnummern und Geldbeträge. Stichprobenwerte dürfen nicht als Vollständigkeitsnachweis für alle 676 Seiten erscheinen.

### 5.3 Bewertung und Empfehlung

Berichte für jedes Merkmal absolute Zahlen, Nenner und Ergebnis je Kandidat und Gruppe. Zeige neben dem Gesamtergebnis einen Durchschnitt je Dokument, damit der 212-seitige Beschluss die kurzen Fälle nicht überwiegt. Weise Ausfälle und nicht unterstützte verlangte Merkmale als Lücken aus. Ungeprüfte oder sachlich nicht anwendbare Kriterien erhalten keinen erfundenen Messwert.

Vergleiche zuerst die fachliche Qualität. Die wichtigsten Kriterien sind Texttreue, richtige Seitenzuordnung und Trennung von Parteivorbringen und behördlicher Würdigung. Zeige falsche Beträge, falsche Normnummern, fehlende Seiten und falsch zugeordnete Aussagen einzeln mit Fundstelle. Ein guter Mittelwert darf solche Fehler nicht verdecken.

Empfiehl einen Kandidaten, eine klar begrenzte Kombination oder begründe, weshalb noch keine belastbare Wahl möglich ist. Dokumentiere, welche Fehler sich mit einfachen gemeinsamen Regeln beheben lassen und welche eine fachliche Kontrolle erfordern. Eine Gesamtnote ist optional. Falls verwendet, lege ihre Berechnung vor dem Vergleich offen.

## 6. Technische und nichtfunktionale Vorgaben

- **Java 25, Gradle Wrapper, Groovy DSL** mit `build.gradle` und `settings.gradle`. Java-Toolchain und Zielversion 25. Keine Kotlin DSL. Verwende stabile, festgelegte Abhängigkeitsversionen.
- Eine kleine CLI mit einem Gradle-Projekt genügt. Verwende direkte Java-Anbindungen für Kreuzberg und OpenDataLoader PDF, soweit mit den geprüften Versionen möglich. Für Docling ist ein lokaler Prozess oder Container zulässig. Die Steuerung, das gemeinsame Datenformat und die Auswertung bleiben in Java.
- Keine externe Dokumentenverarbeitung. Bereite nötige Modelle vor dem Messlauf lokal vor. Dokumentiere native Bibliotheken, Plattformanforderungen, Lizenzen, Modellversionen und den Installationsweg. Vermeide implizite Downloads während der Messung.
- Starte mit serieller Ausführung und festen, protokollierten Bedingungen. Trenne Start- und Modellladezeit von der Verarbeitung, soweit messbar. Erfasse Laufzeit pro Dokument, Durchsatz in Seiten pro Sekunde und soweit möglich Peak-RSS inklusive externer Prozesse. Kennzeichne fehlende oder unterschiedliche Messgrenzen. Java-Heap und Gesamt-RSS sind getrennte Grössen.
- Schreibe Fehler je Dokument in die Resultate. Unterstütze einen begrenzten Timeout und das gezielte Wiederholen fehlgeschlagener Fälle. Einzelne Fehler dürfen die übrigen Kombinationen nicht verhindern. Ein unvollständiger Soll-Lauf muss erkennbar mit einem Fehlerstatus enden.
- Halte PDF-Dateien, Modelle und grosse Laufresultate aus Git heraus. Versioniere Quellcode, Gradle Wrapper, Konfiguration, Katalog, kleine Referenzen, Tests und den Ergebnisbericht. Keine produktive Infrastruktur und keine zusätzliche Webanwendung.

## 7. Bedienung und Lieferumfang

Biete sinngemäss folgende Aufrufe an. Dokumentiere abweichende Optionsnamen und die einmalige Vorbereitung im README.

```bash
java DownloadRrb.java
./gradlew clean test
./gradlew run --args="list"
./gradlew run --args="extract --rrb 2024_260 --extractor kreuzberg"
./gradlew run --args="extract --group Tabelle"
./gradlew run --args="extract"
./gradlew run --args="evaluate"
```

Liefere mindestens folgende Artefakte.

| Artefakt | Erwarteter Inhalt |
|---|---|
| `README.md` | Installation, Datenablage, reproduzierbare Aufrufe und Fehlerbehebung |
| `reference.jsonl` oder gleichwertig | nachvollziehbare fachliche Erwartungen mit Fundstellen |
| `results/<lauf>/<extraktor>/<rrb>/` | Rohresultat, gemeinsames JSON und Lesefassung |
| `runs.csv` | eine Zeile pro erwartetem Paar, auch bei Fehlern, mit Status und Messdaten |
| `checks.csv` | Prüfpunkt, Erwartung, Beobachtung, Status und Fundstelle je Kandidat |
| `EVALUATION.md` | Entscheid auf der ersten Seite, Ergebnistabellen, konkrete Fehlerbeispiele, Grenzen und nächste Schritte |

## 8. Ausführung, Review und Abnahme

1. Prüfe zuerst Katalog, verfügbare Laufzeiten und reale API-Fähigkeiten aller Kandidaten. Dokumentiere Abweichungen vom geplanten Vorgehen.
2. Teste die gesamte Kette mit einem kurzen RRB, einem Tabellenfall, einem Fussnotenfall und RRB 2024/260. Kontrolliere frühzeitig, ob die Seitenzuordnung stimmt.
3. Führe den Gesamtvergleich durch. Bei vollständigem Katalog werden **126 Kombinationen** erwartet. Ein fehlgeschlagener Versuch bleibt als solcher in der Tabelle. Keine erfundenen Messwerte und keine Hochrechnung aus dem Probelauf.
4. Teste mindestens CSV mit BOM, fehlendes PDF, einen simulierten Extraktionsfehler, Seitenzählung, verschachtelte Überschriften und die Bewertung falscher Zahlen. Prüfe mit einem Negativtest, dass ein Zitat auf der falschen Seite und ein Betrag in der falschen Spalte als Fehler auffallen.
5. Prüfe in einem abschliessenden Review, ob die Adapter gleich behandelt werden, Rohresultate erhalten bleiben, Fehler im Nenner sichtbar sind und sich jede wesentliche Aussage des Berichts zu einem Original zurückverfolgen lässt. Korrigiere gefundene Fehler und wiederhole betroffene Läufe.
6. Berichte abschliessend, was tatsächlich ausgeführt wurde, welche Versionen verglichen wurden und welche Einschränkungen bestehen. Ist ein Kandidat technisch blockiert, stelle die übrigen Resultate fertig und benenne den konkreten Blocker. Ein Teilergebnis bleibt ausdrücklich ein Teilergebnis.
