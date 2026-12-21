package org.telegram.ui.Opexgram;

public final class im8 implements l44 {
    public static final im8 a = new im8();
    public static final zt1 b = new zt1("inferenceCommonLogEvent", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("options", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("imageInfo", yz4.o(s47.l(yt7.class, new qs7(3))));
    public static final zt1 e = new zt1("labelCount", yz4.o(s47.l(yt7.class, new qs7(4))));
    public static final zt1 f = new zt1("highestConfidence", yz4.o(s47.l(yt7.class, new qs7(5))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        j69 j69Var = (j69) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, j69Var.a);
        m44Var.a(c, j69Var.b);
        m44Var.a(d, j69Var.c);
        m44Var.a(e, null);
        m44Var.a(f, null);
    }
}
