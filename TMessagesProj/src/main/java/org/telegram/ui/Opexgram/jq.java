package org.telegram.ui.Opexgram;

public final class jq implements l44 {
    public static final jq a = new jq();
    public static final zt1 b = zt1.c("networkType");
    public static final zt1 c = zt1.c("mobileSubtype");

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        uz3 uz3Var = (uz3) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, ((qr) uz3Var).a);
        m44Var.a(c, ((qr) uz3Var).b);
    }
}
