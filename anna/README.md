# Anna – Europäischer AI-Seniorenassistent

Sprachgesteuerter, proaktiver Alltagsassistent für ältere Menschen (Android-Tablet) mit geschütztem Familien- und Supportportal. Alle eigenen Backend-, KI-, Sprach- und Datendienste laufen auf Scaleway in der EU.

> **Status:** Phase 0 – Technischer Spike. Kein Medizinprodukt, kein Ersatz für einen Hausnotruf.

## Struktur

| Pfad | Inhalt | Stack |
|---|---|---|
| `docs/product/` | [Gesamtkonzept](docs/product/gesamtkonzept.md) | – |
| `docs/architecture/` | [Architekturüberblick](docs/architecture/overview.md) | – |
| `docs/adr/` | Architecture Decision Records | – |
| `docs/security/`, `docs/compliance/` | Sicherheits- und Datenschutzgrundlagen | – |
| `apps/android/` | Senioren-App (noch nicht angelegt) | Kotlin, Jetpack Compose |
| `apps/family-portal/` | Familien-/Supportportal (noch nicht angelegt) | TypeScript, Next.js |
| `services/core-api/` | Backend, modularer Monolith | Java 21, Spring Boot 3.5 |
| `packages/api-contracts/` | OpenAPI-Verträge (Single Source of Truth) | OpenAPI 3.1 |
| `infrastructure/` | Terraform, Docker, Monitoring | Scaleway EU |
| `tests/` | Integrations-, E2E- und Audio-Szenarien | – |

## Schnellstart Backend

```bash
cd anna/services/core-api
mvn verify          # Build + Tests
mvn spring-boot:run # startet auf :8080
curl -s -X POST localhost:8080/api/v1/dialog/turns \
  -H 'Content-Type: application/json' \
  -d '{"deviceId":"dev-1","text":"Hallo Anna, was steht heute an?"}'
```

Im Profil `default` sind STT/LLM/TTS durch deterministische Fakes ersetzt – es werden keine externen Dienste aufgerufen.

## Arbeitsregeln

Siehe [AGENTS.md](AGENTS.md) – gilt für Menschen und AI-Coding-Agents.
