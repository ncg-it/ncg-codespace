# Arbeitsregeln für Agents und Entwickler

Gilt für den Lead Agent, alle Implementierungs-Agents und menschliche Beiträge im `anna/`-Monorepo.

## Rollen und Ownership

| Rolle | Besitzt | Darf nur per PR/Review ändern |
|---|---|---|
| Lead / Architect | `docs/adr/`, `docs/architecture/`, `packages/api-contracts/`, `AGENTS.md` | alles |
| Android | `apps/android/` | Verträge (Vorschlag via PR an Lead) |
| Java Backend | `services/core-api/` (außer `voice`-Adapter) | Verträge |
| AI/Voice | `services/core-api/.../voice/`, `tests/audio-scenarios/` | Verträge |
| Web | `apps/family-portal/` | Verträge |

Zunächst **vier** Implementierungs-Agents (Android, Backend, AI/Voice, Web). Weitere Rollen (Security, DevOps, QA, UX) erst bei stabilen Verträgen und grüner CI.

## Regeln

1. **Contract first:** Jede API-Änderung zuerst in `packages/api-contracts/openapi.yaml`, Review durch Lead, dann Implementierung.
2. **Ein Branch / Worktree pro Agent und Aufgabe.** Keine gemeinsamen Schreibzugriffe auf fremde Module.
3. **PRs** brauchen grüne Tests, Linting und Review. Architektur-, Security- und Produktverhaltensänderungen brauchen **menschliche Freigabe**.
4. **Neue Architekturentscheidungen** als ADR (`docs/adr/NNNN-titel.md`, Vorlage: `0000-template.md`).
5. **Keine Produktions- oder Personendaten** in Prompts, Logs, Tests oder Fixtures. Nur synthetische Daten.
6. **Keine Secrets** im Repo. Konfiguration über Umgebungsvariablen / Scaleway Secret Manager.
7. **Tenant-ID** kommt immer aus dem authentifizierten Kontext, nie aus Request-Parametern.
8. **LLM-Ausgaben lösen keine kritischen Aktionen aus**, ohne deterministische Berechtigungs- und Bestätigungslogik.
9. **Erinnerungen** werden unabhängig vom LLM geplant und ausgeführt.
10. **Keine Roh-Audio- oder Gesprächsinhalte** in Logs, Metriken oder Traces.
11. **EU-only:** Neue externe Abhängigkeiten mit Datenfluss (SDKs, Push, Telemetrie) vorher in `docs/compliance/subprocessors.md` eintragen und freigeben lassen.
12. **Keine Sicherheits- oder Notrufversprechen** in UI-Texten, Doku oder Marketing.
