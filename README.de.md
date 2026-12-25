# CPI Groovy Tester

[![Build](https://github.com/valcoba/v-cpi-groovy-tester/actions/workflows/ci.yml/badge.svg)](https://github.com/valcoba/v-cpi-groovy-tester/actions/workflows/ci.yml)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-orange.svg)](docs/de/reference.md#voraussetzungen)

*[English version](README.md)*

Teste Groovy-Scripts für die SAP Cloud Integration auf deinem eigenen Rechner. Das Script läuft
**unverändert**, genau so, wie es aus deinem Integration Flow kommt. Kein Deployment, keine
Testnachricht, kein Suchen im Monitoring.

![Weboberfläche: links das Script, oben rechts die Eingabe, darunter das Ergebnis](docs/images/de/first-run.png)

- **Findet Fehler schon beim Tippen:** einen doppelt gelesenen Body, ein Passwort im Code, eine
  Klasse, die der Tenant ablehnt.
- **Zeigt jeden Schritt:** Geh in einem Lauf vor und zurück und sieh dir an jeder Stelle die Variablen an.
- **Bringt mit, was dein Script erwartet:** Header, Properties, MessageLog, Zugangsdaten und Value Mappings.
- **Kann beide Generationen:** Script Version 1.x und 2.x, automatisch erkannt.
- **Bleibt auf deinem Rechner:** keine Cloud, keine Telemetrie, keine Internetverbindung nötig.

## Schnellstart

1. Java 17 oder neuer installieren.
2. ZIP aus dem [aktuellen Release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest) laden und entpacken.
3. `ui.bat` (Windows) oder `./ui.sh` (macOS/Linux) starten. Der Browser öffnet sich von selbst.

Du arbeitest lieber auf der Kommandozeile oder willst in einer Pipeline testen?

```bash
./run.sh run --config testdata/config.json --outdir out
```

## Dokumentation

| | |
|---|---|
| **[Erste Schritte](docs/de/getting-started.md)** | Dein erstes Script in fünf Minuten, mit Bildern |
| **[Rezepte](docs/de/recipes.md)** | Value Mappings, Zugangsdaten, Attachments, Umstieg auf Script Version 2.x |
| **[Hilfe bei Problemen](docs/de/troubleshooting.md)** | Wenn etwas nicht startet oder nicht läuft |
| **[Nachschlagen](docs/de/reference.md)** | Kommandozeile, `config.json`, Regeln des Inspectors, nachgebaute Klassen, selbst bauen |
| **[Funktionsübersicht](FEATURES.de.md)** | Alles, was das Werkzeug kann, nach Bereichen sortiert |

## Mitwirken

Issues und Pull Requests sind willkommen — siehe
[CONTRIBUTING.md](CONTRIBUTING.md) für das Entwicklungs-Setup, wie die
v1-/v2-Message-Nachbauten zusammenhängen und wie eine UI-Sprache ergänzt wird.

## Passt dazu

- [Valcoba Integration Kit](https://github.com/valcoba/valcoba-integration-kit):
  Logging und Mail-Alerting für die SAP Cloud Integration, kostenlos und Open Source.

## Sicherheit

Dieses Werkzeug führt konzeptionell beliebigen Code aus. Vor jedem Einsatz
über `localhost` hinaus [SECURITY.md](SECURITY.md) lesen; dort steht auch,
wie eine Schwachstelle gemeldet wird.

## Lizenz und Markenrechte

Lizenziert unter [GPL-3.0](LICENSE).

Dieses Projekt steht in keiner Verbindung zu SAP, wird nicht von SAP
gesponsert oder unterstützt. „SAP“, „SAP Cloud Integration“ und verwandte
Bezeichnungen sind Marken der SAP SE. Die mitgelieferten Laufzeit-Nachbauten
sind ein Clean-Room-Nachbau, ausschließlich für lokale Tests geschrieben, auf
Basis der öffentlich beobachtbaren Script-API-Oberfläche — sie enthalten
keinen SAP-Quellcode.

### Fremdkomponenten

| Komponente | Lizenz | Wo |
|---|---|---|
| [CodeMirror 5](https://codemirror.net/5/) — der Editor der Weboberfläche | MIT | im Repository unter `src/main/resources/ui/assets/codemirror/`, Lizenztext daneben |
| Apache Groovy (`groovy`, `-json`, `-xml`, `-sql`, `-templates`, `-dateutil`) | Apache-2.0 | Maven-Abhängigkeit |
| Apache Commons Lang3, Commons IO | Apache-2.0 | Maven-Abhängigkeit |
| json-lib samt Mitgezogenem (ezmorph, Commons BeanUtils/Collections/Lang/Logging) | Apache-2.0 | Maven-Abhängigkeit |

CodeMirror liegt bewusst im Repository statt auf einem CDN — so funktioniert
die Oberfläche ohne Internetzugang, und nichts aus deinen Scripten verlässt
den eigenen Rechner. Der Lizenztext liegt neben den Dateien.

Alles davon ist permissiv lizenziert und mit der GPL-3.0 dieses Projekts
vereinbar. `mvn dependency:list` zeigt jederzeit den aufgelösten Stand.

---

<img src="src/main/resources/ui/assets/valcoba-logo.png" alt="Valcoba" height="28">

Ursprünglich für den internen Einsatz bei [Valcoba](https://www.valcoba.com),
Your CSV and Quality Partner, entstanden und als Open Source veröffentlicht.
