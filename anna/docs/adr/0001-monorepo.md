# 0001 – Monorepo mit Modul-Ownership

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Kontext
Mehrere AI-Coding-Agents arbeiten parallel an Android, Backend, Voice und Web. Verträge müssen synchron bleiben.

## Entscheidung
Ein Monorepo `anna/` mit `apps/`, `services/`, `packages/api-contracts/`, `infrastructure/`, `tests/`, `docs/`. Ownership pro Verzeichnis gemäß `AGENTS.md`.

## Konsequenzen
Atomare Vertragsänderungen über alle Clients; CI muss pfadbasiert bauen, um Laufzeiten klein zu halten.
