# 0002 – Technologie-Stack

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Entscheidung
- Android: Kotlin + Jetpack Compose (nativer Audio-/Kiosk-Zugriff).
- Backend: Java 21 + Spring Boot 3.5, modularer Monolith.
- Web: TypeScript + Next.js.
- Datenbank: PostgreSQL mit Row-Level Security.
- Python nur bei konkretem Bedarf für eigene ML-/Speech-Komponenten.

## Konsequenzen
Java 25 wird evaluiert, sobald Spring Boot und die Scaleway-Laufzeitumgebung es durchgängig unterstützen.
