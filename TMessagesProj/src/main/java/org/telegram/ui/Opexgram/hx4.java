package org.telegram.ui.Opexgram;
import android.os.Bundle;

public abstract class hx4 extends Exception {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String h;
    public static final String l;
    public static final String n;
    public final int a;
    public final long b;
    public final Bundle c;

    static {
        String str = et6.a;
        d = "0";
        e = "1";
        f = "2";
        h = "3";
        l = "4";
        n = "5";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx4(String str, Throwable th, int i, long j) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        this.a = i;
        this.c = bundle;
        this.b = j;
    }
}
