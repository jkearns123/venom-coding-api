package com.venomcoding.venom_coding_api.report.util;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class CsvUtil {

    private static final char DELIMITER = '|';

    public CsvUtil() {
    }

    public static byte[] toPipeDelimitedBytes(String[] headers, List<String[]> rows) {
        StringBuilder sb = new StringBuilder();
        appendRow(sb, headers);
        for (String[] row : rows) {
            appendRow(sb, row);
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private static void appendRow(StringBuilder sb, String[] row) {
        for (int i = 0; i < row.length; i++) {
            if (i > 0) sb.append(DELIMITER);
            sb.append(escape(row[i]));
        }
        sb.append('\n');
    }

    private static String escape(String v) {
        if (v == null) return "";

        // Quote if it contains delimiter, quotes, or newlines
        boolean mustQuote =
                v.indexOf(DELIMITER) >= 0 ||
                        v.contains("\"") ||
                        v.contains("\n") ||
                        v.contains("\r");

        String escaped = v.replace("\"", "\"\"");
        return mustQuote ? "\"" + escaped + "\"" : escaped;
    }


}
