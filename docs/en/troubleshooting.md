# Troubleshooting

*[Deutsche Version](../de/troubleshooting.md)* · [Back to the README](../../README.md)

## It doesn't start

| What you see | Why | What to do |
|---|---|---|
| `Java was not found`, `java: command not found` | Java is missing or not in the PATH | Install Java 17 or newer, for example [Eclipse Temurin](https://adoptium.net), and open a new terminal |
| `Could not find or load main class @jvm.options` | Java 8 is active | Check with `java -version`, then install Java 17 or newer |
| `UnsupportedClassVersionError` | Java is older than 17 | Same as above |
| `JAR missing - build it first` | You downloaded the source code instead of the finished ZIP | Take `v-cpi-groovy-tester-….zip` from the [release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest), not "Source code" |
| The same message, although it is the right ZIP | `ui.bat` was started inside the ZIP | Unpack the ZIP first |
| `Port 8899 is already in use` | The tester is still running in another window | Use that window, or start with `--port 9000` |
| `Permission denied` for `./ui.sh` | The file lost its execute permission | `chmod +x *.sh`, or start it with `bash ui.sh` |

## The script doesn't run

| What you see | Why | What to do |
|---|---|---|
| `unable to resolve class groovy.util.XmlSlurper` | The class moved in Groovy 4 | `import groovy.xml.XmlSlurper` |
| `unable to resolve class com.sap.…` | The tester doesn't emulate this SAP class | See the [list of emulated classes](reference.md#what-is-emulated) and open an issue |
| `MissingMethodException` on `message` | The tester doesn't know this method yet | Open an issue with the method name |
| `No credential with alias …` | The alias is missing from the test case | Add it in the Credentials tab. After a reload you also have to enter the password again |
| `the header row needs "Agency\|Identifier"` | The first line of the value mapping is wrong | See the [recipe](recipes.md#test-a-value-mapping) |
| `File not found or outside the working directory` | The UI only reads files inside its own folder | Copy the file into the folder of the tester |

## It works here but not on the tenant

- **The class `System`:** the tenant rejects it in Script Version 2.x. The inspector warns you.
- **The body is empty:** `getBody()` without a type returns a stream that can only be read once. Use `getBody(java.lang.String)`.
- **`messageLog` is `null`:** see [Look at log attachments](recipes.md#look-at-log-attachments).
- **A header or property is missing:** compare your test case with a trace of the real message.
- **Everything else:** see the [differences from the real runtime](reference.md#differences-from-the-real-cpi-runtime).

## Still stuck?

[Open an issue](https://github.com/valcoba/v-cpi-groovy-tester/issues) with the error message, the
output of `java -version` and your operating system. Please don't post real payloads or passwords.
Issues are public.
