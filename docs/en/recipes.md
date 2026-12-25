# Recipes

*[Deutsche Version](../de/recipes.md)* · [Back to the README](../../README.md)

Short solutions for common cases. The commands are for macOS and Linux. On Windows use `run.bat`
instead of `./run.sh`; the arguments stay the same.

- [Test a value mapping](#test-a-value-mapping)
- [Use credentials without real passwords](#use-credentials-without-real-passwords)
- [Look at log attachments](#look-at-log-attachments)
- [Move a script to Script Version 2.x](#move-a-script-to-script-version-2x)
- [Check many payloads at once](#check-many-payloads-at-once)
- [Share a test case](#share-a-test-case)

## Test a value mapping

Your script calls `ValueMappingApi.getMappedValue(..)`. On the tenant this needs a deployed value
mapping. Here a CSV file is enough, in the format that the Integration Suite imports:

```csv
Alerting|InterfaceId,Alerting|Recipient
IF-0042,team-finance@example.com
IF-0043,"team-logistics@example.com,operations@example.com"
```

Paste it into the **Value Mappings** tab and run the script. To see it work, load
`examples/RecipientLookup.groovy` and set the property `interfaceId` to `IF-0042`.

![The CSV at the top, the recipient that was found below](../images/en/value-mapping.png)

Without a matching entry `getMappedValue` returns `null`. Test that case too: set `interfaceId` to
`IF-9999`, and the script has to fall back to its default.

**A real script to try:** `findRecipient.groovy` from the
[Valcoba Integration Kit](https://github.com/valcoba/valcoba-integration-kit) does the same for
alert mails. Download it into the `scripts` folder and run it unchanged:

```bash
./run.sh run --script scripts/findRecipient.groovy \
  --config examples/config-value-mapping.json \
  --property alertInterfaceId=IF-0042 \
  --property alertDefaultRecipient=it@example.com
```

`out/properties.json` then contains `alertRecipient` with the address from the CSV file.

## Use credentials without real passwords

Your script reads a user from the secure store. Add the alias in the **Credentials** tab with an
invented user and password. The script only cares that the alias exists.

![Alias, user and hidden password at the top, the resulting Authorization header below](../images/en/credentials.png)

You can try it with `examples/BasicAuthHeader.groovy` and the property `credentialAlias` set to
`ERP_Test`. The header the script builds appears under **Result headers**.

- The password is never stored. After a reload the alias and the user are still there, the password is not.
- `getPassword()` returns a `char[]`, just like on the tenant. Use `new String(credential.getPassword())`.
- A missing alias throws a `SecureStoreException`, so you can test your error handling as well.

## Look at log attachments

Everything the script writes with `messageLog.addAttachmentAsString(..)` ends up in the
**Attachments** tab. On the command line it is written to `out/attachments/`.

Also run the script once with **messageLog active** switched off, or with `--no-messagelog`.
`getMessageLog(..)` then returns `null`, as it can on the tenant. If your script fails, use the
safe form:

```groovy
def messageLog = messageLogFactory.getMessageLog(message)
messageLog?.addAttachmentAsString('Payload', body, 'text/plain')
```

## Move a script to Script Version 2.x

Script Version 2.x runs on Groovy 4. These three changes cover the usual trouble:

| Before (1.x) | After (2.x) |
|---|---|
| `import com.sap.gateway.ip.core.customdev.util.Message` | `import com.sap.it.script.v2.api.Message` |
| `groovy.util.XmlSlurper`, or no import at all | `import groovy.xml.XmlSlurper` |
| `System.currentTimeMillis()`, `System.lineSeparator()` | `java.time.Instant.now().toEpochMilli()`, `'\n'` |

The last line surprises most people: the tenant rejects the class `System` in Script Version 2.x.
Locally the script would run, so the inspector warns you.

1. Run the old script and save the result: `./run.sh run --script old.groovy --body input.xml --outdir out/old`
2. Make the changes and run the new one: `./run.sh run --script new.groovy --body input.xml --outdir out/new`
3. Compare both: `diff -r out/old out/new`

No output from `diff` means that nothing changed. Note that the ZIP contains Groovy 4, so an old
script that needs `groovy.util.XmlSlurper` doesn't run there. For the first step you then need
[the Groovy 3 build](reference.md#script-generations-and-groovy-versions).

`examples/PerPersonToXml.groovy` and `PerPersonToXml_v2.groovy` show the same script in both versions.

## Check many payloads at once

Put your payloads into one folder and let a loop run them. The exit code tells you whether the
script got through: `0` is fine, `1` means the script failed.

```bash
for f in examples/PerPerson_*.json; do
  n=$(basename "$f" .json)
  ./run.sh run --config examples/config.json --body "$f" --outdir "out/$n" --quiet \
    && echo "ok     $n" || echo "FAILED $n"
done
```

To notice unwanted changes as well, keep the results of a good run and compare later ones with
`diff -r`. The project tests itself in exactly this way, see `smoke.sh` and `smoke.bat`.

## Share a test case

Script, payload and a `config.json` in one folder are a complete test case that a colleague can run:

```json
{
  "script": "MyScript.groovy",
  "body": "input.json",
  "properties": { "currency": "CHF" },
  "credentials": { "ERP_Test": { "user": "demo", "password": "invented" } },
  "valueMappings": [ "value-mapping.csv" ]
}
```

```bash
./run.sh run --config my-test/config.json
```

Paths are relative to the `config.json`. Check the payload for personal data before you pass it on.
