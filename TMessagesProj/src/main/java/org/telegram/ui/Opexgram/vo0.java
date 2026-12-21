package org.telegram.ui.Opexgram;

public final class vo0 {
    public byte a;
    public long b;
    public String c;
    public String d;
    public int e;
    public int f;
    public String g;

    public final String a() {
        if (this.f == 0 || this.g.isEmpty()) {
            return this.c;
        }
        return this.c + " \u2014 " + this.g;
    }
}
