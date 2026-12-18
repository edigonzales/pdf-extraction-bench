---
name: pdfbench-adapter
description: "Für die lokale Integration oder Änderung von Kreuzberg, OpenDataLoader PDF und Docling sowie die Abbildung ihrer nativen Ausgaben."
---

## Integration

1. Prüfe für die konkret gewählte Version die offizielle Dokumentation und die installierte Schnittstelle. Erfasse Lizenz, Architektur, benötigte native Komponenten, Modellversionen und Konfiguration. Nutze für Docling bei Bedarf einen lokalen Prozess oder Container. Gib ihm nur die benötigten Dateien.
2. Lass zuerst ein echtes kurzes PDF durch die Bibliothek laufen. Untersuche die native Ausgabe vor der Vereinheitlichung. Halte fest, welche Seiten-, Struktur-, Tabellen-, Fussnoten- und Positionsinformationen tatsächlich zurückgegeben werden.
3. Speichere pro Dokument und Kandidat die native Ausgabe vor Nachbearbeitung. Bilde danach Textblöcke, Typ, Reihenfolge und Fundstelle ab. Konvertiere nullbasierte Seiten genau einmal. Bewahre Originalkoordinaten, Einheit, Seitenrotation und Herkunft. Leite bei fehlender Seite keine präzise Fundstelle aus einer Zeichenposition ab.
4. Behalte mehrseitige Absätze als nachvollziehbare Folge von Quellteilen. Ordne Tabellenzellen über Zeile und Spalte zu. Erhalte leere Zellen. Fliesstext mit Zahlen gilt nicht automatisch als strukturierte Tabelle.
5. Halte fachliche Heuristiken aus dem Adapter heraus. Wende optionale gemeinsame Regeln nach der nativen Messung an. Keine Spezialfälle nach RRB-ID. Vergleiche auf denselben Eingabebytes bei festen Einstellungen je Kandidat.
6. Prüfe Fehlerpfade für das betroffene Verfahren, etwa fehlendes Modell, ungültige Ausgabe, Timeout oder abgebrochenen Prozess. Begrenze Laufzeiten wirksam. Ein nicht abbrechbarer nativer Aufruf kann einen isolierten Prozess erfordern. Sichere Diagnoseausgaben und beende angelegte Kindprozesse.

Zeige am Ende einen realen Weg von einem nativen Block zur abgeleiteten Fundstelle. Dokumentiere verlorene Informationen. Ein nicht gestarteter Kandidat erhält einen Fehlerstatus.
