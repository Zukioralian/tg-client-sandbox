package org.telegram.ui.Opexgram;

public final class b58 implements l44 {
    public static final b58 a = new b58();
    public static final zt1 b = new zt1("logEventKey", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("eventCount", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("inferenceDurationStats", yz4.o(s47.l(yt7.class, new qs7(3))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        iz7 iz7Var = (iz7) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, iz7Var.a);
        m44Var.a(c, iz7Var.b);
        m44Var.a(d, iz7Var.c);
    }
}
