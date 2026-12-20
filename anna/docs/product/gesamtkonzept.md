# Anna – Europäischer AI-Seniorenassistent

**Gesamtkonzept und technischer Blueprint**  
**Stand:** 09. November 2026  
**Status:** Produktkonzept und technische Vorplanung; noch kein validierter oder zugelassener Dienst  
**Dokumentzweck:** Gemeinsame Grundlage für Produktentwicklung, Multi-Agent-Implementierung, Tests und Geschäftsplanung.

> **Wichtig:** Dieses Dokument trennt Entscheidungen von Hypothesen. Preise, Hardwaredaten, Wettbewerbszahlen, Cloud-Produktverfügbarkeit und regulatorische Anforderungen sind vor Kauf, Markteintritt und Zulassungsantrag anhand aktueller Quellen zu verifizieren.

## 1. Executive Summary

**Anna** ist ein sprachgesteuerter, proaktiver AI-Alltagsassistent für ältere Menschen, die möglichst lange selbstbestimmt zu Hause leben möchten, **einschließlich Menschen mit beginnenden kognitiven Einschränkungen**. Eine einfache Android-Tablet-App bietet natürliche Gespräche, Tagesorientierung, Erinnerungen, Fotos und Videotelefonie. Ein geschütztes Familienportal ermöglicht autorisierte Unterstützung und Remote-Konfiguration.

**Produktstrategie:** Eine Plattform mit zwei adaptiven Unterstützungsprofilen: (1) selbstständig leben und (2) erhöhter Orientierungs-/Unterstützungsbedarf. Das System stellt keine Demenzdiagnosen. Der MVP ist **kein medizinisches Gerät und kein Ersatz für einen Hausnotruf**; die rechtliche Einstufung hängt letztlich von Zweckbestimmung und Funktionen ab.

**Technologie:** Android/Kotlin/Jetpack Compose; Java/Spring Boot als modularer Backend-Monolith; TypeScript/Next.js für Familien- und Supportportal; PostgreSQL. Python nur bei konkretem Bedarf für eigene ML-/Speech-Komponenten. **Sämtliche Backend-, KI-, Sprach- und Datendienste sollen auf Scaleway in Europa laufen**; externe Betriebssystem-, Push-, Video- und Geräteabhängigkeiten müssen separat auf Datenflüsse geprüft werden.

**Aktuelle Startentscheidung:** **Noch kein Tablet kaufen.** Entwicklung zuerst mit Android Studio Emulator auf dem vorhandenen ThinkPad und realen Audio-/Android-Tests auf dem vorhandenen Galaxy S24. Ein Tablet folgt, wenn Fernfeldmikrofon, Audio, Kiosk und Dauerbetrieb genauer spezifiziert sind.

---

## 2. Vision, Zielgruppen und Nutzen

### 2.1 Vision

> Ein persönlicher, respektvoller AI-Assistent, der älteren Menschen hilft, möglichst lange selbstständig und sicher zu Hause zu leben – und Angehörige entlastet.

### 2.2 Zielgruppen

- **Selbstständig lebende Senioren:** Information, Alltagsorganisation, soziale Kontakte, Tagesplanung.
- **Menschen mit beginnender Demenz/kognitiven Einschränkungen:** ruhige, wiederholbare Orientierung, klare Kommunikation, strukturierte Erinnerungen; tatsächliche Eignung durch Nutzertests prüfen.
- **Angehörige und Betreuungspersonen:** Freigegebene Erinnerungen, Fotos, Kontakte, Status und Gerätehilfe.
- **Spätere B2B2C-Kunden:** Pflegedienste, Einrichtungen, Kommunen, Versicherer und Telecare-Anbieter.

### 2.3 Zwei adaptive Profile

| Dimension | Selbstständigkeit | Erhöhter Unterstützungsbedarf |
|---|---|---|
| Dialog | Freie Gespräche, Informationen | Kürzere Sätze, langsamere Antworten, geduldige Wiederholung |
| Tagesstruktur | Tagesplanung und Termine | Regelmäßige Orientierung und Routinen |
| Erinnerungen | Konfigurierbar | Wiederholbar, klar und schrittweise |
| Kontakte | Fotos, Nachrichten, Video | Vereinfachte Kontaktoberfläche |
| Angehörige | Optionaler Zugriff | Mehr autorisierte Hilfsfunktionen, keine pauschale Einsicht in Gespräche |
| Persönlicher Kontext | Interessen, Vorlieben | Vertraute Personen, biografische Hinweise und Routinen mit Einwilligung |

Profile sind **konfigurierbare Bedienmodi**, keine medizinischen Diagnosen. Autonomie und Datenschutz der betreuten Person bleiben zentral.

---

## 3. Produktumfang und Priorisierung

### 3.1 MVP / P0

| Funktion | Konkretes Ziel |
|---|---|
| Sprachdialog | Lokales Wake Word „Hallo Anna“, STT, LLM, TTS, Kontext und Rückfragen |
| Barge-in | Laufende Sprachausgabe durch Nutzer unterbrechen |
| Proaktivität | Sprachliche Hinweise für Termine und Tagesorientierung im Dedicated Mode |
| Erinnerungen | Von Senior oder berechtigtem Angehörigen verwaltbar; robuste Ausführung |
| Senioren-UI | Große Schaltflächen, klare Zustände, Touch-Fallback, Querformat |
| Familienportal | Haushalt, Rollen, Termine, Fotos, Kontakte, Gerätestatus |
| Kommunikation | Einfacher Videoanruf als Pilotfunktion |
| Sicherheit | Mandantentrennung, Consent, Audit, Verschlüsselung, Datenminimierung |
| Remote-Support | Gerätestatus, Logs, Fernkonfiguration, kontrollierte Updates |
| Zuverlässigkeit | Wiederanlauf nach App-/Netzwerkfehler, verständliche Offline-Zustände |

### 3.2 Später / nicht im ersten MVP

- Motorisiert drehbarer Standfuß mit **autorisierter Fernsteuerung**; **automatische Personennachführung ist nicht erforderlich**.
- Externe Fernfeldmikrofone oder Lautsprecher, falls die Tablet-Hardware nicht genügt.
- iPad-Version; iOS-Wake-Word-/Hintergrundrestriktionen gesondert evaluieren.
- Berührungslose Sturzerkennung, 24/7-Notruf und Kostenträgerintegration.
- Medizinische Diagnose, automatische Therapieempfehlung oder autonomes Notfallmanagement: **nicht vorgesehen**.

### 3.3 Beispielablauf

1. Senior sagt: „Hallo Anna, was steht heute an?“
2. Lokales Wake Word aktiviert den Sprachdialog.
3. Audio wird über eine autorisierte Verbindung an STT in der Scaleway-EU-Umgebung gesendet.
4. Spring Boot orchestriert den Dialog, prüft Berechtigungen und ruft das LLM auf.
5. EU-gehostete TTS erzeugt die Sprachausgabe.
6. Senior kann Anna unterbrechen und direkt nachfragen.
7. Eine durch Angehörige hinterlegte Erinnerung wird zum richtigen Zeitpunkt aktiv ausgesprochen.

---

## 4. Android-Betriebsmodi und Hardware

### 4.1 Standard-App

- Normale App neben anderen Android-Apps.
- Wake Word zunächst zuverlässig **nur bei geöffneter/aktiver App** einplanen.
- Hintergrundmikrofon und proaktive Sprache hängen von Android-Version, Berechtigungen und Systemrestriktionen ab.
- Geeignet für eigene Tablets und gelegentliche Nutzung.

### 4.2 Dedicated-/Kiosk-Modus

- Tablet dauerhaft als Anna-Gerät eingerichtet; Lock Task / Android Enterprise Device Owner prüfen.
- Foreground-Audio, kontrollierte Einstellungen, App-Autostart, Gerätemanagement und Updates.
- Keine uneingeschränkte Bildschirmfernsteuerung versprechen: abhängig von MDM, Gerätehersteller und Berechtigungen.

### 4.3 Bisher diskutierte Geräte

| Gerät | Vorteile | Nachteile / Einordnung |
|---|---|---|
| **Lenovo Tab Plus 11,5″** | 8 JBL-Lautsprecher, integrierter Standfuß, 8-MP-Frontkamera | Relativ schwer (~650 g), älteres Modell; **Favorit stationär** |
| **Lenovo Idea Tab Plus 12,1″** | Größeres/helleres Display, leichter (~530 g), 8-MP-Frontkamera, gutes Reisegerät | Vier Lautsprecher, kein integrierter Standfuß; **Favorit der diskutierten Lenovos für Reisen** |
| **Samsung Galaxy Tab A11+** | Leicht (~477 g), etablierte Android-Plattform, längere Supportperspektive | Weniger auf stationären Klang optimiert |
| **Samsung Galaxy Tab S11** | Hochwertiges Display, DeX, leicht, produktiv unterwegs | Deutlich teurer; für MVP nicht notwendig |
| **iPad Air 11″** | Leicht, sehr gutes Reise-/Arbeitsgerät | Nicht als einziges Testgerät für native Android-App geeignet |
| **Echo Show 10 / Alexa+** | Gute integrierte Audio-/Display-Hardware, drehbarer Bildschirm | Geschlossene Plattform, keine frei kontrollierbare eigene App-/KI-Pipeline |

**Kaufstatus:** Kein Tablet verbindlich ausgewählt oder gekauft. Frühere Angebote in Spanien (u. a. Lenovo Tab Plus und Idea Tab Plus bei MediaMarkt/Marketplace) sind **Momentaufnahmen, keine bestätigten aktuellen Preise oder Filialbestände**. Das Lenovo **Tab Plus 11,5″** nicht mit dem **Idea Tab Plus 12,1″** verwechseln.

### 4.4 Ständer und Drehung

- Lenovo Tab Plus: integrierter **manuell** verstellbarer Ständer.
- Idea Tab Plus: separate Klapphülle oder stabiler Tischständer erforderlich.
- Gewünscht ist langfristig eine **remote steuerbare motorisierte Drehung** des Displays, nicht automatische Gesichtserkennung/-verfolgung.
- Noch kein geeigneter 11–12-Zoll-Motorständer mit **nachweislich dokumentierter BLE-/USB-/HTTP-API** validiert. Vor Kauf Traglast, Stromversorgung, Schnittstelle und Gerätesicherheit prüfen.

### 4.5 Hardwaretests, die der Emulator nicht ersetzt

- Wake Word aus 2–4 m, auch bei Fernseher/Hintergrundgeräuschen.
- Mikrofonqualität, Echo Cancellation, Barge-in während TTS.
- Verständlichkeit und Lautstärke der Lautsprecher.
- Kamera und Videoanrufe in realem Wohnraum.
- Lade-/Akkumanagement und tagelanger Dauerbetrieb.
- Kiosk, Autostart, Berechtigungen, Netzwerk-Recovery und reale Geräteverwaltung.

---

## 5. Technische Zielarchitektur

```text
Senior / Android Tablet
  Kotlin + Jetpack Compose
  Wake Word lokal | Audio | TTS-Playback | Kiosk | Video-UI
                  |
              TLS / API
                  |
        Java / Spring Boot
        modularer Monolith
  Auth | Tenant | Dialog-Orchestrierung | Erinnerungen
  Familie | Geräte | Audit | Consent | Support
                  |
      +-----------+--------------------+
      |           |                    |
 PostgreSQL    Object Storage      Scaleway EU AI
 Tenant/RLS    Fotos/Medien        STT -> LLM -> TTS
      |
 Next.js Familien- und Supportportal

Monitoring/Logs/Tracing + IaC/CI/CD auf Scaleway EU
```

### 5.1 Gewählter Stack

| Schicht | Technologie | Entscheidung |
|---|---|---|
| Android | **Kotlin + Jetpack Compose** | Bevorzugt; nativer Zugriff auf Audio und Kiosk |
| Backend | **Java 21/25 + Spring Boot** | Bevorzugt; zunächst modularer Monolith |
| Web | **TypeScript + Next.js** | Familien- und Supportportal |
| Datenbank | **PostgreSQL** | Tenant-Isolation inklusive Row-Level Security |
| AI-Integration | Scaleway Generative APIs, Spring AI/HTTP-Client | API-/Modellkompatibilität prüfen |
| STT | Scaleway-gehosteter Whisper-kompatibler Dienst oder eigener EU-Dienst | Verfügbarkeit/Qualität prüfen |
| TTS | Piper/Kokoro oder geeigneter Dienst **auf Scaleway** | Stimme, Lizenz und Betrieb testen |
| Identity | OIDC, z. B. selbst gehostetes Keycloak | Rollen, Sessions, Einwilligungen |
| Video | EU-gehostetes WebRTC/LiveKit als Option | Betrieb und Datenschutz prüfen |
| IaC/CI | Terraform, Docker, GitHub Actions o. Ä. | Secrets, Build und Deployment absichern |
| Observability | OpenTelemetry, Prometheus/Grafana | EU-gehostet, ohne private Gesprächsinhalte |
| Python | FastAPI / ML-Tools nur bei Bedarf | **Nicht** standardmäßig als weiterer Service |

**Scaleway-EU-Mandat:** LLM-Inferenz, STT, TTS, Datenbanken, Storage, Auth, Orchestrierung, Monitoring und Device-Backend ausschließlich in der vorgesehenen europäischen Scaleway-Infrastruktur. Auch Unterauftragnehmer, Diagnostik-SDKs, Push-Benachrichtigungen, Video-Signalisierung, mobile Betriebssystemdienste und Telemetrie prüfen. Eine absolute Aussage „keinerlei Daten an Drittanbieter“ ist ohne diese Prüfung nicht seriös.

### 5.2 Sprachpipeline

```text
Lokales Wake Word
  -> Aufnahme / Voice Activity Detection
  -> STT auf Scaleway EU
  -> Spring-Boot-Orchestrierung
      -> Berechtigungsprüfung
      -> persönliche, freigegebene Kontexte
      -> Tools: Kalender / Erinnerung / Kontakt
      -> LLM auf Scaleway EU
  -> TTS auf Scaleway EU
  -> Audioausgabe mit Barge-in
  -> Kontext für Anschlussfrage (kontrolliert, minimiert)
```

- Keine dauerhafte Roh-Audiospeicherung als Standard.
- LLM-Antworten dürfen **keine** kritischen Aktionen ohne deterministische Berechtigungs-/Bestätigungslogik auslösen.
- Erinnerungen müssen unabhängig von LLM-Antworten zuverlässig geplant und ausgeführt werden.
- Latenz, Verbindungsabbrüche, Streaming und Rückfragen sind Kernrisiken.

### 5.3 Open-Source-Optionen

- **Alexa+:** UX- und Wettbewerbsbenchmark, **keine** offene Produktbasis.
- **Home Assistant Assist:** Referenz für modulare Sprachpipeline, Wake Word und Automationen; kein fertiges Multi-Tenant-Senioren-SaaS.
- **OpenVoiceOS:** Referenz/Komponentenquelle für offene Sprachassistenten; Android-Integration und GUI-Reife prüfen.
- **Home Assistant Voice Preview Edition / ESP32-S3-BOX-3:** Interessante Audio-/Wake-Word-Testhardware, jedoch kein vollständiger 11-Zoll-Smart-Display-Ersatz.
- **Ältere Lenovo Smart Displays / LANovo:** Experimentelle Offenheitsoption, keine verlässlich langfristige kommerzielle Basis.

---

## 6. Sicherheit, Datenschutz und Remote-Support

### 6.1 Sicherheitsprinzipien

- Daten strikt je Haushalt/Mandant isolieren; Tenant-ID aus authentifiziertem Kontext, niemals unkontrolliert aus API-Parametern.
- PostgreSQL Row-Level Security plus API-Checks, Storage-Prefix-/Bucket-Rechte und Tests gegen Cross-Tenant-Zugriffe.
- Least Privilege, Rollen und Rechte für Senior, Angehörige, Support und Administratoren.
- Nachvollziehbare Einwilligungen; Widerruf, Löschung, Export und Aufbewahrungsfristen.
- Transport- und Speicherverschlüsselung, Secrets-Management, sichere Updates.
- Private Gespräche und Roh-Audio standardmäßig **nicht** im Supportportal sichtbar.
- Bei kognitiven Einschränkungen Einwilligungs-/Vertretungsfragen juristisch und organisatorisch prüfen.

### 6.2 Remote-Support

- Online/offline, App-Version, Akku/Ladezustand soweit verfügbar, Netzqualität, technische Fehler.
- Fernkonfiguration, geplante Updates und Recovery-Hinweise.
- Zeitlich begrenzte, ausdrücklich autorisierte Support-Sitzungen mit Audit.
- Bildschirmansicht/-steuerung nur, wenn Betriebssystem, MDM und Einwilligung es erlauben.
- Technische Logs ohne ungeschützte Gesprächsinhalte, Fotos oder Gesundheitsinformationen.

### 6.3 Relevante Datenobjekte

`Tenant`, `SeniorProfile`, `User`, `FamilyMembership`, `Device`, `Reminder`, `Photo`, `Contact`, `ConsentRecord`, `SupportSession`, `AuditEvent`, optional `ConversationMemory`.

---

## 7. Wettbewerbsumfeld und Differenzierung

| Wettbewerber / Gruppe | Relevanz für Anna |
|---|---|
| **Amazon Alexa+ / Echo Show** | Sehr starker allgemeiner KI-Assistent mit guter Hardware; Preisdruck und UX-Benchmark |
| **ONSCREEN JoyTablet** | Direkter App-Wettbewerber: Sprachsteuerung, Erinnerungen, Familienverwaltung, Kiosk |
| **ElliQ** | Proaktiver AI-Begleiter mit eigener Hardware und institutionellen Programmen |
| **Komp (No Isolation)** | Einfachheit, Fotos, Video und Familienkommunikation |
| **MentiaCompanion** | Kognitiv orientierte Begleitung |
| **Dear Enid, AskMarty, EstoyContigo, MunAI** | Weitere AI-/Senioren- und Betreuungsansätze |
| **Johanniter, Malteser** | Professionelle 24/7-Hausnotrufkette und Kostenträgererfahrung |
| **Nobi, Vayyar Care, Essence SmartCare** | Berührungslose Sensorik; mögliche Partner/Konkurrenten |

**Marktrealität:** „Tablet + AI + Erinnerungen + Familienportal“ ist keine neue Idee. Der USP muss nachweisbar sein: **deutsche Sprachqualität, Zuverlässigkeit, seniorengerechte UX, Familien-/Supportmodell, EU-Datenhoheit und später offene professionelle Sicherheitsintegration**. Die Zahlungsbereitschaft ist noch nicht validiert. Öffentliche Downloadzahlen und Anbieterangaben sind keine belastbaren Umsatzzahlen.

### 7.1 Konkurrenz durch Alexa+

Alexa+ macht einen allgemeinen KI-Chat auf einem Smart Display zunehmend zur Standardfunktion. Ein reiner Chatbot für 19–29 €/Monat wäre daher schwer zu differenzieren. Anna muss messbaren Alltags- und Angehörigennutzen bieten, nicht bloß eine weitere Alexa-Oberfläche.

---

## 8. Geschäftsmodell, Erstattung und Regulierung

### 8.1 Vorläufiges Geschäftsmodell

- **Companion (Selbstzahler):** Preis-Hypothese 19–29 €/Monat; tatsächliche Zahlungsbereitschaft testen.
- **Institutionelle Modelle:** Pflegedienste, Kommunen, Wohn-/Betreuungsanbieter, Versicherer.
- **Später Safety-Option:** Denkbare Preisspanne 49–79 €/Monat **nur als unvalidierte Annahme**, abhängig von Sensorik, Telecare-Partner und Haftung.

### 8.2 Deutschland: mögliche Erstattungswege

| Weg | Denkbarer Produktfit | Wesentliche Hürde |
|---|---|---|
| **DiPA** | Pflegerischer Nutzen durch Tagesstruktur, Selbstständigkeit und Angehörigenentlastung | BfArM-Verzeichnis, Nutzennachweis, Datenschutz-/Qualitätsanforderungen |
| **DiGA** | Nur bei entsprechend medizinischer Zweckbestimmung | Medizinprodukterecht, klinische/Versorgungsnachweise, BfArM |
| **Pflegehilfsmittel / Hausnotruf** | Später professioneller Sicherheitsdienst | Vertrags-/Präqualifikations- und Versorgungsanforderungen |
| **Einzel-/Selektivverträge, Pilotprojekte** | Einrichtungen, Kassen, Kommunen | Vertrag, Qualitätsnachweise, wirtschaftlicher Nutzen |

**Wichtig:** Eine DiPA muss nicht automatisch ein Medizinprodukt sein; die konkrete Einstufung hängt von der Zweckbestimmung ab. Ein reiner allgemeiner Sprachassistent ist nicht automatisch erstattungsfähig. Für DiPA ist ein anerkannter Pflegebedarf relevant; Senioren ohne entsprechenden Anspruch bleiben zunächst Selbstzahler. Im bisherigen Gespräch wurden für DiPA **40 €/Monat für die Anwendung und bis zu 30 €/Monat ergänzende Unterstützungsleistungen** genannt; diese Werte und die Rechtslage vor Businessplanung **amtlich prüfen**. Keine Erstattung in Umsatzprognosen als sicher unterstellen.

### 8.3 Professioneller Hausnotruf – bewusst später

Langfristiges Ziel ist eine Alternative zu bestehenden Hausnotrufangeboten, **nicht bloß eine zusätzliche Benachrichtigung**. Dafür wären denkbar:

- Berührungslose Sensorik, etwa Radar (Vayyar) oder geeignete Smart-Light-/Sensorsysteme (Nobi).
- Vom LLM unabhängiger Alarmweg, Selbsttests, Ausfallüberwachung, LTE-Backup und ggf. USV.
- Professionelle, durchgehend besetzte Notrufzentrale und definierte Eskalation via qualifiziertem Partner.
- Vertrags-, Normen-, Produktsicherheits-, Haftungs- und gegebenenfalls Medizinproduktthemen fachlich prüfen.

**Bis zur erfolgreichen Validierung niemals den bestehenden Hausnotruf durch den MVP ersetzen oder Sicherheitsversprechen machen.**

---

## 9. Entwicklung mit AI-Coding-Agents

### 9.1 Arbeitsmodell

**Lead Agent / Architect** koordiniert Architektur, ADRs, API-Verträge, Backlog, Abhängigkeiten, Reviews und Integration. Zunächst **vier** parallele Implementierungs-Agents; später bei stabilen Verträgen und CI auf bis zu zehn Rollen erweitern.

Mögliche Rollen: Android, Java Backend, AI/Voice, Web, Security/Privacy, DevOps, QA, UX/Accessibility, Product/Acceptance plus Lead.

### 9.2 Regeln für parallele Entwicklung

1. Ein Monorepo mit klaren Modulen, API-Spezifikationen und Ownership.
2. Git Worktrees/Branches pro Agent und Aufgabe; keine unkontrollierten gemeinsamen Schreibzugriffe.
3. Pull Requests mit automatischen Tests, Linting, Security-Checks und Reviews.
4. API- und Event-Verträge vor paralleler Implementierung vereinbaren.
5. Lead Agent integriert; **menschliche Freigabe** für Architektur, Security, Produktverhalten und reale Gerätetests.
6. Keine vertraulichen Produktionsdaten in Agenten-Prompts oder Logs.
7. BMad kann für Requirements/Stories/Workflows dienen, ist aber keine Voraussetzung.

### 9.3 Vorgeschlagene Repository-Struktur

```text
anna/
  README.md
  docs/
    product/ architecture/ adr/ security/ compliance/
  apps/
    android/           # Kotlin + Compose
    family-portal/     # Next.js + TypeScript
  services/
    core-api/          # Java + Spring Boot
  packages/
    api-contracts/     # OpenAPI / Schemas
  infrastructure/
    terraform/ docker/ monitoring/
  tests/
    integration/ e2e/ audio-scenarios/
  .github/workflows/
```

---

## 10. MVP-Roadmap und Validierung

### 10.1 Phase 0 – Technischer Spike (ca. 2 Wochen als Ziel, nicht Zusage)

**Geräte:** Android Studio Emulator auf ThinkPad und Galaxy S24 als reales Testgerät.  
**Minimaler Vertical Slice:** „Hallo Anna“ → STT → Spring Boot → Scaleway LLM → TTS → Audioantwort; Unterbrechung und Anschlussfrage.

**Prüfungen:**
- Lokales Wake Word und Wake-Word-Fehlaktivierungen.
- Deutschsprachige STT/TTS-Qualität und Latenz.
- Audio-Streaming und Barge-in.
- EU-Datenpfade und Subprozessoren.
- Netzwerkfehler und automatischer Wiederanlauf.

### 10.2 Phase 1 – Technischer POC (ca. 6–8 Wochen)

- Android-App-Grundgerüst, Backend, Auth-Grundlagen, Scaleway-Pipeline.
- Demo-Dialog, einfache Erinnerung und erste technische Tests.
- Noch **kein** produktionsreifer Pilot.

### 10.3 Phase 2 – Nutzbarer MVP (ca. 3–4 Monate)

- Familienportal, Rollen, Mandantentrennung, Erinnerungen, Fotos, Remote-Konfiguration.
- Sichere technische Betriebsprozesse, grundlegende Tests und Monitoring.
- Reales Tablet beschaffen und Audio-/Kiosk-/Dauerbetrieb prüfen.

### 10.4 Phase 3 – Mehrhaushalts-Pilot (ca. 5–6 Monate)

- Video, Onboarding, Recovery, Datenschutzprozesse und Support.
- Tests mit echten Senioren und Angehörigen; Einwilligung und Schutzkonzept.
- Nutzerbindung, Nutzen, Supportaufwand und Zahlungsbereitschaft messen.

**Zeitschätzungen** setzen regelmäßige Integration, Qualitätskontrolle und ca. 5–10 Stunden eigener Steuerung pro Woche voraus; zehn Agents verkürzen kritische Abhängigkeiten nicht linear.

### 10.5 Messbare Pilotziele (vorläufig)

- Wake Word: Ziel ≥95 % in definierten Distanz-/Geräuschtests; Fehlaktivierungen separat messen.
- Barge-in: Ziel ≥99 % in klar definierten Testfällen.
- Ersteinrichtung: Ziel ≤15 Minuten mit angemessener Hilfe.
- Recovery: Nach Netzwerk-/Appfehler ohne manuelle Reparatur, soweit technisch möglich.
- Nutzung: Retention, Gesprächsqualität, Angehörigenentlastung, Supportfälle und Datenschutzvorfälle dokumentieren.

Diese Schwellen sind **interne Zielhypothesen**, keine belegten Marktstandards.

---

## 11. Budget und Betriebskosten (vorläufig)

**Verfügbarer initialer Rahmen:** ungefähr **10.000 €**, überwiegend Eigenentwicklung und Agentenunterstützung.

| Position | Planungsansatz |
|---|---:|
| Testgeräte / Zubehör | 1.200 € |
| Entwicklung / Integrationskosten | 3.800 € |
| Cloud / Testbetrieb | 1.500 € |
| Recht / Datenschutz / regulatorische Erstprüfung | 1.500 € |
| Reserve | 2.000 € |
| **Gesamt** | **10.000 €** |

Frühere sehr grobe Cloud-Schätzung für einen kleinen technischen Pilot: **ca. 62–210 €/Monat**, ohne belastbare Last-/GPU-/HA-/Video-/Keycloak-Kalkulation. Tatsächliche Scaleway-Kosten müssen nach Modell, Tokenvolumen, Audio-Minuten, TTS-Compute, Storage, Netzwerk und Verfügbarkeit modelliert werden. Kommerzielle Produktkosten können deutlich höher liegen.

---

## 12. Entscheidungen und offene Risiken

### 12.1 Bereits entschieden

- Android-first, Software-first, zwei Betriebsmodi.
- Zielgruppen: selbstständige Senioren **und** Menschen mit beginnenden kognitiven Einschränkungen.
- Kotlin/Compose, Java/Spring Boot, Next.js, PostgreSQL; Python nur bei Bedarf.
- Europäische Scaleway-Infrastruktur als Pflicht für eigene Backend-/KI-/Datendienste.
- Proaktive Sprachassistenz, Familienportal, sicherer Remote-Support und Tenant-Isolation sind Kernfunktionen.
- Professionelle Sicherheitsintegration später, kein Wearable, keine eigene Notrufzentrale im MVP.
- Multi-Agent-Entwicklung mit Lead Agent; zunächst vier Implementierungs-Agents.
- **Zuerst Emulator + Galaxy S24; Tablet-Kauf aufschieben.**

### 12.2 Offen

1. Welche Wake-Word-Engine ist technisch und lizenzrechtlich für eine kommerzielle Android-App geeignet?
2. Erreichen Standard-Tablets ausreichende Fernfeld-Audioqualität und Echo-Unterdrückung?
3. Welche Scaleway-Modelle und STT-/TTS-Angebote erfüllen Qualität, Preis und EU-Datenanforderungen?
4. Welche Android-Device-Owner-/Kiosk- und Remote-Support-Funktionen sind praktisch nutzbar?
5. Welches Tablet ist für einen stationären Pilot unter realen Bedingungen optimal?
6. Gibt es einen sicher steuerbaren motorisierten Ständer mit offener Schnittstelle?
7. Wie unterscheiden wir uns nachweisbar von Alexa+ und ONSCREEN JoyTablet?
8. Welche pflegerischen Nutzenendpunkte und Studienmethoden wären für DiPA sinnvoll?
9. Welche Preis- und Vertriebskanäle tragen Support- und Akquisitionskosten?
10. Wie wird Video vollständig EU-konform betrieben, inklusive Push und Signalisierung?

### 12.3 Hauptrisiken

- **Audioqualität und Latenz:** Größtes technisches UX-Risiko.
- **Android-Hintergrundbeschränkungen:** Kein universell zuverlässiges Always-on-Wake-Word im Standardmodus garantieren.
- **Datenschutz und vulnerable Nutzer:** Einwilligung, Familienzugriff und Schutz persönlicher Inhalte.
- **Produktpositionierung:** Alexa+ und direkte Wettbewerber setzen einen hohen Standard.
- **Regulierung:** DiPA-Erstattung und Hausnotrufzulassung sind langfristige, nicht garantierte Optionen.
- **Betrieb:** Multi-Tenant-Sicherheit, zuverlässige Erinnerungen, Ausfallsicherheit und Support.

---

## 13. Konkrete nächsten Schritte

1. Monorepo, Architekturentscheidungen (ADRs), OpenAPI-Verträge und Agenten-Arbeitsregeln erstellen.
2. Android Studio installieren und einen 11–12-Zoll-Tablet-Emulator konfigurieren.
3. Kotlin-App mit Mikrofon-/Audio-/Wake-Word-Prototyp auf Emulator und Galaxy S24 ausführen.
4. Scaleway-EU-Projekt, Zugangsdaten, Budgetlimits und sichere Testumgebung einrichten.
5. Java/Spring-Boot-Sprachdialog-Endpunkt und STT/LLM/TTS-Adapter implementieren.
6. End-to-End-Sprachdialog einschließlich Barge-in und Wiederanlauf demonstrieren.
7. Danach anhand echter Messungen Tablet, Ständer und gegebenenfalls zusätzliche Audio-Hardware auswählen.
8. Erst dann Familienportal, Erinnerungen und Multi-Tenant-Pilot schrittweise ausbauen.

---

## 14. Recherche- und Referenzlinks

Diese Links dienen der weiteren Verifikation; sie ersetzen keine aktuelle Produkt-, Preis- oder Rechtsprüfung.

- Scaleway: https://www.scaleway.com/
- Android Developers: https://developer.android.com/
- Spring Boot: https://spring.io/projects/spring-boot
- Jetpack Compose: https://developer.android.com/compose
- Home Assistant Voice / Assist: https://www.home-assistant.io/voice_control/
- OpenVoiceOS: https://openvoiceos.org/
- ONSCREEN: https://www.onscreeninc.com/
- ElliQ: https://elliq.com/
- Komp: https://www.noisolation.com/
- Mentia: https://www.mentia.me/
- Nobi: https://www.nobi.life/
- Vayyar: https://vayyar.com/
- BfArM DiPA: https://www.bfarm.de/DE/Medizinprodukte/DiPA/_node.html
- BfArM DiGA: https://www.bfarm.de/DE/Medizinprodukte/DiGA/_node.html

---

**Kurzfassung der aktuellen Strategie:** Anna als europäische, datenschutzorientierte und zuverlässige Android-Sprachassistenz für zwei Senioren-Zielgruppen entwickeln. Den wichtigsten technischen Nachweis zunächst **ohne Tablet-Kauf** mit Emulator und Galaxy S24 erbringen. Danach Hardware und MVP gezielt validieren; DiPA und professionellen Hausnotruf als separate spätere Entwicklungs- und Zulassungspfade verfolgen.
