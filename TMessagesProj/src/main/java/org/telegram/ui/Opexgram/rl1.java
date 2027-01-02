package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

public final class rl1 implements in1 {
    public final sr4 a;
    public final String c;
    public final int d;
    public String e;
    public fm6 f;
    public int h;
    public int i;
    public int j;
    public long k;
    public t02 l;
    public int m;
    public int n;
    public int o;
    public boolean r;
    public boolean u;
    public boolean v;
    public byte g = 0;
    public long s = -9223372036854775807L;
    public long t = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int p = -1;
    public int q = -1;

    public rl1(String str, int i, int i2) {
        this.a = new sr4(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    @Override // in1
    public final void a(sr4 sr4Var) {
        try {
        char c;
        char c2;
        int i;
        byte b;
        int i2;
        byte b2 = (byte) 0;
        long j;
        int i3;
        int i4;
        int i5;
        this.f.getClass();
        while (sr4Var.a() > 0) {
            byte b3 = this.g;
            long j2 = -9223372036854775807L;
            sr4 sr4Var2 = this.a;
            switch (b3) {
                case 0:
                    while (true) {
                        if (sr4Var.a() > 0) {
                            int i6 = this.j << 8;
                            this.j = i6;
                            int A = i6 | sr4Var.A();
                            this.j = A;
                            int b4 = fj7.b(A);
                            this.o = b4;
                            if (b4 != 0) {
                                h(this.j);
                                this.j = 0;
                                if (!this.v || this.o != 2) {
                                    int i7 = this.o;
                                    if (i7 == 1) {
                                        this.v = false;
                                    }
                                    if (i7 != 3 && i7 != 4) {
                                        if (i7 == 1) {
                                            this.g = (byte) 1;
                                            break;
                                        } else {
                                            this.g = (byte) 2;
                                            break;
                                        }
                                    } else {
                                        this.g = (byte) 4;
                                        break;
                                    }
                                } else {
                                    this.h = 0;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!b(sr4Var, sr4Var2.a, 18)) {
                        break;
                    } else {
                        this.u = true;
                        byte[] bArr = sr4Var2.a;
                        if (this.l == null) {
                            String str = this.e;
                            cb0 c3 = fj7.c(bArr);
                            c3.n(60);
                            int i8 = fj7.a[c3.f(6)];
                            int i9 = fj7.b[c3.f(4)];
                            c2 = 7;
                            int f = c3.f(5);
                            c = 5;
                            int i10 = f >= 29 ? -1 : (fj7.c[f] * 1000) / 2;
                            c3.n(10);
                            int i11 = i8 + (c3.f(2) > 0 ? 1 : 0);
                            s02 s02Var = new s02();
                            s02Var.a = str;
                            s02Var.r = ev3.n("video/mp2t");
                            s02Var.s = ev3.n("audio/vnd.dts");
                            s02Var.i = i10;
                            s02Var.M = i11;
                            s02Var.O = i9;
                            s02Var.w = null;
                            s02Var.d = this.c;
                            s02Var.f = this.d;
                            this.l = new t02(s02Var);
                            this.r = true;
                        } else {
                            c = 5;
                            c2 = 7;
                        }
                        this.m = fj7.a(bArr);
                        byte b5 = bArr[0];
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i = (bArr[4] & 7) << 4;
                                b2 = bArr[c2];
                            } else if (b5 != 31) {
                                i = (bArr[4] & 1) << 6;
                                b = bArr[c];
                            } else {
                                i = (bArr[c] & 7) << 4;
                                b2 = bArr[6];
                            }
                            i2 = b2 & 60;
                            this.k = wr8.b(et6.Z(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                            sr4Var2.N(0);
                            this.f.sampleData(sr4Var2, 18);
                            this.g = (byte) 6;
                            break;
                        } else {
                            i = (bArr[c] & 1) << 6;
                            b = bArr[4];
                        }
                        i2 = b & 252;
                        this.k = wr8.b(et6.Z(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                        sr4Var2.N(0);
                        this.f.sampleData(sr4Var2, 18);
                        this.g = (byte) 6;
                    }
                case 2:
                    if (b(sr4Var, sr4Var2.a, 7)) {
                        cb0 c4 = fj7.c(sr4Var2.a);
                        c4.n(42);
                        this.p = c4.f(c4.e() ? 12 : 8) + 1;
                        this.g = (byte) 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (b(sr4Var, sr4Var2.a, this.p)) {
                        sl1 f2 = fj7.f(sr4Var2.a);
                        i(f2);
                        this.m = f2.d;
                        long j3 = f2.e;
                        if (j3 != -9223372036854775807L) {
                            this.k = j3;
                        }
                        sr4Var2.N(0);
                        this.f.sampleData(sr4Var2, this.p);
                        this.g = (byte) 6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (b(sr4Var, sr4Var2.a, 6)) {
                        cb0 c5 = fj7.c(sr4Var2.a);
                        c5.n(32);
                        int g = fj7.g(c5, fj7.i) + 1;
                        this.q = g;
                        int i12 = this.h;
                        if (i12 > g) {
                            int i13 = i12 - g;
                            this.h = i12 - i13;
                            sr4Var.N(sr4Var.b - i13);
                        }
                        this.g = (byte) 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (b(sr4Var, sr4Var2.a, this.q)) {
                        byte[] bArr2 = sr4Var2.a;
                        cb0 c6 = fj7.c(bArr2);
                        int i14 = c6.f(32) == 1078008818 ? 1 : 0;
                        int g2 = fj7.g(c6, fj7.e);
                        int i15 = g2 + 1;
                        if (i14 == 0) {
                            j = -9223372036854775807L;
                            i3 = -2147483647;
                        } else {
                            if (!c6.e()) {
                                throw wr4.d("Only supports full channel mask-based audio presentation");
                            }
                            j = -9223372036854775807L;
                            int i16 = g2 - 1;
                            int i17 = ((bArr2[i16] << 8) & 65535) | (bArr2[g2] & 255);
                            String str2 = et6.a;
                            int i18 = 65535;
                            for (int i19 = 0; i19 < i16; i19++) {
                                byte b6 = bArr2[i19];
                                int[] iArr = et6.k;
                                int i20 = (((i18 << 4) & 65535) ^ iArr[(((i18 >> 12) & 255) ^ ((b6 & 255) >> 4)) & 255]) & 65535;
                                i18 = (((i20 << 4) & 65535) ^ iArr[(((i20 >> 12) & 255) ^ (b6 & 15)) & 255]) & 65535;
                            }
                            if (i17 != i18) {
                                throw wr4.a("CRC check failed", null);
                            }
                            int f3 = c6.f(2);
                            if (f3 == 0) {
                                i4 = t90.AUDIO_CONTENT_BUFFER_SIZE;
                            } else if (f3 == 1) {
                                i4 = 480;
                            } else {
                                if (f3 != 2) {
                                    throw wr4.a("Unsupported base duration index in DTS UHD header: " + f3, null);
                                }
                                i4 = 384;
                            }
                            int f4 = (c6.f(3) + 1) * i4;
                            int f5 = c6.f(2);
                            if (f5 == 0) {
                                i5 = 32000;
                            } else if (f5 == 1) {
                                i5 = 44100;
                            } else {
                                if (f5 != 2) {
                                    throw wr4.a("Unsupported clock rate index in DTS UHD header: " + f5, null);
                                }
                                i5 = 48000;
                            }
                            if (c6.e()) {
                                c6.n(36);
                            }
                            i3 = (1 << c6.f(2)) * i5;
                            j2 = et6.b0(f4, 1000000L, i5, RoundingMode.DOWN);
                        }
                        int i21 = i3;
                        int i22 = 0;
                        for (int i23 = 0; i23 < i14; i23++) {
                            i22 += fj7.g(c6, fj7.f);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i14 != 0) {
                            atomicInteger.set(fj7.g(c6, fj7.g));
                        }
                        int g3 = i22 + (atomicInteger.get() != 0 ? fj7.g(c6, fj7.h) : 0) + i15;
                        sl1 sl1Var = new sl1("audio/vnd.dts.uhd;profile=p2", 2, i21, g3, j2);
                        if (this.o == 3) {
                            i(sl1Var);
                        }
                        this.m = g3;
                        if (j2 == j) {
                            j2 = 0;
                        }
                        this.k = j2;
                        sr4Var2.N(0);
                        this.f.sampleData(sr4Var2, this.q);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(sr4Var.a(), this.m - this.h);
                    this.f.sampleData(sr4Var, min);
                    int i24 = this.h + min;
                    this.h = i24;
                    int i25 = this.m;
                    if (i24 != i25) {
                        break;
                    } else if (this.o == 1) {
                        this.n = i25;
                        this.h = 0;
                        this.i = 0;
                        this.g = (byte) 7;
                        break;
                    } else {
                        wy8.p(this.s != -9223372036854775807L);
                        int i26 = this.m;
                        int i27 = this.o;
                        int i28 = i26 + (i27 == 2 ? this.n : 0);
                        long j4 = this.s;
                        this.f.sampleMetadata(j4, i27 == 4 ? 0 : 1, i28, 0, null);
                        this.s += this.k;
                        long j5 = this.t;
                        if (j5 != -9223372036854775807L) {
                            if (j5 != j4) {
                                this.s = j5;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        this.g = (byte) 0;
                        break;
                    }
                case 7:
                    while (sr4Var.a() > 0 && this.h < 4) {
                        int i29 = this.i << 8;
                        this.i = i29;
                        this.i = i29 | sr4Var.A();
                        this.h++;
                    }
                    if (this.h != 4) {
                        break;
                    } else if (fj7.b(this.i) == 2) {
                        h(this.i);
                        this.o = 2;
                        this.i = 0;
                        this.g = (byte) 2;
                        break;
                    } else {
                        if (this.r) {
                            fm6 fm6Var = this.f;
                            t02 t02Var = this.l;
                            t02Var.getClass();
                            fm6Var.format(t02Var);
                            this.r = false;
                        }
                        wy8.p(this.s != -9223372036854775807L);
                        long j6 = this.s;
                        this.f.sampleMetadata(j6, 1, this.n, 0, null);
                        this.s += this.k;
                        long j7 = this.t;
                        if (j7 != -9223372036854775807L) {
                            if (j7 != j6) {
                                this.s = j7;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        int i30 = this.i;
                        this.j = i30;
                        this.i = 0;
                        int b7 = fj7.b(i30);
                        this.o = b7;
                        if (b7 != 3 && b7 != 4) {
                            if (b7 == 1) {
                                h(this.j);
                                this.j = 0;
                                this.g = (byte) 1;
                                break;
                            } else {
                                this.h = 0;
                                this.g = (byte) 0;
                                break;
                            }
                        } else {
                            h(this.j);
                            this.j = 0;
                            this.g = (byte) 4;
                            break;
                        }
                    }
                default:
                    le6.d();
                    return;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final boolean b(sr4 sr4Var, byte[] bArr, int i) {
        int min = Math.min(sr4Var.a(), i - this.h);
        sr4Var.k(this.h, min, bArr);
        int i2 = this.h + min;
        this.h = i2;
        return i2 == i;
    }

    @Override // in1
    public final void c() {
        this.g = (byte) 0;
        this.h = 0;
        this.j = 0;
        this.i = 0;
        this.n = 0;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.b.set(0);
        this.r = false;
        this.v = this.u;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
        if (this.g == 7) {
            this.f.getClass();
            if (this.r) {
                fm6 fm6Var = this.f;
                t02 t02Var = this.l;
                t02Var.getClass();
                fm6Var.format(t02Var);
                this.r = false;
            }
            long j = this.s;
            if (j != -9223372036854775807L) {
                this.f.sampleMetadata(j, 1, this.n, 0, null);
                this.s += this.k;
            }
            this.n = 0;
            this.h = 0;
            this.j = 0;
            this.i = 0;
            this.g = (byte) 0;
        }
    }

    @Override // in1
    public final void f(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.g != 0) {
                this.t = j;
            } else {
                this.s = j;
                this.t = -9223372036854775807L;
            }
        }
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.e = bo6Var.e;
        bo6Var.b();
        this.f = zs1Var.track(bo6Var.d, 1);
    }

    public final void h(int i) {
        byte[] bArr = this.a.a;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.h = 4;
    }

    public final void i(sl1 sl1Var) {
        int i = sl1Var.b;
        int i2 = sl1Var.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        String str = sl1Var.a;
        if (str == null) {
            t02 t02Var = this.l;
            str = t02Var != null ? t02Var.t : null;
        }
        t02 t02Var2 = this.l;
        if (t02Var2 != null && !this.r && i2 == t02Var2.N && i == t02Var2.P && Objects.equals(str, t02Var2.t)) {
            return;
        }
        t02 t02Var3 = this.l;
        s02 s02Var = t02Var3 == null ? new s02() : t02Var3.a();
        s02Var.a = this.e;
        s02Var.r = ev3.n("video/mp2t");
        s02Var.s = ev3.n(str);
        s02Var.M = i2;
        s02Var.O = i;
        s02Var.d = this.c;
        s02Var.f = this.d;
        t02 t02Var4 = new t02(s02Var);
        this.l = t02Var4;
        this.f.format(t02Var4);
        this.r = false;
    }
}
