package org.telegram.ui.Opexgram;

public final class iq implements l44 {
    public static final iq a = new iq();
    public static final zt1 b = zt1.c("requestTimeMs");
    public static final zt1 c = zt1.c("requestUptimeMs");
    public static final zt1 d = zt1.c("clientInfo");
    public static final zt1 e = zt1.c("logSource");
    public static final zt1 f = zt1.c("logSourceName");
    public static final zt1 g = zt1.c("logEvent");
    public static final zt1 h = zt1.c("qosTier");

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        t03 t03Var = (t03) obj;
        m44 m44Var = (m44) obj2;
        m44Var.d(b, ((or) t03Var).a);
        or orVar = (or) t03Var;
        m44Var.d(c, orVar.b);
        m44Var.a(d, orVar.c);
        m44Var.a(e, orVar.d);
        m44Var.a(f, orVar.e);
        m44Var.a(g, orVar.f);
        m44Var.a(h, d65.a);
    }
}
