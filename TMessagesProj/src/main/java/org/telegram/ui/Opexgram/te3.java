package org.telegram.ui.Opexgram;

public final class te3 {
    public final uk3 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public te3(uk3 uk3Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        wy8.g(!z4 || z2);
        wy8.g(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        wy8.g(z5);
        this.a = uk3Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final te3 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new te3(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final te3 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new te3(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || te3.class != obj.getClass()) {
            return false;
        }
        te3 te3Var = (te3) obj;
        return this.b == te3Var.b && this.d == te3Var.d && this.e == te3Var.e && this.f == te3Var.f && this.g == te3Var.g && this.h == te3Var.h && this.i == te3Var.i && this.a.equals(te3Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
