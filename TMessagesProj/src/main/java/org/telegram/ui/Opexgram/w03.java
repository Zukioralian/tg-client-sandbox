package org.telegram.ui.Opexgram;

public final class w03 {
    public int a;
    public String b;
    public String c;

    public w03(String str, String... strArr) {
        String prefix = "";
        if (strArr.length > 0) {
            StringBuilder builder = new StringBuilder("[");
            for (String value : strArr) {
                if (builder.length() > 1) {
                    builder.append(",");
                }
                builder.append(value);
            }
            prefix = builder.append("] ").toString();
        }
        this.c = prefix;
        this.b = str;
        vy8.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int priority = 2;
        while (priority <= 7 && !android.util.Log.isLoggable(this.b, priority)) {
            priority++;
        }
        this.a = priority;
    }

    public final void a(String str, Object[] objArr) {
        if (this.a <= 3) {
            android.util.Log.d(this.b, b(str, objArr));
        }
    }

    public final String b(String str, Object[] objArr) {
        if (objArr.length > 0) {
            str = String.format(java.util.Locale.US, str, objArr);
        }
        return this.c.concat(str);
    }
    public w03() {
    }

}
