package org.telegram.ui.Opexgram;

public final class lf8 implements l44 {
    public static final lf8 a = new lf8();
    public static final zt1 b = new zt1("imageFormat", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("originalImageSize", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("compressedImageSize", yz4.o(s47.l(yt7.class, new qs7(3))));
    public static final zt1 e = new zt1("isOdmlImage", yz4.o(s47.l(yt7.class, new qs7(4))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        n09 n09Var = (n09) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, n09Var.a);
        m44Var.a(c, n09Var.b);
        m44Var.a(d, null);
        m44Var.a(e, null);
    }
}
