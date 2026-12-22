package org.telegram.ui.Opexgram;

public final class eq implements l44 {
    public static final eq a = new eq();
    public static final zt1 b = zt1.c("sdkVersion");
    public static final zt1 c = zt1.c("model");
    public static final zt1 d = zt1.c("hardware");
    public static final zt1 e = zt1.c("device");
    public static final zt1 f = zt1.c("product");
    public static final zt1 g = zt1.c("osBuild");
    public static final zt1 h = zt1.c("manufacturer");
    public static final zt1 i = zt1.c("fingerprint");
    public static final zt1 j = zt1.c("locale");
    public static final zt1 k = zt1.c("country");
    public static final zt1 l = zt1.c("mccMnc");
    public static final zt1 m = zt1.c("applicationBuild");

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        cd cdVar = (cd) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, ((br) cdVar).a);
        br brVar = (br) cdVar;
        m44Var.a(c, brVar.b);
        m44Var.a(d, brVar.c);
        m44Var.a(e, brVar.d);
        m44Var.a(f, brVar.e);
        m44Var.a(g, brVar.f);
        m44Var.a(h, brVar.g);
        m44Var.a(i, brVar.h);
        m44Var.a(j, brVar.i);
        m44Var.a(k, brVar.j);
        m44Var.a(l, brVar.k);
        m44Var.a(m, brVar.l);
    }
}
