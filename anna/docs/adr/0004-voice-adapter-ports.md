# 0004 – Austauschbare Sprach-Adapter (Ports & Adapters)

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Kontext
STT-, LLM- und TTS-Anbieter/Modelle auf Scaleway sind noch nicht final bewertet (Konzept §12.2 Nr. 3).

## Entscheidung
`core-api` definiert die Ports `SpeechToText`, `LanguageModel`, `TextToSpeech`. Implementierungen:
- `fake` (Default, deterministisch, für Tests/CI, keine Netzaufrufe),
- `scaleway` (Generative APIs, OpenAI-kompatible HTTP-Schnittstelle; per Profil aktiviert).

## Konsequenzen
Modellwechsel ohne Änderung der Dialoglogik; Qualitäts-/Latenzvergleiche über identische Testszenarien in `tests/audio-scenarios/`.
