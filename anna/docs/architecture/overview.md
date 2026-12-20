# Architekturüberblick

Quelle: [Gesamtkonzept §5](../product/gesamtkonzept.md#5-technische-zielarchitektur). Entscheidungen: [ADRs](../adr/).

```text
Android-Tablet (Kotlin/Compose)
  Wake Word lokal | VAD | Audio | TTS-Playback | Barge-in | Kiosk
        │  TLS, OIDC-Device-Token
        ▼
core-api (Java 21 / Spring Boot, modularer Monolith)
  ├─ dialog     Orchestrierung STT → Kontext/Tools → LLM → TTS
  ├─ voice      Adapter-Ports: SpeechToText, LanguageModel, TextToSpeech
  ├─ reminder   deterministische Planung/Auslösung (LLM-unabhängig)
  ├─ device     Registrierung, Heartbeat, Status, Remote-Konfiguration
  ├─ family     Haushalt, Rollen, Kontakte, Fotos
  ├─ consent    Einwilligungen, Widerruf
  ├─ audit      unveränderliche Audit-Events
  └─ tenant     Tenant-Kontext aus Auth, RLS-Session-Variable
        │
        ├─ PostgreSQL (RLS je Tenant)
        ├─ Scaleway Object Storage (Fotos/Medien, Prefix je Tenant)
        └─ Scaleway EU AI (STT, LLM via Generative APIs, TTS self-hosted)

family-portal (Next.js) ──► core-api (gleiche OpenAPI-Verträge)
```

## Modulgrenzen

- Module kommunizieren nur über öffentliche Service-Interfaces im jeweiligen Paket-Root; interne Klassen liegen in `internal`.
- `voice` kennt keine Domänenmodule; `dialog` orchestriert.
- `reminder` hat keine Abhängigkeit auf `voice`/LLM (Zuverlässigkeit).

## Phase-0-Vertical-Slice

`POST /api/v1/dialog/turns` nimmt Text (später Audio) entgegen und liefert Antworttext (+ später Audio-URL/Stream). Im Default-Profil laufen Fake-Adapter; das Profil `scaleway` aktiviert echte Adapter.

## Offene Architekturfragen

Siehe Gesamtkonzept §12.2 – insbesondere Wake-Word-Engine, Streaming-Protokoll (WebSocket vs. gRPC) für Audio und EU-konforme Video-/Push-Kette.
