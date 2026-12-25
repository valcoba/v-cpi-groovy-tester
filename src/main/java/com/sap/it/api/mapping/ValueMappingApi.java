package com.sap.it.api.mapping;

import java.util.ArrayList;
import java.util.List;

/**
 * Lokaler Nachbau von com.sap.it.api.mapping.ValueMappingApi.
 *
 * Die Werte kommen aus CSV-Dateien im Format, das auch der Value-Mapping-Editor
 * der Integration Suite importiert: die Kopfzeile nennt pro Spalte
 * "Agency|Identifier", jede weitere Zeile ist ein Satz zusammengehoeriger Werte.
 *
 *   Alerting|InterfaceId,Alerting|Recipient
 *   IF-0042,team-finance@example.com
 *
 * Mehrere Tabellen in einem Text werden durch eine Leerzeile getrennt.
 */
public class ValueMappingApi {

    private static final class Table {
        final List<String> columns = new ArrayList<String>();
        final List<List<String>> rows = new ArrayList<List<String>>();
    }

    private final List<Table> tables = new ArrayList<Table>();

    /**
     * Liefert den Zielwert oder null, wenn es keinen passenden Eintrag gibt.
     * Bei mehreren Treffern gewinnt der erste.
     */
    public String getMappedValue(String sourceAgency, String sourceIdentifier, String sourceValue,
                                 String targetAgency, String targetIdentifier) {
        if (sourceValue == null) {
            return null;
        }
        String source = sourceAgency + "|" + sourceIdentifier;
        String target = targetAgency + "|" + targetIdentifier;
        for (Table table : tables) {
            int from = table.columns.indexOf(source);
            int to = table.columns.indexOf(target);
            if (from < 0 || to < 0) {
                continue;
            }
            for (List<String> row : table.rows) {
                if (from < row.size() && to < row.size()
                        && sourceValue.equals(row.get(from)) && !row.get(to).isEmpty()) {
                    return row.get(to);
                }
            }
        }
        return null;
    }

    /** Nimmt eine oder mehrere Tabellen im CSV-Format auf (siehe Klassenkommentar). */
    public void addCsv(String csv) {
        if (csv == null) {
            return;
        }
        String text = csv.startsWith("\uFEFF") ? csv.substring(1) : csv;
        Table table = null;
        for (List<String> row : parse(text)) {
            if (row.size() == 1 && row.get(0).trim().isEmpty()) {
                table = null;            // Leerzeile: danach folgt eine neue Kopfzeile
                continue;
            }
            if (table == null) {
                table = new Table();
                for (String column : row) {
                    String name = column.trim();
                    if (name.indexOf('|') <= 0) {
                        throw new IllegalArgumentException("Value mapping: the header row needs "
                                + "\"Agency|Identifier\" in every column, found: \"" + name + "\"");
                    }
                    table.columns.add(name);
                }
                tables.add(table);
            } else {
                table.rows.add(row);
            }
        }
    }

    /** CSV mit Komma als Trenner und doppelten Anfuehrungszeichen, wie im Editor der Integration Suite. */
    private static List<List<String>> parse(String text) {
        List<List<String>> rows = new ArrayList<List<String>>();
        List<String> row = new ArrayList<String>();
        StringBuilder cell = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (quoted) {
                if (c == '"' && i + 1 < text.length() && text.charAt(i + 1) == '"') {
                    cell.append('"');
                    i++;
                } else if (c == '"') {
                    quoted = false;
                } else {
                    cell.append(c);
                }
            } else if (c == '"') {
                quoted = true;
            } else if (c == ',') {
                row.add(cell.toString());
                cell.setLength(0);
            } else if (c == '\n') {
                row.add(cell.toString());
                cell.setLength(0);
                rows.add(row);
                row = new ArrayList<String>();
            } else if (c != '\r') {
                cell.append(c);
            }
        }
        if (cell.length() > 0 || !row.isEmpty()) {
            row.add(cell.toString());
            rows.add(row);
        }
        return rows;
    }
}
