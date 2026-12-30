package org.telegram.ui.Opexgram;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class qg2 {
    public static final Map<String, String> a;
    public static final Pattern b;

    static {
        HashMap<String, String> entities = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                qg2.class.getResourceAsStream("/org/commonmark/internal/util/entities.properties"),
                Charset.forName("UTF-8")))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isEmpty()) {
                    int separator = line.indexOf('=');
                    entities.put(line.substring(0, separator), line.substring(separator + 1));
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed reading data for HTML named character references", e);
        }
        entities.put("NewLine", "\n");
        a = entities;
        b = Pattern.compile("^&#[Xx]?");
    }

    public static String a(String reference) {
        Matcher matcher = b.matcher(reference);
        if (!matcher.find()) {
            String value = a.get(reference.substring(1, reference.length() - 1));
            return value != null ? value : reference;
        }
        try {
            int codePoint = Integer.parseInt(reference.substring(matcher.end(), reference.length() - 1),
                    matcher.end() == 2 ? 10 : 16);
            return codePoint == 0 ? "\ufffd" : new String(Character.toChars(codePoint));
        } catch (IllegalArgumentException e) {
            return "\ufffd";
        }
    }
}
