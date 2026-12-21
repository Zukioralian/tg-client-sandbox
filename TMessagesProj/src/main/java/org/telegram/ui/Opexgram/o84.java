package org.telegram.ui.Opexgram;

public final class o84 {
    public volatile boolean a;
    public Object b;
    public Object c;
    public Object d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                rq5.w(autoCloseable);
            } catch (Exception e) {
                le6.i(e);
            }
        }
    }
}
