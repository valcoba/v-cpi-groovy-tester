# Your first script in five minutes

*[Deutsche Version](../de/getting-started.md)* · [Back to the README](../../README.md)

You need Java 17 or newer and the unpacked ZIP from the
[latest release](https://github.com/valcoba/v-cpi-groovy-tester/releases/latest).

## 1. Start it

Double-click `ui.bat` on Windows, or run `./ui.sh` in a terminal on macOS and Linux.
Your browser opens `http://localhost:8899`. Leave the terminal window open, because the
tester stops when you close it.

## 2. Run the bundled example

1. On the left, enter `scripts/OrderToXml_v2.groovy` next to **Script** and click **Load**.
2. On the right, click **Load** next to `testdata/order.json`.
3. Click **Run**, or press `Ctrl`+`Enter` (`⌘`+`Enter` on a Mac).

![The script on the left, the JSON input top right, the XML result below it](../images/en/first-run.png)

The JSON order became XML. The other tabs at the bottom show what else the script left behind:
headers, properties, attachments and everything it printed.

Now open the **Properties** tab at the top, change `currency` from `EUR` to `CHF` and run it
again. The new currency appears in the result.

## 3. Use your own script

1. Open your integration flow in the Integration Suite, select the script step and open the script.
2. Copy the whole script and paste it into the editor on the left. **Don't change anything**, not
   even the import of the `Message` class.
3. Paste a payload into **Input**. Use invented or anonymised data if you plan to share the test case.
4. Add the headers and properties that your flow sets before the script step.
5. Click **Run**.

Not sure which properties the script needs? Look below the editor. The inspector lists every
property and header that the script reads and your test case doesn't set.

## 4. Fix problems before you run anything

The inspector checks the script while you type. It knows typical CPI traps that a normal Groovy
editor accepts without a word.

![Five findings below the script, each with its line number](../images/en/inspector.png)

In this example it finds a password in the code, a message log that can be `null`, a body that is
read twice, the class `System`, which the tenant rejects, and a property nobody sets. Click a line
to jump to the spot.

## 5. See what the script really does

The result is wrong and you don't know why? Click **⏱ Trace** instead of Run. The tester records
every step, and you can move back and forth through it.

![Line 23 is highlighted, the variables at that moment are listed on the right](../images/en/trace.png)

For each step you see the line, the variables at that moment and what changed in the message. You
no longer need `println` everywhere.

## 6. Put it back

Copy the script back into your integration flow, save and deploy. It is still the same script, so
there is nothing to undo.

One thing remains: the tester replaces the script step, not the tenant. Run one real message
through the flow before you call it done. The
[differences from the real runtime](reference.md#differences-from-the-real-cpi-runtime) are listed
in the reference.

## What next?

- [Recipes](recipes.md): value mappings, credentials, attachments, moving to Script Version 2.x
- [Troubleshooting](troubleshooting.md): when something doesn't start or run
- [Reference](reference.md): every option and every rule
