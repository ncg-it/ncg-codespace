# 0003 – Scaleway EU als verbindliche Infrastruktur

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Entscheidung
LLM-Inferenz, STT, TTS, Datenbanken, Storage, Auth, Orchestrierung, Monitoring und Device-Backend laufen ausschließlich in Scaleway-EU-Regionen (z. B. `fr-par`, `nl-ams`).

## Konsequenzen
- Externe Abhängigkeiten mit Datenfluss (Push/FCM, Video-Signalisierung, Crash-Reporting, OS-Dienste) werden in `docs/compliance/subprocessors.md` erfasst und bewertet.
- Keine Aussage „keinerlei Daten an Drittanbieter“ ohne abgeschlossene Prüfung.
