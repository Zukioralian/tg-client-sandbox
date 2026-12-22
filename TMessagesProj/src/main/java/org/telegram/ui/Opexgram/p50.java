package org.telegram.ui.Opexgram;

public final class p50 {
    public final Object a;
    public final String b;

    public p50(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final String a() {
        return "[" + this.b + ", " + s50.i(this.a.getClass()) + "]";
    }

    public final String toString() {
        return a();
    }
}
