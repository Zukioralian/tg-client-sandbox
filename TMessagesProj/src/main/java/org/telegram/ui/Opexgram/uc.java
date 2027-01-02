package org.telegram.ui.Opexgram;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public final class uc implements xs1 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final wj1 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public zs1 l;
    public fm6 m;
    public fm6 n;
    public lm5 o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = et6.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public uc(int i) {
        this.b = i;
        wj1 wj1Var = new wj1();
        this.c = wj1Var;
        this.n = wj1Var;
    }

    public final int a(ys1 ys1Var) {
        try {
        boolean z;
        ys1Var.j();
        byte[] bArr = this.a;
        ys1Var.a(0, 1, bArr);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw wr4.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (!(z = this.d) ? !(i < 12 || i > 14) : !(i < 10 || i > 13))) {
            return z ? t[i] : s[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw wr4.a(sb.toString(), null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final boolean b(ys1 ys1Var) {
        try {
        ys1Var.j();
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ys1Var.a(0, bArr.length, bArr2);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ys1Var.k(bArr.length);
            return true;
        }
        ys1Var.j();
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ys1Var.a(0, bArr3.length, bArr4);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ys1Var.k(bArr3.length);
        return true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final List getSniffFailureDetails() {
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        this.l = zs1Var;
        fm6 track = zs1Var.track(0, 1);
        this.m = track;
        this.n = track;
        zs1Var.endTracks();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016e  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        ys1 ys1Var2;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        String str2;
        this.m.getClass();
        String str3 = et6.a;
        if (ys1Var.getPosition() == 0 && !b(ys1Var)) {
            throw wr4.a("Could not find AMR header.", null);
        }
        if (!this.r) {
            this.r = true;
            if (this.d) {
                i3 = t[8];
                str2 = "audio/amr-wb";
                i4 = 16000;
                str = "audio/amr-wb";
            } else {
                i3 = s[7];
                i4 = 8000;
                str = "audio/amr";
                str2 = "audio/3gpp";
            }
            fm6 fm6Var = this.m;
            s02 s02Var = new s02();
            s02Var.r = ev3.n(str);
            s02Var.s = ev3.n(str2);
            s02Var.t = i3;
            s02Var.M = 1;
            s02Var.O = i4;
            s47.q(s02Var, fm6Var);
        }
        if (this.g == 0) {
            try { if (false) OpexgramThrow.declare(EOFException.class);
                int a = a(ys1Var);
                this.f = a;
                this.g = a;
                int i5 = this.i;
                if (i5 == -1) {
                    this.h = ys1Var.getPosition();
                    a = this.f;
                    this.i = a;
                    i5 = a;
                }
                if (i5 == a) {
                    this.j++;
                }
                lm5 lm5Var = this.o;
                if (lm5Var instanceof lk2) {
                    lk2 lk2Var = (lk2) lm5Var;
                    long j = this.k + this.e + 20000;
                    long position = ys1Var.getPosition() + this.f;
                    i8 i8Var = lk2Var.b;
                    int i6 = i8Var.b;
                    if (i6 == 0 || j - i8Var.h(i6 - 1) >= 100000) {
                        lk2Var.i(j, position);
                    }
                    if (this.p && Math.abs(this.q - j) < 20000) {
                        this.p = false;
                        this.n = this.m;
                    }
                }
            } catch (EOFException unused) {
                ys1Var2 = ys1Var;
            }
        }
        ys1Var2 = ys1Var;
        int sampleData = this.n.sampleData((j81) ys1Var2, this.g, true);
        if (sampleData != -1) {
            int i7 = this.g - sampleData;
            this.g = i7;
            if (i7 <= 0) {
                this.n.sampleMetadata(this.k + this.e, 1, this.f, 0, null);
                this.e += 20000;
            }
            i = 0;
            long length = ys1Var2.getLength();
            if (this.o == null) {
                int i8 = this.b;
                if ((i8 & 4) != 0) {
                    this.o = new lk2(-9223372036854775807L, new long[]{this.h}, new long[]{0});
                } else if ((i8 & 1) == 0 || !((i2 = this.i) == -1 || i2 == this.f)) {
                    this.o = new ks(-9223372036854775807L);
                } else if (this.j >= 20 || i == -1) {
                    f01 f01Var = new f01(length, this.h, (int) (((i2 << 3) * 1000000) / 20000), i2, (i8 & 2) != 0, true);
                    this.o = f01Var;
                    this.m.durationUs(f01Var.f);
                }
                lm5 lm5Var2 = this.o;
                if (lm5Var2 != null) {
                    this.l.seekMap(lm5Var2);
                }
            }
            if (i == -1) {
                lm5 lm5Var3 = this.o;
                if (lm5Var3 instanceof lk2) {
                    long j2 = this.k + this.e;
                    ((lk2) lm5Var3).c = j2;
                    this.l.seekMap(lm5Var3);
                    this.m.durationUs(j2);
                }
            }
            return i;
        }
        i = -1;
        long length2 = ys1Var2.getLength();
        if (this.o == null) {
        }
        if (i == -1) {
        }
        return i;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        lm5 lm5Var = this.o;
        if (!(lm5Var instanceof lk2)) {
            if (j == 0 || !(lm5Var instanceof f01)) {
                this.k = 0L;
                return;
            } else {
                f01 r7 = (f01) lm5Var;
                this.k = ((Math.max(0L, j - r7.b) << 3) * 1000000) / r7.e;
                return;
            }
        }
        lk2 lk2Var = (lk2) lm5Var;
        i8 i8Var = lk2Var.b;
        long h = i8Var.b == 0 ? -9223372036854775807L : i8Var.h(et6.c(lk2Var.a, j));
        this.k = h;
        if (Math.abs(this.q - h) < 20000) {
            return;
        }
        this.p = true;
        this.n = this.c;
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        return b(ys1Var);
    }

    @Override // xs1
    public final void release() {
    }
}
