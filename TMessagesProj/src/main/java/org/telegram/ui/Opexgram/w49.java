package org.telegram.ui.Opexgram;

public final class w49 implements l44 {
    public static final w49 a = new w49();
    public static final zt1 b = new zt1("errorCode", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("durationMs", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("subjectSegmenterOptions", yz4.o(s47.k(ur7.class, new op7(3))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        il9 il9Var = (il9) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, il9Var.a);
        m44Var.a(c, il9Var.b);
        m44Var.a(d, il9Var.c);
    }
}
