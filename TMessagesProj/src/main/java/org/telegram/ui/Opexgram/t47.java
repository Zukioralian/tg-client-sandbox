package org.telegram.ui.Opexgram;

public class t47 extends Exception {
    public final int a;

    public t47(int i, String str) {
        super(str);
        this.a = i;
    }

    public t47(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
