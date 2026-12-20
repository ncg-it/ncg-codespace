# core-api (Java 21 / Spring Boot)

Modularer Monolith. Phase 0 enthält den Dialog-Vertical-Slice (`POST /api/v1/dialog/turns`) mit austauschbaren Sprach-Adaptern (ADR 0004).

```bash
mvn verify                                   # Tests mit Fake-Adaptern
mvn spring-boot:run                          # lokal, ohne externe Dienste
SCW_SECRET_KEY=... mvn spring-boot:run -Dspring-boot.run.profiles=scaleway   # echtes LLM auf Scaleway
```

| Paket | Zweck |
|---|---|
| `dialog` | Orchestrierung, Kurzzeitkontext, REST-Endpunkt |
| `voice` | Ports `SpeechToText`, `LanguageModel`, `TextToSpeech` |
| `voice.fake` | Deterministische Adapter (Default-Profil) |
| `voice.scaleway` | OpenAI-kompatibler LLM-Adapter für Scaleway Generative APIs |

Geplant: `reminder`, `device`, `family`, `consent`, `audit`, `tenant` (siehe `docs/architecture/overview.md`).
