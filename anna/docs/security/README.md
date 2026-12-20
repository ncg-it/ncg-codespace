# Sicherheit – Grundlagen

Quelle: Gesamtkonzept §6. Verbindlich für alle Module.

- Least Privilege; Rollen: `SENIOR`, `FAMILY_MEMBER`, `FAMILY_ADMIN`, `SUPPORT`, `PLATFORM_ADMIN`.
- Tenant-Isolation: siehe [ADR 0005](../adr/0005-tenant-isolation.md).
- Verschlüsselung: TLS 1.2+ überall; Storage- und DB-Verschlüsselung at rest; Secrets im Scaleway Secret Manager.
- Logs/Traces: keine Gesprächsinhalte, kein Roh-Audio, keine Fotos, keine Gesundheitsdaten.
- Support-Sitzungen: zeitlich begrenzt, ausdrücklich autorisiert, vollständig auditiert.
- Roh-Audio wird standardmäßig nicht gespeichert.

## Threat-Model-Backlog
- [ ] Cross-Tenant-Zugriff über API, Storage, Logs
- [ ] Kompromittiertes Gerät / gestohlenes Tablet
- [ ] Prompt Injection über Kontakte, Termine, Fototitel
- [ ] Missbrauch durch Angehörige (Überwachung gegen den Willen der betreuten Person)
- [ ] Supply Chain (Gradle/Maven/npm, Container-Images)
