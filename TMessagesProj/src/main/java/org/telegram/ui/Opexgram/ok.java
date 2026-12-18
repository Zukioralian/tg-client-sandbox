package org.telegram.ui.Opexgram;

public final class ok {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;

    public ok(String str, long j, long j2, String str2) {
        this.a = str;
        this.b = str.substring(str.lastIndexOf('/') + 1);
        this.c = (int) j;
        this.d = (int) j2;
        this.e = str2;
    }
}
