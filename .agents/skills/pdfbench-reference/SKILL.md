---
name: pdfbench-reference
description: "Für Eingangsprüfung, visuelle PDF-Kontrolle, Referenzdaten und zitierfähige Prüfstellen der Solothurner RRB."
---

## Unabhängige Erwartungen erstellen

1. Lies F01 und die Abschnitte 4 und 5 im Auftrag. Verwende den Katalog als Inventar. Bestimme SHA-256 und physische Seitenzahl aus den Dateien. Bewahre Widersprüche zum Manifest oder Katalog im Prüfbericht. Sichere ein vorhandenes Manifest vor einem erneuten Downloader-Lauf, da dieser es neu schreibt.
2. Rendere die benötigten Originalseiten lokal, etwa mit PDFBox oder `pdftoppm`. Öffne das gerenderte Bild tatsächlich. Eine Textextraktion, der Dateiname und ein erzeugtes, aber nicht angesehenes Bild liefern keinen visuellen Nachweis. Wenn der Agent keine Bilder sehen kann, stelle die Prüfbilder lokal mit Prüfliste bereit. Markiere die Punkte als ungeprüft und arbeite an unabhängigen Prüfungen weiter.
3. Notiere pro Erwartung stabile Prüf-ID, RRB, Hash, physische Seite ab 1, Merkmal, Sollwert, Prüfmethode und Prüfstatus. Für Tabellen verwende Zeile, Spalte, Betrag und gegebenenfalls Einheit. Für Fussnoten erfasse Zeichen, Bezug und Text. Für Kapitel erfasse Elternpfad und Beginn des folgenden Abschnitts.
4. Beginne mit 2014/1547, 2015/404 Seite 2, 2026/82 Seite 2 und 2024/260 Seiten 1, 32, 168–169 und 212. Prüfe beim langen Dokument, ob die Fortsetzung von Ziffer 3.3.18.2.2 korrekt zugeordnet ist. Kontrolliere danach die vollständige Abdeckung gemäss Abschnitt 5.1.
5. Fixiere die geprüften Erwartungen vor dem Vergleich durch einen Hash der Referenzdatei. Gleiche den PDF-Hash bei der späteren Auswertung ab. Korrigiere eine falsche Referenz nur anhand des Originals und dokumentiere den Grund. Bewerte dann alle betroffenen Kandidaten neu.

Halte die Referenzen klein. Erfinde keine Transkription für unleserliche Stellen. Ein Scanverdacht erfordert eine Sichtkontrolle. Synthetisch gerasterte Seiten bleiben ein separater Versuch.
