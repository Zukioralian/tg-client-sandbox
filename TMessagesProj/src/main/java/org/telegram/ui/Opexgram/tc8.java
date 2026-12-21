package org.telegram.ui.Opexgram;

public final class tc8 implements l44 {
    public static final tc8 a = new tc8();
    public static final zt1 b = new zt1("logEventKey", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("eventCount", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("inferenceDurationStats", yz4.o(s47.k(ur7.class, new op7(3))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        l28 l28Var = (l28) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, l28Var.a);
        m44Var.a(c, l28Var.b);
        m44Var.a(d, l28Var.c);
    }
}
