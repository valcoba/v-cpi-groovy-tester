# Rezepte

*[English version](../en/recipes.md)* · [Zurück zum README](../../README.de.md)

Kurze Lösungen für häufige Fälle. Die Befehle gelten für macOS und Linux. Unter Windows nimmst du
`run.bat` statt `./run.sh`, die Argumente bleiben gleich.

- [Ein Value Mapping testen](#ein-value-mapping-testen)
- [Zugangsdaten ohne echte Passwörter](#zugangsdaten-ohne-echte-passwörter)
- [Attachments aus dem Log ansehen](#attachments-aus-dem-log-ansehen)
- [Ein Script auf Script Version 2.x umstellen](#ein-script-auf-script-version-2x-umstellen)
- [Viele Nachrichten auf einmal prüfen](#viele-nachrichten-auf-einmal-prüfen)
- [Einen Testfall weitergeben](#einen-testfall-weitergeben)

## Ein Value Mapping testen

Dein Script ruft `ValueMappingApi.getMappedValue(..)` auf. Auf dem Tenant braucht es dafür ein
deploytes Value Mapping. Hier genügt eine CSV-Datei, im selben Format, das die Integration Suite
importiert:

```csv
Alerting|InterfaceId,Alerting|Recipient
IF-0042,team-finance@example.com
IF-0043,"team-logistics@example.com,operations@example.com"
```

Füge sie im Tab **Value Mappings** ein und führe das Script aus. Zum Ausprobieren lädst du
`examples/RecipientLookup.groovy` und setzt die Property `interfaceId` auf `IF-0042`.

![Oben die CSV-Daten, unten der gefundene Empfänger](../images/de/value-mapping.png)

Ohne passenden Eintrag liefert `getMappedValue` den Wert `null`. Teste auch das: Setz `interfaceId`
auf `IF-9999`, dann muss das Script seinen Standardwert nehmen.

**Ein echtes Script zum Ausprobieren:** `findRecipient.groovy` aus dem
[Valcoba Integration Kit](https://github.com/valcoba/valcoba-integration-kit) macht dasselbe für
Alarm-Mails. Lade es in den Ordner `scripts` und führe es unverändert aus:

```bash
./run.sh run --script scripts/findRecipient.groovy \
  --config examples/config-value-mapping.json \
  --property alertInterfaceId=IF-0042 \
  --property alertDefaultRecipient=it@example.com
```

In `out/properties.json` steht danach `alertRecipient` mit der Adresse aus der CSV-Datei.

## Zugangsdaten ohne echte Passwörter

Dein Script holt einen Benutzer aus dem Secure Store. Trag den Alias im Tab **Credentials** ein, mit
erfundenem Benutzer und Passwort. Dem Script ist nur wichtig, dass es den Alias gibt.

![Oben Alias, Benutzer und verdecktes Passwort, unten der erzeugte Authorization-Header](../images/de/credentials.png)

Ausprobieren kannst du es mit `examples/BasicAuthHeader.groovy` und der Property `credentialAlias`
mit dem Wert `ERP_Test`. Der Header, den das Script baut, erscheint unter **Ergebnis-Header**.

- Das Passwort wird nie gespeichert. Nach dem Neuladen sind Alias und Benutzer noch da, das Passwort nicht.
- `getPassword()` liefert ein `char[]`, genau wie auf dem Tenant. Nimm `new String(credential.getPassword())`.
- Fehlt der Alias, kommt eine `SecureStoreException`. So kannst du auch deine Fehlerbehandlung testen.

## Attachments aus dem Log ansehen

Alles, was das Script mit `messageLog.addAttachmentAsString(..)` schreibt, landet im Tab
**Attachments**. Auf der Kommandozeile liegt es unter `out/attachments/`.

Führ das Script auch einmal mit ausgeschaltetem **messageLog aktiv** aus, oder mit
`--no-messagelog`. `getMessageLog(..)` liefert dann `null`, wie es auf dem Tenant auch vorkommen
kann. Bricht dein Script ab, hilft die sichere Schreibweise:

```groovy
def messageLog = messageLogFactory.getMessageLog(message)
messageLog?.addAttachmentAsString('Payload', body, 'text/plain')
```

## Ein Script auf Script Version 2.x umstellen

Script Version 2.x läuft mit Groovy 4. Diese drei Änderungen decken den üblichen Ärger ab:

| Vorher (1.x) | Nachher (2.x) |
|---|---|
| `import com.sap.gateway.ip.core.customdev.util.Message` | `import com.sap.it.script.v2.api.Message` |
| `groovy.util.XmlSlurper` oder gar kein Import | `import groovy.xml.XmlSlurper` |
| `System.currentTimeMillis()`, `System.lineSeparator()` | `java.time.Instant.now().toEpochMilli()`, `'\n'` |

Die letzte Zeile überrascht die meisten: Der Tenant lehnt die Klasse `System` in Script Version 2.x
ab. Lokal würde das Script laufen, deshalb warnt dich der Inspector.

1. Altes Script ausführen und das Ergebnis aufheben: `./run.sh run --script alt.groovy --body input.xml --outdir out/alt`
2. Script anpassen und neu ausführen: `./run.sh run --script neu.groovy --body input.xml --outdir out/neu`
3. Beides vergleichen: `diff -r out/alt out/neu`

Gibt `diff` nichts aus, hat sich nichts geändert. Das ZIP enthält allerdings Groovy 4. Ein altes
Script, das `groovy.util.XmlSlurper` braucht, läuft damit nicht. Für den ersten Schritt brauchst du
dann [den Build mit Groovy 3](reference.md#script-generationen-und-groovy-versionen).

`examples/PerPersonToXml.groovy` und `PerPersonToXml_v2.groovy` zeigen dasselbe Script in beiden Versionen.

## Viele Nachrichten auf einmal prüfen

Leg deine Nachrichten in einen Ordner und lass eine Schleife darüberlaufen. Der Exit-Code verrät, ob
das Script durchgelaufen ist: `0` ist in Ordnung, bei `1` ist das Script gescheitert.

```bash
for f in examples/PerPerson_*.json; do
  n=$(basename "$f" .json)
  ./run.sh run --config examples/config.json --body "$f" --outdir "out/$n" --quiet \
    && echo "ok     $n" || echo "FEHLER $n"
done
```

Willst du auch ungewollte Änderungen bemerken, heb die Ergebnisse eines guten Laufs auf und
vergleiche spätere mit `diff -r`. Genau so testet sich das Projekt selbst, siehe `smoke.sh` und
`smoke.bat`.

## Einen Testfall weitergeben

Script, Nachricht und eine `config.json` in einem Ordner sind ein vollständiger Testfall, den auch
eine Kollegin oder ein Kollege ausführen kann:

```json
{
  "script": "MeinScript.groovy",
  "body": "input.json",
  "properties": { "currency": "CHF" },
  "credentials": { "ERP_Test": { "user": "demo", "password": "erfunden" } },
  "valueMappings": [ "value-mapping.csv" ]
}
```

```bash
./run.sh run --config mein-test/config.json
```

Pfade gelten relativ zur `config.json`. Prüf die Nachricht auf Personendaten, bevor du sie weitergibst.
