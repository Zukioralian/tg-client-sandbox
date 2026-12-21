package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public abstract class dw8 {
    public static ef a(sr4 sr4Var) {
        int m = sr4Var.m();
        if (sr4Var.m() != 1684108385) {
            ak7.f("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = sr4Var.m();
        byte[] bArr = z30.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            yz4.t(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        sr4Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        sr4Var.k(0, i2, bArr2);
        return new ef(3, str, null, bArr2);
    }

    public static ie6 b(int i, sr4 sr4Var, String str) {
        int m = sr4Var.m();
        if (sr4Var.m() == 1684108385 && m >= 22) {
            sr4Var.O(10);
            int H = sr4Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = sr4Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new ie6(str, null, sj2.u(valueOf));
            }
        }
        ak7.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(cx3.a(i)));
        return null;
    }

    public static int c(sr4 sr4Var) {
        int m = sr4Var.m();
        if (sr4Var.m() == 1684108385) {
            sr4Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return sr4Var.A();
            }
            if (i == 2) {
                return sr4Var.H();
            }
            if (i == 3) {
                return sr4Var.D();
            }
            if (i == 4 && (sr4Var.j() & ConnectionsManager.RequestFlagNeedQuickAck) == 0) {
                return sr4Var.E();
            }
        }
        ak7.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static mi2 d(int i, String str, sr4 sr4Var, boolean z, boolean z2) {
        int c = c(sr4Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new ie6(str, null, sj2.u(Integer.toString(c))) : new hw0("und", str, Integer.toString(c));
        }
        ak7.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(cx3.a(i)));
        return null;
    }

    public static ie6 e(int i, sr4 sr4Var, String str) {
        int m = sr4Var.m();
        if (sr4Var.m() == 1684108385) {
            sr4Var.O(8);
            return new ie6(str, null, sj2.u(sr4Var.w(m - 16)));
        }
        ak7.f("MetadataUtil", "Failed to parse text attribute: ".concat(cx3.a(i)));
        return null;
    }

    public static void f(int i, tu3 tu3Var, s02 s02Var, tu3 tu3Var2, tu3... tu3VarArr) {
        if (tu3Var2 == null) {
            tu3Var2 = new tu3(new su3[0]);
        }
        if (tu3Var != null) {
            pj2 p = sj2.p();
            for (su3 su3Var : tu3Var.a) {
                if (g83.class.isAssignableFrom(su3Var.getClass())) {
                    p.c((su3) g83.class.cast(su3Var));
                }
            }
            qj2 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                g83 g83Var = (g83) listIterator.next();
                if (!g83Var.a.equals("com.android.capture.fps") || i == 2) {
                    tu3Var2 = tu3Var2.a(g83Var);
                }
            }
        }
        for (tu3 tu3Var3 : tu3VarArr) {
            tu3Var2 = tu3Var2.b(tu3Var3);
        }
        if (tu3Var2.a.length > 0) {
            s02Var.l = tu3Var2;
        }
    }
}
