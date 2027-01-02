package org.telegram.ui.Opexgram;

public final class e58 implements l44 {
    public static final e58 a = new e58();
    public static final zt1 b = new zt1("durationMs", yz4.o(s47.i(vg7.class, new tf7(1))));
    public static final zt1 c = new zt1("imageSource", yz4.o(s47.i(vg7.class, new tf7(2))));
    public static final zt1 d = new zt1("imageFormat", yz4.o(s47.i(vg7.class, new tf7(3))));
    public static final zt1 e = new zt1("imageByteSize", yz4.o(s47.i(vg7.class, new tf7(4))));
    public static final zt1 f = new zt1("imageWidth", yz4.o(s47.i(vg7.class, new tf7(5))));
    public static final zt1 g = new zt1("imageHeight", yz4.o(s47.i(vg7.class, new tf7(6))));
    public static final zt1 h = new zt1("rotationDegrees", yz4.o(s47.i(vg7.class, new tf7(7))));

    @Override // org.telegram.ui.Opexgram.jp1
    public final void a(Object obj, Object obj2) {
        ru8 ru8Var = (ru8) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, ru8Var.a);
        m44Var.a(c, ru8Var.b);
        m44Var.a(d, ru8Var.c);
        m44Var.a(e, ru8Var.d);
        m44Var.a(f, ru8Var.e);
        m44Var.a(g, ru8Var.f);
        m44Var.a(h, ru8Var.g);
    }
}
