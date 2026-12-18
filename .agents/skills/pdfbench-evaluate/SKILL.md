---
name: pdfbench-evaluate
description: "Für reproduzierbare Einzel- und Gesamtläufe, Qualitätsmessung, Fehleranalyse und den Ergebnisbericht EVALUATION.md."
---

## Messung

1. Bestimme den Sollumfang aus gewählten IDs und Kandidaten, bevor du Prozesse startest. Halte pro Lauf Revision bzw. Arbeitsstand, PDF-, Katalog- und Referenzhashes, Kandidatenversionen, Modelle, Optionen, Betriebssystem und Ressourcen fest. Verwende eine eigene Laufablage.
2. Starte seriell mit den vier Probedokumenten aus START.md. Im Vollvergleich des ursprünglichen Katalogs sind 42 × 3 = 126 Kombinationen zu erwarten. Prüfe für jedes Paar explizit den Status. Doppelte Versuche erhöhen den Nenner nicht. Halte bei Wiederholungen die Historie fest.
3. Trenne Start und Modellinitialisierung soweit messbar von der Extraktion. Vergleiche Zeiten bei gleicher Parallelität und gleichem Cache-Zustand. Für den Durchsatz verwende verarbeitete Seiten geteilt durch die zugehörige Zeit. Berichte Messgrenzen von Arbeitsspeicher und externen Prozessen.
4. Erzeuge runs.csv und checks.csv gemäss Auftrag. Unterscheide bestanden, fehlgeschlagen, nicht unterstützt, ungeprüft und nicht anwendbar. Für anwendbare geprüfte Erwartungen zählen fehlende Extraktionen und nicht unterstützte Pflichtmerkmale als nicht erfüllt. Weise ungeprüfte Fälle mit Anzahl separat aus. Bei leerem Nenner bleibt die Quote undefiniert.
5. Berichte je Merkmal die Zahl erfüllter Erwartungen geteilt durch alle prüfbaren Erwartungen sowie den ungewichteten Mittelwert der entsprechenden Dokumentquoten. Trenne native und nachbearbeitete Ergebnisse. Für Zeichentreue verwende Editierdistanz geteilt durch Länge des Referenztexts in Unicode-Codepoints. Leere Referenzen separat behandeln.
6. Prüfe eine erneute Auswertung über die gespeicherten Ergebnisse ohne Extraktorstart. Kontrolliere identische fachliche Kennzahlen. Prüfe fehlende Seiten, vertauschte Beträge, veränderte Zitate und falsch zugerechnete Aussagen anhand konkreter Prüf-IDs.

Beginne EVALUATION.md mit Empfehlung, Abdeckung und Grenzen. Zeige tabellarisch Unterschiede, relevante Fehler mit Fundstelle und mögliche einfache Nacharbeit. Weise die OCR-Frage bei fehlenden echten Scans als offen aus. Eine zusätzliche Engine braucht einen belegten Vorteil und eine praktikable Auswahlregel.
