package org.telegram.ui.Opexgram;
import java.io.EOFException;

public final class xa6 implements fm6 {
    public final fm6 a;
    public final ua6 b;
    public wa6 g;
    public t02 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = et6.b;
    public final sr4 c = new sr4();

    public xa6(fm6 fm6Var, ua6 ua6Var) {
        this.a = fm6Var;
        this.b = ua6Var;
    }

    public final void a(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int max = Math.max(i3 << 1, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }

    @Override // fm6
    public final void durationUs(long j) {
    }

    @Override // fm6
    public final void format(t02 t02Var) {
        t02Var.t.getClass();
        String str = t02Var.t;
        wy8.g(ev3.h(str) == 3);
        boolean equals = t02Var.equals(this.h);
        ua6 ua6Var = this.b;
        if (!equals) {
            this.h = t02Var;
            this.g = ua6Var.supportsFormat(t02Var) ? ua6Var.e(t02Var) : null;
        }
        wa6 wa6Var = this.g;
        fm6 fm6Var = this.a;
        if (wa6Var == null) {
            fm6Var.format(t02Var);
            return;
        }
        s02 a = t02Var.a();
        a.s = ev3.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = ua6Var.g(t02Var);
        s47.q(a, fm6Var);
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) {
        try {
        if (this.g == null) {
            return this.a.sampleData(j81Var, i, z, i2);
        }
        a(i);
        int read = j81Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        if (this.g == null) {
            this.a.sampleMetadata(j, i, i2, i3, em6Var);
            return;
        }
        wy8.f("DRM on subtitles is not supported", em6Var == null);
        int start = this.e - i3 - i2;
        try {
            this.g.C(this.f, start, i2, va6.c, new ja((Object) this, j, i, (byte) 7));
        } catch (RuntimeException error) {
            if (!this.i) {
                throw error;
            }
            ak7.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", error);
        }
        this.d = start + i2;
        if (this.d == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // fm6
    public final /* synthetic */ void sampleData(sr4 sr4Var, int i) {
        rq5.g(this, sr4Var, i);
    }

    @Override // fm6
    public final /* synthetic */ int sampleData(j81 j81Var, int i, boolean z) {
        try {
        return rq5.f(this, j81Var, i, z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        if (this.g == null) {
            this.a.sampleData(sr4Var, i, i2);
            return;
        }
        a(i);
        sr4Var.k(this.e, i, this.f);
        this.e += i;
    }
}
