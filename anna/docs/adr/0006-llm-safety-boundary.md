# 0006 – LLM ohne direkte Handlungsbefugnis; Erinnerungen LLM-unabhängig

- **Status:** akzeptiert
- **Datum:** 2026-11-09

## Entscheidung
- Das LLM kann Tool-Aufrufe nur **vorschlagen**; `dialog` validiert Berechtigung und Parameter deterministisch, kritische Aktionen benötigen explizite Bestätigung.
- Erinnerungen werden im `reminder`-Modul geplant und auf dem Gerät lokal redundant gespeichert; Auslösung funktioniert ohne LLM und bei kurzzeitig fehlendem Netz.
- Anna gibt keine Diagnosen, Therapieempfehlungen oder Notfallzusagen.
