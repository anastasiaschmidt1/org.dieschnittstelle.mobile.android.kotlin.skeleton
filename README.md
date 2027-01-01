# MAD – Bilderverwaltung

Die Android-App zeigt Bilder mit Titel und Datum. In der Übersicht kannst du Einträge anlegen,
bearbeiten und löschen. In der Detailansicht kannst du das Bild wechseln.

## Projektstruktur

```text
skeleton/
├── MainActivity.kt                  App-Start und Navigation zwischen den Ansichten
├── model/
│   ├── MediaItem.kt                 Daten eines Eintrags (ID, Titel, Bildquelle, Datum)
│   └── MediaItemCRUDRepository.kt   Einträge mit Room in SQLite lesen und speichern
├── viewmodel/
│   └── MediaItemSharedViewModel.kt  Gemeinsame Liste, Auswahl und Dialogzustände
├── view/
│   ├── MediaOverview.kt             Startansicht mit Liste und Dialogen
│   ├── MediaDetailView.kt           Einzelansicht und Bildauswahl
│   └── components/
│       ├── MediaItemListView.kt     Liste aller Einträge
│       ├── MediaItemView.kt         Darstellung eines einzelnen Listeneintrags
│       ├── ActionDialog.kt          Aktionen für den ausgewählten Eintrag
│       ├── EditDialog.kt            Eintrag anlegen oder bearbeiten
│       └── ProgressDialog.kt        Ladeanzeige
└── ui/theme/                        Farben, Schriftstile und Compose-Theme
```

## Wie kommt die Liste auf den Bildschirm?

`MainActivity` öffnet die Übersicht. `MediaOverview` stößt das Laden im ViewModel an. Das ViewModel
liest die Einträge über das Repository aus der lokalen Datenbank und aktualisiert
`mediaItemStateList`. Jetpack Compose zeigt die Liste mit `MediaItemListView` an.
