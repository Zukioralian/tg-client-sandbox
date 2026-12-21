package org.telegram.ui.Opexgram;

public final class z6 {
    public final String a;
    public final int b;
    public transient String c;

    public z6(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final String toString() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String format = String.format("%s:%d", this.a, Integer.valueOf(this.b));
        this.c = format;
        return format;
    }
}
