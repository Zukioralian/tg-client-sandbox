package org.telegram.ui.Opexgram;

public final class lk {
    public int a;
    public byte b;
    public String c;
    public String d;
    public Object e;

    public lk() {
        this.b = 0x2a;
        this.c = "";
        this.d = "";
        this.e = "";
    }

    public lk(String str, int i, String str2, String str3, long j) {
        this.b = (byte) i;
        this.c = str.concat(str2);
        this.d = str2;
        this.a = (int) j;
        this.e = str3;
    }
}
