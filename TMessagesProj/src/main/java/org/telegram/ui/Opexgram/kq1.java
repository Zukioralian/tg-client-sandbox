package org.telegram.ui.Opexgram;

public final class kq1 implements ij5 {
    public final t02 a;
    public long[] c;
    public boolean d;
    public lq1 e;
    public boolean f;
    public int h;
    public final ni3 b = new ni3((byte) 29);
    public long l = -9223372036854775807L;

    public kq1(lq1 lq1Var, t02 t02Var, boolean z) {
        this.a = t02Var;
        this.e = lq1Var;
        this.c = lq1Var.b;
        c(lq1Var, z);
    }

    @Override // ij5
    public final int a() {
        return 0;
    }

    public final void c(lq1 lq1Var, boolean z) {
        int i = this.h;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.d = z;
        this.e = lq1Var;
        long[] jArr = lq1Var.b;
        this.c = jArr;
        long j3 = this.l;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.h = et6.b(jArr, j2, false);
            }
        } else {
            int b = et6.b(jArr, j3, true);
            this.h = b;
            if (this.d && b == this.c.length) {
                j = j3;
            }
            this.l = j;
        }
    }

    @Override // ij5
    public final boolean isReady() {
        return true;
    }

    @Override // ij5
    public final int m(long j) {
        int max = Math.max(this.h, et6.b(this.c, j, true));
        int i = max - this.h;
        this.h = max;
        return i;
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        int i2 = this.h;
        boolean z = i2 == this.c.length;
        if (z && !this.d) {
            la1Var.setFlags(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            v02Var.b = this.a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.h = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] o = this.b.o(this.e.a[i2]);
            la1Var.b(o.length);
            la1Var.c.put(o);
        }
        la1Var.e = this.c[i2];
        la1Var.setFlags(1);
        return -4;
    }

    @Override // ij5
    public final void b() {
    }
}
