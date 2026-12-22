package org.telegram.ui.Opexgram;

public abstract class gq1 implements Runnable, Comparable, ek1 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public gq1(long j) {
        this.a = j;
    }

    public final sf6 b() {
        Object obj = this._heap;
        if (obj instanceof sf6) {
            return (sf6) obj;
        }
        return null;
    }

    public final int c(long j, hq1 hq1Var, iq1 iq1Var) {
        synchronized (this) {
            if (this._heap == lj7.a) {
                return 2;
            }
            synchronized (hq1Var) {
                gq1[] gq1VarArr = hq1Var.a;
                gq1 gq1Var = gq1VarArr != null ? gq1VarArr[0] : null;
                int i = iq1.p;
                if (ak.a.getIntVolatile(iq1Var, iq1.l) != 0) {
                    return 1;
                }
                if (gq1Var == null) {
                    hq1Var.c = j;
                } else {
                    long j2 = gq1Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = hq1Var.c;
                    if (j - j3 > 0) {
                        hq1Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                hq1Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((gq1) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(hq1 hq1Var) {
        if (this._heap != lj7.a) {
            this._heap = hq1Var;
        } else {
            bq2.j("Failed requirement.");
        }
    }

    @Override // ek1
    public final void dispose() {
        synchronized (this) {
            Object obj = this._heap;
            j01 j01Var = lj7.a;
            if (obj == j01Var) {
                return;
            }
            hq1 hq1Var = obj instanceof hq1 ? (hq1) obj : null;
            if (hq1Var != null) {
                hq1Var.c(this);
            }
            this._heap = j01Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
