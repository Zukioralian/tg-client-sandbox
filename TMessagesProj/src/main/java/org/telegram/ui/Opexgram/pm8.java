package org.telegram.ui.Opexgram;

public final class pm8 implements l44 {
    public static final pm8 a = new pm8();
    public static final zt1 b = new zt1("detectorOptions", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("errorCodes", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("totalInitializationMs", yz4.o(s47.l(yt7.class, new qs7(3))));
    public static final zt1 e = new zt1("loggingInitializationMs", yz4.o(s47.l(yt7.class, new qs7(4))));
    public static final zt1 f = new zt1("otherErrors", yz4.o(s47.l(yt7.class, new qs7(5))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        u69 u69Var = (u69) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, u69Var.a);
        m44Var.a(c, u69Var.b);
        m44Var.a(d, null);
        m44Var.a(e, null);
        m44Var.a(f, null);
    }
}
