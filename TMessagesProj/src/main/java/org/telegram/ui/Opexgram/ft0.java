package org.telegram.ui.Opexgram;
import java.math.RoundingMode;

public final class ft0 {
    public final os a;
    public final fm6 b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public ft0(int i, os osVar, fm6 fm6Var, boolean z) {
        int i2 = osVar.d;
        this.a = osVar;
        this.f = z;
        int a = osVar.a();
        boolean z2 = true;
        if (a != 1 && a != 2) {
            z2 = false;
        }
        wy8.g(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (a == 2 ? 1667497984 : 1651965952) | i3;
        long j = osVar.b * 1000000;
        long j2 = osVar.c;
        String str = et6.a;
        this.e = et6.b0(i2, j, j2, RoundingMode.DOWN);
        this.b = fm6Var;
        this.d = a == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[t90.AUDIO_CONTENT_BUFFER_SIZE];
        this.o = new int[t90.AUDIO_CONTENT_BUFFER_SIZE];
        this.g = i2;
    }

    public final nm5 a(int i) {
        return new nm5((this.e / this.g) * this.o[i], this.n[i]);
    }

    public final km5 b(long j) {
        if (this.l == 0) {
            nm5 nm5Var = new nm5(0L, this.m);
            return new km5(nm5Var, nm5Var);
        }
        int i = (int) (j / (this.e / this.g));
        int e = et6.e(this.o, i, true, true);
        if (this.o[e] == i) {
            nm5 a = a(e);
            return new km5(a, a);
        }
        nm5 a2 = a(e);
        int i2 = e + 1;
        return i2 < this.n.length ? new km5(a2, a(i2)) : new km5(a2, a2);
    }
}
