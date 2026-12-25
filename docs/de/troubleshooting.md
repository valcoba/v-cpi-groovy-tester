# Hilfe bei Problemen

*[English version](../en/troubleshooting.md)* · [Zurück zum README](../../README.de.md)

## Der Tester startet nicht

| Was du siehst | Warum | Was hilft |
|---|---|---|
| `Java was not found`, `java: command not found` | Java fehlt oder ist nicht im PATH | Java 17 oder neuer installieren, zum Beispiel [Eclipse Temurin](https://adoptium.net), und ein neues Terminal öffnen |
| `Could not find or load main class @jvm.options` | Java 8 ist aktiv | Mit `java -version` prüfen, dann Java 17 oder neuer installieren |
| `UnsupportedClassVersionError` | Java ist älter als 17 | Wie oben |
| `JAR missing - build it first` | Du hast den Quellcode statt des fertigen ZIP geladen | `v-cpi-groovy-tester-….zip` aus dem [Release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest) nehmen, nicht «Source code» |
| Dieselbe Meldung, obwohl es das richtige ZIP ist | `ui.bat` wurde direkt im ZIP gestartet | Das ZIP zuerst entpacken |
| `Port 8899 is already in use` | Der Tester läuft noch in einem anderen Fenster | Dieses Fenster verwenden oder mit `--port 9000` starten |
| `Permission denied` bei `./ui.sh` | Die Datei hat ihr Ausführungsrecht verloren | `chmod +x *.sh` oder mit `bash ui.sh` starten |

## Das Script läuft nicht

| Was du siehst | Warum | Was hilft |
|---|---|---|
| `unable to resolve class groovy.util.XmlSlurper` | Die Klasse ist in Groovy 4 umgezogen | `import groovy.xml.XmlSlurper` |
| `unable to resolve class com.sap.…` | Diese SAP-Klasse bildet der Tester nicht nach | In der [Liste der nachgebauten Klassen](reference.md#was-nachgebaut-ist) nachsehen und ein Issue eröffnen |
| `MissingMethodException` bei `message` | Diese Methode kennt der Tester noch nicht | Issue mit dem Namen der Methode eröffnen |
| `No credential with alias …` | Der Alias fehlt im Testfall | Im Tab Credentials ergänzen. Nach dem Neuladen auch das Passwort neu eingeben |
| `the header row needs "Agency\|Identifier"` | Die erste Zeile des Value Mappings stimmt nicht | Siehe [Rezept](recipes.md#ein-value-mapping-testen) |
| `File not found or outside the working directory` | Die Oberfläche liest nur Dateien im eigenen Ordner | Datei in den Ordner des Testers kopieren |

## Hier läuft es, auf dem Tenant nicht

- **Die Klasse `System`:** Der Tenant lehnt sie in Script Version 2.x ab. Der Inspector warnt davor.
- **Der Body ist leer:** `getBody()` ohne Typ liefert einen Stream, den man nur einmal lesen kann. Nimm `getBody(java.lang.String)`.
- **`messageLog` ist `null`:** siehe [Attachments aus dem Log ansehen](recipes.md#attachments-aus-dem-log-ansehen).
- **Ein Header oder eine Property fehlt:** Vergleiche deinen Testfall mit einem Trace der echten Nachricht.
- **Alles andere:** siehe [Unterschiede zur echten Laufzeit](reference.md#unterschiede-zur-echten-cpi-laufzeit).

## Kommst du nicht weiter?

[Eröffne ein Issue](https://github.com/valcoba/v-cpi-groovy-tester/issues) mit der Fehlermeldung, der
Ausgabe von `java -version` und deinem Betriebssystem. Bitte keine echten Nachrichten oder Passwörter,
Issues sind öffentlich.
