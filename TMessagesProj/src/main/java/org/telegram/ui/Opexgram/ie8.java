package org.telegram.ui.Opexgram;

public final class ie8 implements l44 {
    public static final ie8 a = new ie8();
    public static final zt1 b = new zt1("maxMs", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("minMs", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("avgMs", yz4.o(s47.l(yt7.class, new qs7(3))));
    public static final zt1 e = new zt1("firstQuartileMs", yz4.o(s47.l(yt7.class, new qs7(4))));
    public static final zt1 f = new zt1("medianMs", yz4.o(s47.l(yt7.class, new qs7(5))));
    public static final zt1 g = new zt1("thirdQuartileMs", yz4.o(s47.l(yt7.class, new qs7(6))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        oz8 oz8Var = (oz8) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, oz8Var.a);
        m44Var.a(c, oz8Var.b);
        m44Var.a(d, oz8Var.c);
        m44Var.a(e, oz8Var.d);
        m44Var.a(f, oz8Var.e);
        m44Var.a(g, oz8Var.f);
    }
}
