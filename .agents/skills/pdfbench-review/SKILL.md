---
name: pdfbench-review
description: "Für einen separaten Review von Code, Tests, Referenzdaten und Benchmark-Aussagen vor Abschluss einer Phase oder einem beauftragten Commit."
---

## Review mit frischem Blick

Prüfe die abgeschlossene Phase in einem eigenen Durchgang. Verwende den Auftrag und die Originaldaten als Massstab. Für diesen Review ist kein zweiter Agent erforderlich.

- Prüfe `git status --short`, `git diff`, `git diff --cached` und neu hinzugekommene Dateien, soweit Git verfügbar ist. Suche nach unnötigen Abstraktionen, fremden Änderungen und generierten Dateien. Prüfe neue Abhängigkeiten auf einen konkreten Zweck.
- Stelle die kleinste relevante Testsequenz auf einem sauberen Build nach. Prüfe einen absichtlich falschen Fall. Eine Überschrift am falschen Elternknoten, ein richtiges Zitat auf der falschen Seite und ein unveränderter Betrag in der Nachbarspalte müssen jeweils auffallen, sobald die zugehörige Bewertung implementiert ist.
- Verfolge eine Erfolgsmeldung und einen Fehler von checks.csv über die abgeleitete und native Ausgabe bis zur Originalseite zurück. Kontrolliere getrennt Seitenbasis, normalisierte Zeichen, Hashes und Abschnittsrolle. Keine Verwechslung von Beschwerdevorbringen und Würdigung.
- Vergleiche Sollmatrix, runs.csv, checks.csv und Bericht. Suche nach fehlenden Paaren, doppelten Versuchen, verschwundenen Fehlern und unterschiedlichen Konfigurationen. Rechne eine Quote von Hand nach. Prüfe, ob eine reine Stichprobe als solche ausgewiesen ist.
- Behebe belegte Mängel im Auftragsumfang. Wiederhole betroffene Tests oder Läufe und korrigiere den Bericht. Bei Änderungen an gemeinsamen Regeln prüfe alle betroffenen Kandidaten.

Schliesse mit konkreten Befunden, behobenen Fehlern, verbleibenden Risiken und ausgeführten Tests ab. Nenne bei Teilaufträgen die bewusst offenen Phasen. Bei beauftragtem Commit prüfe die vorgemerkten Dateien und verwende eine kurze Nachricht mit Zweck und Änderung.
