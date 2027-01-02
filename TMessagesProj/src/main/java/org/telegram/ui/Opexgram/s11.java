package org.telegram.ui.Opexgram;

public final class s11 extends zu {
    public volatile boolean E;
    public boolean F;
    public final int w;
    public final long x;
    public final l50 y;
    public long z;

    public s11(s81 s81Var, y81 y81Var, t02 t02Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, l50 l50Var) {
        super(s81Var, y81Var, t02Var, i, obj, j, j2, j3, j4, j5);
        this.w = i2;
        this.x = j6;
        this.y = l50Var;
    }

    @Override // j83
    public final long a() {
        return this.p + this.w;
    }

    @Override // j83
    public final boolean b() {
        return this.F;
    }

    @Override // qy2
    public final void j() {
        this.E = true;
    }

    @Override // qy2
    public final void load() {
        try {
        ni3 ni3Var = this.t;
        ni3Var.getClass();
        if (this.z == 0) {
            long j = this.x;
            for (gj5 gj5Var : (gj5[]) ni3Var.c) {
                if (gj5Var.I != j) {
                    gj5Var.I = j;
                    gj5Var.C = true;
                }
            }
            l50 l50Var = this.y;
            long j2 = this.r;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.x;
            long j4 = this.s;
            l50Var.b(ni3Var, j3, j4 != -9223372036854775807L ? j4 - this.x : -9223372036854775807L);
        }
        try {
            y81 b = this.b.b(this.z);
            y56 y56Var = this.n;
            bc1 bc1Var = new bc1(y56Var, b.e, y56Var.open(b));
            while (!this.E) {
                try {
                    int read = this.y.a.read(bc1Var, l50.p);
                    wy8.p(read != 1);
                    if (!(read == 0)) {
                        break;
                    }
                } finally {
                    this.z = bc1Var.d - this.b.e;
                }
            }
            t02 t02Var = this.d;
            String str = t02Var.s;
            int i = t02Var.V;
            int i2 = t02Var.W;
            if (ev3.k(str) && ((i > 1 || i2 > 1) && i != -1 && i2 != -1)) {
                fm6 L = ni3Var.L(4);
                int i3 = i * i2;
                long j5 = (this.l - this.h) / i3;
                for (int i4 = 1; i4 < i3; i4++) {
                    L.sampleData(new sr4(), 0);
                    L.sampleMetadata(i4 * j5, 0, 0, 0, null);
                }
            }
            q38.a(this.n);
            this.F = !this.E;
        } catch (Throwable th) {
            q38.a(this.n);
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
