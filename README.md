# CPI Groovy Tester

[![Build](https://github.com/valcoba/v-cpi-groovy-tester/actions/workflows/ci.yml/badge.svg)](https://github.com/valcoba/v-cpi-groovy-tester/actions/workflows/ci.yml)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-orange.svg)](docs/en/reference.md#requirements)

*[Deutsche Version](README.de.md)*

Test Groovy scripts for SAP Cloud Integration on your own computer. The script runs
**unchanged**, exactly as it comes from your integration flow. No deploying, no sending a
message, no searching the monitor.

![Web UI: the script on the left, the input top right, the result below](docs/images/en/first-run.png)

- **Finds mistakes while you type:** a body that is read twice, a password in the code, a class
  that the tenant rejects.
- **Shows every step:** move back and forth through a run and see the variables at each point.
- **Brings what your script expects:** headers, properties, message log, credentials and value mappings.
- **Handles both generations:** Script Version 1.x and 2.x, detected automatically.
- **Stays on your computer:** no cloud, no telemetry, no internet connection needed.

## Quick start

1. Install Java 17 or newer.
2. Download the ZIP from the [latest release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest) and unpack it.
3. Start `ui.bat` (Windows) or `./ui.sh` (macOS/Linux). The browser opens on its own.

You prefer the command line, or want to test in a pipeline?

```bash
./run.sh run --config testdata/config.json --outdir out
```

## Documentation

| | |
|---|---|
| **[Getting started](docs/en/getting-started.md)** | Your first script in five minutes, with pictures |
| **[Recipes](docs/en/recipes.md)** | Value mappings, credentials, attachments, moving to Script Version 2.x |
| **[Troubleshooting](docs/en/troubleshooting.md)** | When something doesn't start or run |
| **[Reference](docs/en/reference.md)** | Command line, `config.json`, inspector rules, emulated classes, building it yourself |
| **[Feature overview](FEATURES.md)** | Everything the tool can do, sorted by area |

## Contributing

Issues and pull requests are welcome — see [CONTRIBUTING.md](CONTRIBUTING.md)
for the development setup, how the v1/v2 Message mocks relate, and how to
add a UI language.

## Related

- [Valcoba Integration Kit](https://github.com/valcoba/valcoba-integration-kit):
  logging and mail alerting for SAP Cloud Integration, free and open source.

## Security

This tool runs arbitrary code by design; read
[SECURITY.md](SECURITY.md) before exposing it beyond `localhost`, and use it
to report a vulnerability.

## License and trademarks

Licensed under [GPL-3.0](LICENSE).

This project is not affiliated with, sponsored by, or endorsed by SAP. "SAP",
"SAP Cloud Integration", and related marks are trademarks of SAP SE. The
bundled runtime mocks are a clean-room reimplementation written for local
testing only, based on the publicly observable Script API surface — they
contain no SAP source code.

### Third-party components

| Component | License | Where |
|---|---|---|
| [CodeMirror 5](https://codemirror.net/5/) — the editor in the web UI | MIT | committed under `src/main/resources/ui/assets/codemirror/`, license text next to it |
| Apache Groovy (`groovy`, `-json`, `-xml`, `-sql`, `-templates`, `-dateutil`) | Apache-2.0 | Maven dependency |
| Apache Commons Lang3, Commons IO | Apache-2.0 | Maven dependency |
| json-lib, and what it pulls in (ezmorph, Commons BeanUtils/Collections/Lang/Logging) | Apache-2.0 | Maven dependency |

CodeMirror is committed to this repository rather than loaded from a CDN, so
the UI keeps working without an internet connection and nothing about your
scripts leaves your machine. Its license text sits next to the files.

Everything above is permissively licensed and compatible with this project's
GPL-3.0. `mvn dependency:list` shows the resolved set at any time.

---

<img src="src/main/resources/ui/assets/valcoba-logo.png" alt="Valcoba" height="28">

Originally built for internal use at [Valcoba](https://www.valcoba.com),
your CSV and Quality partner, and shared as open source.
