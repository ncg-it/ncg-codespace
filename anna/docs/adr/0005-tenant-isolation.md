# 0005 – Mandantentrennung über Auth-Kontext und PostgreSQL RLS

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Entscheidung
- Jede fachliche Tabelle hat `tenant_id`; RLS-Policies prüfen `current_setting('app.tenant_id')`.
- `core-api` setzt die Session-Variable pro Transaktion aus dem authentifizierten Token (OIDC/Keycloak), nie aus Request-Parametern.
- Object-Storage-Pfade beginnen mit `tenants/{tenantId}/`.
- Automatisierte Cross-Tenant-Negativtests sind Pflicht für jedes neue Repository.
