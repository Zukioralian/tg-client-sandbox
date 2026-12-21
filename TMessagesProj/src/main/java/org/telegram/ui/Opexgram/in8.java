package org.telegram.ui.Opexgram;

public final class in8 implements l44 {
    public static final in8 a = new in8();
    public static final zt1 b = new zt1("imageFormat", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("originalImageSize", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("compressedImageSize", yz4.o(s47.k(ur7.class, new op7(3))));
    public static final zt1 e = new zt1("isOdmlImage", yz4.o(s47.k(ur7.class, new op7(4))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        ld9 ld9Var = (ld9) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, ld9Var.a);
        m44Var.a(c, ld9Var.b);
        m44Var.a(d, null);
        m44Var.a(e, null);
    }
}
