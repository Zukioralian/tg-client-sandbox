package org.telegram.ui.Opexgram;

public final class f58 implements l44 {
    public static final f58 a = new f58();
    public static final zt1 b = new zt1("errorCode", yz4.o(s47.l(yt7.class, new qs7(1))));
    public static final zt1 c = new zt1("isColdCall", yz4.o(s47.l(yt7.class, new qs7(2))));
    public static final zt1 d = new zt1("imageInfo", yz4.o(s47.l(yt7.class, new qs7(3))));
    public static final zt1 e = new zt1("detectorOptions", yz4.o(s47.l(yt7.class, new qs7(4))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        wy7 wy7Var = (wy7) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, wy7Var.a);
        m44Var.a(c, wy7Var.b);
        m44Var.a(d, null);
        m44Var.a(e, wy7Var.c);
    }
}
