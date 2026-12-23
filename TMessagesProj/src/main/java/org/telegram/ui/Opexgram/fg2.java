package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Iterator;

public final class fg2 implements ij5 {
    public final int a;
    public final jg2 b;
    public int c = -1;

    public fg2(jg2 jg2Var, int i) {
        this.b = jg2Var;
        this.a = i;
    }

    @Override // ij5
    public final int a() {
        return 0;
    }

    @Override // ij5
    public final void b() throws java.io.IOException {
        int i = this.c;
        jg2 jg2Var = this.b;
        if (i == -2) {
            jg2Var.b();
            throw new iv0(x93.j("Unable to bind a sample queue to TrackGroup with MIME type ", jg2Var.U.a(this.a).d[0].t, "."));
        }
        if (i == -1) {
            jg2Var.D();
        } else if (i != -3) {
            jg2Var.D();
            jg2Var.H[i].v();
        }
    }

    public final void c() {
        wy8.g(this.c == -1);
        jg2 jg2Var = this.b;
        jg2Var.b();
        jg2Var.W.getClass();
        int[] iArr = jg2Var.W;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (jg2Var.V.contains(jg2Var.U.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = jg2Var.Z;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean d() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // ij5
    public final boolean isReady() {
        if (this.c == -3) {
            return true;
        }
        if (!d()) {
            return false;
        }
        int i = this.c;
        jg2 jg2Var = this.b;
        return !jg2Var.B() && jg2Var.H[i].t(jg2Var.f0);
    }

    @Override // ij5
    public final int m(long j) {
        Object next;
        Object obj;
        if (!d()) {
            return 0;
        }
        int i = this.c;
        jg2 jg2Var = this.b;
        if (jg2Var.B()) {
            return 0;
        }
        ig2 ig2Var = jg2Var.H[i];
        int q = ig2Var.q(j, jg2Var.f0);
        ArrayList arrayList = jg2Var.v;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = w80.i(1, arrayList);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        if2 if2Var = (if2) obj;
        if (if2Var != null && !if2Var.f()) {
            q = Math.min(q, if2Var.e(i) - ig2Var.o());
        }
        ig2Var.E(q);
        return q;
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        t02 t02Var;
        if (this.c == -3) {
            la1Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            jg2 jg2Var = this.b;
            ArrayList arrayList = jg2Var.v;
            if (!jg2Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((if2) arrayList.get(i4)).r;
                        int length = jg2Var.H.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (jg2Var.Z[i6] && jg2Var.H[i6].x() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    et6.Y(0, i4, arrayList);
                    if2 if2Var = (if2) arrayList.get(0);
                    t02 t02Var2 = if2Var.d;
                    if (!t02Var2.equals(jg2Var.S)) {
                        jg2Var.r.g(jg2Var.b, t02Var2, if2Var.e, if2Var.f, if2Var.h);
                    }
                    jg2Var.S = t02Var2;
                }
                if (arrayList.isEmpty() || ((if2) arrayList.get(0)).f()) {
                    int y = jg2Var.H[i2].y(v02Var, la1Var, i, jg2Var.f0);
                    if (y == -5) {
                        t02 t02Var3 = v02Var.b;
                        t02Var3.getClass();
                        if (i2 == jg2Var.N) {
                            int b = wr8.b(jg2Var.H[i2].x());
                            while (i3 < arrayList.size() && ((if2) arrayList.get(i3)).r != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                t02Var = ((if2) arrayList.get(i3)).d;
                            } else {
                                t02Var = jg2Var.R;
                                t02Var.getClass();
                            }
                            t02Var3 = t02Var3.d(t02Var);
                        }
                        v02Var.b = t02Var3;
                    }
                    return y;
                }
            }
        }
        return -3;
    }
}
