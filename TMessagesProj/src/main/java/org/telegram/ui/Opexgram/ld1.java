package org.telegram.ui.Opexgram;

public final class ld1 {
    public final String a;
    public int b;
    public long c;
    public final uk3 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ md1 g;

    public ld1(md1 md1Var, String str, int i, uk3 uk3Var) {
        this.g = md1Var;
        this.a = str;
        this.b = i;
        this.c = uk3Var == null ? -1L : uk3Var.d;
        if (uk3Var == null || !uk3Var.c()) {
            return;
        }
        this.d = uk3Var;
    }

    public final boolean a(wc wcVar) {
        uk3 uk3Var = wcVar.d;
        kg6 kg6Var = wcVar.b;
        if (uk3Var == null) {
            return this.b != wcVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (uk3Var.d > j) {
            return true;
        }
        uk3 uk3Var2 = this.d;
        if (uk3Var2 == null) {
            return false;
        }
        int i = uk3Var2.b;
        int b = kg6Var.b(uk3Var.a);
        int b2 = kg6Var.b(uk3Var2.a);
        if (uk3Var.d < uk3Var2.d || b < b2) {
            return false;
        }
        if (b > b2) {
            return true;
        }
        if (!uk3Var.c()) {
            int i2 = uk3Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = uk3Var.b;
        int i4 = uk3Var.c;
        if (i3 <= i) {
            return i3 == i && i4 > uk3Var2.c;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.o()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(kg6 kg6Var, kg6 kg6Var2) {
        uk3 uk3Var;
        int i = this.b;
        if (i < kg6Var.o()) {
            md1 md1Var = this.g;
            jg6 jg6Var = md1Var.a;
            kg6Var.n(i, jg6Var);
            for (int i2 = jg6Var.m; i2 <= jg6Var.n; i2++) {
                int b = kg6Var2.b(kg6Var.l(i2));
                if (b != -1) {
                    i = kg6Var2.f(b, md1Var.b, false).c;
                    break;
                }
            }
            i = -1;
        }
        this.b = i;
        return i != -1 && ((uk3Var = this.d) == null || kg6Var2.b(uk3Var.a) != -1);
    }
}
