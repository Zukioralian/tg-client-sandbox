package org.telegram.ui.Opexgram;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

public abstract class s57 {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(sr4 sr4Var) {
        String n = sr4Var.n(StandardCharsets.UTF_8);
        return n != null && n.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = et6.a;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String str3 : split[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str3);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() != 3) {
                bq2.j("Expected 3 decimal places, got: ".concat(trim));
                return 0L;
            }
            j2 += Long.parseLong(trim);
        }
        return j2 * 1000;
    }

    public static void d(sr4 sr4Var) {
        try {
        int i = sr4Var.b;
        if (a(sr4Var)) {
            return;
        }
        sr4Var.N(i);
        throw wr4.a("Expected WEBVTT. Got " + sr4Var.n(StandardCharsets.UTF_8), null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
