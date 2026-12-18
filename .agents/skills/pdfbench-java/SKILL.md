---
name: pdfbench-java
description: "Für Java-25-Implementierung, Gradle-Groovy-Build, CLI, Regressionstests und Verifikation in PDF Extraction Bench."
---

## Vorgehen

1. Prüfe `java -version`, vorhandene Builddateien und `./gradlew --version`, sofern vorhanden. Beim initialen Aufbau erzeuge einen echten Wrapper mit einer für Java 25 geeigneten stabilen Gradle-Version. Dokumentiere die Version. Keine selbstgeschriebenen Wrapper-Ersatzskripte.
2. Verwende `settings.gradle` mit `rootProject.name = 'pdf-extraction-bench'` und `build.gradle` mit Java-Toolchain 25 und dem Application-Plugin. Setze den Namen des Startskripts auf `pdfbench`. Pinne Abhängigkeiten. Keine zusätzliche Buildlogik für einzelne Extraktoren ohne konkreten Bedarf.
3. Für Verhaltensänderungen formuliere zuerst einen reproduzierbaren Fehlerfall. Halte den Codepfad von der CLI bis zur Ausgabe kurz. Verwende kleine, aussagekräftige Typen und gewöhnliche Methoden. Isoliere externe Prozesse und native Bibliotheken an den Adaptergrenzen.
4. Verwende kleine lokale Testdaten und temporäre Verzeichnisse für schnelle Tests. Prüfe UTF-8 mit BOM, Anführungszeichen, Umlaute, Semikolon, doppelte IDs, Pfade mit Leerzeichen, Fehlerstatus und Gruppenfilter. Separiere reale Extraktortests von Tests ohne Downloads oder Modelllaufzeiten.
5. Prüfe gezielt mit `./gradlew test --tests '<Testklasse>'` nach Ersetzen des Platzhalters. Führe abschliessend `./gradlew clean test` aus. Bei Änderungen an der CLI prüfe auch `./gradlew run --args="list"` und das über `./gradlew installDist` erzeugte Startskript. Ein erfolgreicher Build allein bestätigt keine PDF-Qualität.

Berichte getestete JDK- und Gradle-Version, ausgeführte Kommandos und ausgelassene Integrationsprüfungen. Bei fehlender Toolchain benenne die konkrete Abhängigkeit und bearbeite die unabhängigen Tests weiter.
