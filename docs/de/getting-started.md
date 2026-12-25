# Dein erstes Script in fünf Minuten

*[English version](../en/getting-started.md)* · [Zurück zum README](../../README.de.md)

Du brauchst Java 17 oder neuer und das entpackte ZIP aus dem
[aktuellen Release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest).

## 1. Starten

Unter Windows ein Doppelklick auf `ui.bat`, unter macOS und Linux `./ui.sh` im Terminal. Der
Browser öffnet `http://localhost:8899`. Lass das Terminalfenster offen, denn der Tester stoppt,
sobald du es schliesst.

## 2. Das mitgelieferte Beispiel ausführen

1. Links neben **Script** `scripts/OrderToXml_v2.groovy` eintragen und auf **Laden** klicken.
2. Rechts neben `testdata/order.json` auf **Laden** klicken.
3. Auf **Ausführen** klicken oder `Ctrl`+`Enter` drücken (`⌘`+`Enter` auf dem Mac).

![Links das Script, oben rechts die JSON-Eingabe, darunter das XML-Ergebnis](../images/de/first-run.png)

Aus der JSON-Bestellung ist XML geworden. Die anderen Tabs unten zeigen, was das Script sonst noch
hinterlassen hat: Header, Properties, Attachments und alles, was es ausgegeben hat.

Öffne jetzt oben den Tab **Properties**, ändere `currency` von `EUR` auf `CHF` und führe das Script
noch einmal aus. Im Ergebnis steht die neue Währung.

## 3. Dein eigenes Script verwenden

1. In der Integration Suite deinen Integration Flow öffnen, den Script-Schritt auswählen und das Script öffnen.
2. Das ganze Script kopieren und links in den Editor einfügen. **Nichts anpassen**, auch nicht den
   Import der `Message`-Klasse.
3. Unter **Input** eine Nachricht einfügen. Nimm erfundene oder anonymisierte Daten, wenn du den Testfall weitergeben willst.
4. Die Header und Properties ergänzen, die dein Flow vor dem Script-Schritt setzt.
5. Auf **Ausführen** klicken.

Du weisst nicht, welche Properties das Script braucht? Schau unter den Editor. Der Inspector listet
alle Properties und Header auf, die das Script liest und dein Testfall nicht setzt.

## 4. Fehler finden, bevor etwas läuft

Der Inspector prüft das Script schon beim Tippen. Er kennt typische CPI-Stolperfallen, die ein
normaler Groovy-Editor kommentarlos durchlässt.

![Fünf Befunde unter dem Script, jeder mit Zeilennummer](../images/de/inspector.png)

Hier findet er ein Passwort im Code, ein MessageLog, das `null` sein kann, einen doppelt gelesenen
Body, die Klasse `System`, die der Tenant ablehnt, und eine Property, die niemand setzt. Ein Klick
auf eine Meldung springt zur Stelle.

## 5. Sehen, was das Script wirklich tut

Das Ergebnis ist falsch, und du weisst nicht, warum? Klick auf **⏱ Trace** statt auf Ausführen. Der
Tester zeichnet jeden Schritt auf, und du kannst darin vor- und zurückgehen.

![Zeile 23 ist markiert, rechts stehen die Variablen zu diesem Zeitpunkt](../images/de/trace.png)

Zu jedem Schritt siehst du die Zeile, die Variablen in diesem Moment und was sich an der Nachricht
geändert hat. Überall `println` einzubauen, kannst du dir damit sparen.

## 6. Zurück in die Integration Suite

Script zurück in den Integration Flow kopieren, speichern, deployen. Es ist immer noch dasselbe
Script, du musst also nichts zurückbauen.

Eines bleibt: Der Tester ersetzt den Script-Schritt, nicht den Tenant. Schick eine echte Nachricht
durch den Flow, bevor du einen Haken dahinter machst. Die
[Unterschiede zur echten Laufzeit](reference.md#unterschiede-zur-echten-cpi-laufzeit) stehen im
Nachschlagewerk.

## Wie weiter?

- [Rezepte](recipes.md): Value Mappings, Zugangsdaten, Attachments, Umstieg auf Script Version 2.x
- [Hilfe bei Problemen](troubleshooting.md): wenn etwas nicht startet oder nicht läuft
- [Nachschlagen](reference.md): alle Optionen und alle Regeln
