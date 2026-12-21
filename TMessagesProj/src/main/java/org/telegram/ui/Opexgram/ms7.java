package org.telegram.ui.Opexgram;

public abstract /* synthetic */ class ms7 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = rs7.D;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = kq7.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static ar8 b(int i, int i2, kw kwVar, String str, xt8 xt8Var) {
        try {
            gs8 s = zs8.s();
            int i3 = kwVar.a;
            s.b();
            zs8.r((zs8) s.b, i3);
            String str2 = kwVar.c;
            s.b();
            zs8.o((zs8) s.b, str2);
            int i4 = kwVar.b;
            if (i4 != 0) {
                s.b();
                zs8.p((zs8) s.b, i4);
            }
            if (i != 0) {
                s.b();
                zs8.q((zs8) s.b, i);
            }
            if (str != null) {
                s.b();
                zs8.n((zs8) s.b, str);
            }
            oq8 u = ar8.u();
            u.c(s);
            u.b();
            ar8.t((ar8) u.b, i2);
            if (!xt8Var.equals(xt8.BROADCAST_ACTION_UNSPECIFIED)) {
                u.b();
                ar8.p((ar8) u.b, xt8Var);
            }
            return (ar8) u.a();
        } catch (Throwable th) {
            kq7.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static zr8 c(int i, xt8 xt8Var) {
        try {
            ir8 s = zr8.s();
            s.b();
            zr8.r((zr8) s.b, i);
            if (!xt8Var.equals(xt8.BROADCAST_ACTION_UNSPECIFIED)) {
                s.b();
                zr8.o((zr8) s.b, xt8Var);
            }
            return (zr8) s.a();
        } catch (Exception e) {
            kq7.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
