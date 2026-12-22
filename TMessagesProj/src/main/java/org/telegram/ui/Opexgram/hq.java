package org.telegram.ui.Opexgram;

public final class hq implements l44 {
    public static final hq a = new hq();
    public static final zt1 b = zt1.c("eventTimeMs");
    public static final zt1 c = zt1.c("eventCode");
    public static final zt1 d = zt1.c("eventUptimeMs");
    public static final zt1 e = zt1.c("sourceExtension");
    public static final zt1 f = zt1.c("sourceExtensionJsonProto3");
    public static final zt1 g = zt1.c("timezoneOffsetSeconds");
    public static final zt1 h = zt1.c("networkConnectionInfo");

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        q03 q03Var = (q03) obj;
        m44 m44Var = (m44) obj2;
        m44Var.d(b, ((nr) q03Var).a);
        nr nrVar = (nr) q03Var;
        m44Var.a(c, nrVar.b);
        m44Var.d(d, nrVar.c);
        m44Var.a(e, nrVar.d);
        m44Var.a(f, nrVar.e);
        m44Var.d(g, nrVar.f);
        m44Var.a(h, nrVar.g);
    }
}
