package org.telegram.ui.Opexgram;

public final class x02 {
    public static final x02 d = new x02("", "", false);
    public final String a;
    public final String b;
    public final boolean c;

    static {
        new x02("\n", "  ", true);
    }

    public x02(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            bq2.j("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            bq2.j("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
