package org.telegram.ui.Opexgram;
import android.util.SparseArray;

public final class l50 implements zs1 {
    public static final zy4 p = new zy4();
    public final xs1 a;
    public final int b;
    public final t02 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public ni3 f;
    public long h;
    public lm5 l;
    public t02[] n;

    public l50(xs1 xs1Var, int i, t02 t02Var) {
        this.a = xs1Var;
        this.b = i;
        this.c = t02Var;
    }

    public final ct0 a() {
        lm5 lm5Var = this.l;
        if (lm5Var instanceof ct0) {
            return (ct0) lm5Var;
        }
        if (lm5Var instanceof d73) {
            return ((d73) lm5Var).a;
        }
        return null;
    }

    public final void b(ni3 ni3Var, long j, long j2) {
        this.f = ni3Var;
        this.h = j2;
        boolean z = this.e;
        xs1 xs1Var = this.a;
        if (!z) {
            xs1Var.init(this);
            if (j != -9223372036854775807L) {
                xs1Var.seek(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        xs1Var.seek(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i >= sparseArray.size()) {
                return;
            }
            j50 j50Var = (j50) sparseArray.valueAt(i);
            if (ni3Var == null) {
                j50Var.e = j50Var.c;
            } else {
                j50Var.f = j2;
                fm6 L = ni3Var.L(j50Var.a);
                j50Var.e = L;
                t02 t02Var = j50Var.d;
                if (t02Var != null) {
                    L.format(t02Var);
                }
            }
            i++;
        }
    }

    @Override // zs1
    public final void endTracks() {
        SparseArray sparseArray = this.d;
        t02[] t02VarArr = new t02[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            t02 t02Var = ((j50) sparseArray.valueAt(i)).d;
            t02Var.getClass();
            t02VarArr[i] = t02Var;
        }
        this.n = t02VarArr;
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
        this.l = lm5Var;
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        SparseArray sparseArray = this.d;
        j50 j50Var = (j50) sparseArray.get(i);
        if (j50Var == null) {
            wy8.p(this.n == null);
            j50Var = new j50(i, i2, i2 == this.b ? this.c : null);
            ni3 ni3Var = this.f;
            long j = this.h;
            if (ni3Var == null) {
                j50Var.e = j50Var.c;
            } else {
                j50Var.f = j;
                fm6 L = ni3Var.L(i2);
                j50Var.e = L;
                t02 t02Var = j50Var.d;
                if (t02Var != null) {
                    L.format(t02Var);
                }
            }
            sparseArray.put(i, j50Var);
        }
        return j50Var;
    }
}
