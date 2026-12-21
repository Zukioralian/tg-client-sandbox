package org.telegram.ui.Opexgram;

public final class sl8 implements l44 {
    public static final sl8 a = new sl8();
    public static final zt1 b = new zt1("maxMs", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("minMs", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("avgMs", yz4.o(s47.k(ur7.class, new op7(3))));
    public static final zt1 e = new zt1("firstQuartileMs", yz4.o(s47.k(ur7.class, new op7(4))));
    public static final zt1 f = new zt1("medianMs", yz4.o(s47.k(ur7.class, new op7(5))));
    public static final zt1 g = new zt1("thirdQuartileMs", yz4.o(s47.k(ur7.class, new op7(6))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        yc9 yc9Var = (yc9) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, yc9Var.a);
        m44Var.a(c, yc9Var.b);
        m44Var.a(d, yc9Var.c);
        m44Var.a(e, yc9Var.d);
        m44Var.a(f, yc9Var.e);
        m44Var.a(g, yc9Var.f);
    }
}
