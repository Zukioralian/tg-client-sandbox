package org.telegram.ui.Opexgram;

public abstract class uv8 {
    public static vx4 a(vx4 vx4Var, vx4 vx4Var2) {
        if (vx4Var != null) {
            ny1 ny1Var = vx4Var.a;
            if (vx4Var2 != null) {
                ux4 ux4Var = new ux4();
                for (int i = 0; i < ny1Var.a.size(); i++) {
                    if (vx4Var2.a(ny1Var.a(i))) {
                        ux4Var.a.b(ny1Var.a(i));
                    }
                }
                return ux4Var.b();
            }
        }
        return vx4.b;
    }

    public static void b(zx4 zx4Var, sh3 sh3Var) {
        int i = sh3Var.b;
        long j = sh3Var.c;
        sj2 sj2Var = sh3Var.a;
        if (i == -1) {
            if (zx4Var.f0(20)) {
                zx4Var.F0(sj2Var);
                return;
            } else {
                if (sj2Var.isEmpty()) {
                    return;
                }
                zx4Var.v0((zd3) sj2Var.get(0));
                return;
            }
        }
        if (zx4Var.f0(20)) {
            zx4Var.J(j, sh3Var.b, sj2Var);
        } else {
            if (sj2Var.isEmpty()) {
                return;
            }
            zx4Var.j((zd3) sj2Var.get(0), j);
        }
    }
}
