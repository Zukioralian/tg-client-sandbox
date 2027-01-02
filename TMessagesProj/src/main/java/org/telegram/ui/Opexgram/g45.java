package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class g45 implements ij5 {
    public final int a;
    public final boolean b;
    public final /* synthetic */ i45 c;

    public g45(i45 i45Var, int i, boolean z) {
        this.c = i45Var;
        this.a = i;
        this.b = z;
    }

    @Override // ij5
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // ij5
    public final void b() {
        try {
        int i = this.a;
        i45 i45Var = this.c;
        i45Var.H[i].v();
        di diVar = i45Var.t;
        int m = i45Var.d.m(i45Var.R);
        IOException iOException = (IOException) diVar.d;
        if (iOException != null) {
            throw iOException;
        }
        py2 py2Var = (py2) diVar.c;
        if (py2Var != null) {
            if (m == Integer.MIN_VALUE) {
                m = py2Var.a;
            }
            IOException iOException2 = py2Var.e;
            if (iOException2 != null && py2Var.f > m) {
                throw iOException2;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ij5
    public final boolean isReady() {
        i45 i45Var = this.c;
        return !i45Var.D() && i45Var.H[this.a].t(i45Var.e0);
    }

    @Override // ij5
    public final int m(long j) {
        i45 i45Var = this.c;
        if (i45Var.D()) {
            return 0;
        }
        int i = this.a;
        i45Var.y(i);
        gj5 gj5Var = i45Var.H[i];
        int q = gj5Var.q(j, i45Var.e0);
        gj5Var.E(q);
        if (q == 0) {
            i45Var.z(i);
        }
        return q;
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        i45 i45Var = this.c;
        if (i45Var.D()) {
            return -3;
        }
        int i2 = this.a;
        i45Var.y(i2);
        int y = i45Var.H[i2].y(v02Var, la1Var, i, i45Var.e0);
        if (y == -3) {
            i45Var.z(i2);
        }
        return y;
    }
}
