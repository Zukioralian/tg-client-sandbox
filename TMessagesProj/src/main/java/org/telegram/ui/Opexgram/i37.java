package org.telegram.ui.Opexgram;
import java.math.RoundingMode;

public final class i37 implements h37 {
    public final zs1 a;
    public final fm6 b;
    public final k37 c;
    public final t02 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public i37(zs1 zs1Var, fm6 fm6Var, k37 k37Var, String str, int i) {
        try {
        this.a = zs1Var;
        this.b = fm6Var;
        this.c = k37Var;
        int i2 = k37Var.a;
        int i3 = k37Var.b;
        int i4 = (k37Var.d * i2) / 8;
        int i5 = k37Var.c;
        if (i5 != i4) {
            throw wr4.a("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 << 3;
        int max = Math.max(i4, i6 / 10);
        this.e = max;
        s02 s02Var = new s02();
        s02Var.r = ev3.n("audio/wav");
        s02Var.s = ev3.n(str);
        s02Var.i = i7;
        s02Var.j = i7;
        s02Var.t = max;
        s02Var.M = i2;
        int i8 = k37Var.f;
        s02Var.N = i8 == 0 ? -1 : i8 << 2;
        s02Var.O = i3;
        s02Var.P = i;
        this.d = new t02(s02Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // h37
    public final void a(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // h37
    public final boolean b(ys1 ys1Var, long j) {
        try {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int sampleData = this.b.sampleData((j81) ys1Var, (int) Math.min(i2 - i, j2), true);
            if (sampleData == -1) {
                j2 = 0;
            } else {
                this.g += sampleData;
                j2 -= sampleData;
            }
        }
        k37 k37Var = this.c;
        int i3 = k37Var.c;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long j3 = this.f;
            long j4 = this.h;
            long j5 = k37Var.b;
            String str = et6.a;
            long b0 = j3 + et6.b0(j4, 1000000L, j5, RoundingMode.DOWN);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.sampleMetadata(b0, 1, i5, i6, null);
            this.h += i4;
            this.g = i6;
        }
        return j2 <= 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // h37
    public final void c(int i, long j) {
        m37 m37Var = new m37(this.c, 1, i, j);
        this.a.seekMap(m37Var);
        t02 t02Var = this.d;
        fm6 fm6Var = this.b;
        fm6Var.format(t02Var);
        fm6Var.durationUs(m37Var.e);
    }
}
