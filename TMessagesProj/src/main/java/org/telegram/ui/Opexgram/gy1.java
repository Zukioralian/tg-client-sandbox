package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;

public final class gy1 implements xs1 {
    public zs1 f;
    public fm6 g;
    public tu3 i;
    public jy1 j;
    public int k;
    public int l;
    public fy1 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final sr4 b = new sr4(new byte[32768], 0);
    public final boolean c = false;
    public final boolean d = false;
    public final hy1 e = new hy1();
    public byte h = 0;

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
        this.f = zs1Var;
        this.g = zs1Var.track(0, 1);
        zs1Var.endTracks();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        jy1 jy1Var;
        int i;
        lm5 ksVar;
        long j;
        long j2;
        boolean z;
        long I;
        long j3;
        byte b = this.h;
        boolean z2 = this.d;
        if (b == 0) {
            boolean z3 = !this.c;
            ys1Var.j();
            long g = ys1Var.g();
            tu3 a = rn8.a(ys1Var, z3, z2);
            ys1Var.k((int) (ys1Var.g() - g));
            this.i = a;
            this.h = (byte) 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (b == 1) {
            ys1Var.a(0, bArr.length, bArr);
            ys1Var.j();
            this.h = (byte) 2;
            return 0;
        }
        int i2 = 4;
        int i3 = 3;
        if (b == 2) {
            sr4 sr4Var = new sr4(4);
            ys1Var.readFully(sr4Var.a, 0, 4);
            if (sr4Var.C() != 1716281667) {
                throw wr4.a("Failed to read FLAC stream marker.", null);
            }
            this.h = (byte) 3;
            return 0;
        }
        int i4 = 6;
        if (b == 3) {
            int i5 = 0;
            jy1 jy1Var2 = this.j;
            boolean z4 = false;
            while (!z4) {
                ys1Var.j();
                byte[] bArr2 = new byte[i2];
                cb0 cb0Var = new cb0(bArr2, i2);
                ys1Var.a(i5, i2, bArr2);
                boolean e = cb0Var.e();
                int f = cb0Var.f(r11);
                int f2 = cb0Var.f(24) + i2;
                if (f == 0) {
                    byte[] bArr3 = new byte[38];
                    ys1Var.readFully(bArr3, i5, 38);
                    jy1Var2 = new jy1(bArr3, i2);
                } else {
                    if (jy1Var2 == null) {
                        eu4.f();
                        return 0;
                    }
                    tu3 tu3Var = jy1Var2.l;
                    if (f == i3) {
                        sr4 sr4Var2 = new sr4(f2);
                        ys1Var.readFully(sr4Var2.a, i5, f2);
                        jy1Var = new jy1(jy1Var2.a, jy1Var2.b, jy1Var2.c, jy1Var2.d, jy1Var2.e, jy1Var2.g, jy1Var2.h, jy1Var2.j, rn8.b(sr4Var2), jy1Var2.l);
                    } else if (f == i2) {
                        sr4 sr4Var3 = new sr4(f2);
                        ys1Var.readFully(sr4Var3.a, 0, f2);
                        sr4Var3.O(i2);
                        tu3 a2 = d07.a(Arrays.asList(r39.b(sr4Var3, false, false).a));
                        if (tu3Var != null) {
                            a2 = tu3Var.b(a2);
                        }
                        jy1Var = new jy1(jy1Var2.a, jy1Var2.b, jy1Var2.c, jy1Var2.d, jy1Var2.e, jy1Var2.g, jy1Var2.h, jy1Var2.j, jy1Var2.k, a2);
                    } else if (f != i4) {
                        ys1Var.k(f2);
                    } else if (z2) {
                        ys1Var.k(f2);
                    } else {
                        sr4 sr4Var4 = new sr4(f2);
                        ys1Var.readFully(sr4Var4.a, 0, f2);
                        sr4Var4.O(4);
                        tu3 tu3Var2 = new tu3(sj2.u(kw4.d(sr4Var4)));
                        if (tu3Var != null) {
                            tu3Var2 = tu3Var.b(tu3Var2);
                        }
                        jy1Var = new jy1(jy1Var2.a, jy1Var2.b, jy1Var2.c, jy1Var2.d, jy1Var2.e, jy1Var2.g, jy1Var2.h, jy1Var2.j, jy1Var2.k, tu3Var2);
                    }
                    jy1Var2 = jy1Var;
                }
                String str = et6.a;
                this.j = jy1Var2;
                z4 = e;
                i2 = 4;
                i3 = 3;
                r11 = 7;
                i4 = 6;
                i5 = 0;
            }
            this.j.getClass();
            this.k = Math.max(this.j.c, 6);
            t02 c = this.j.c(bArr, this.i);
            fm6 fm6Var = this.g;
            String str2 = et6.a;
            s02 a3 = c.a();
            a3.r = ev3.n("audio/flac");
            s47.q(a3, fm6Var);
            this.g.durationUs(this.j.b());
            this.h = (byte) 4;
            return 0;
        }
        long j4 = 0;
        if (b == 4) {
            ys1Var.j();
            sr4 sr4Var5 = new sr4(2);
            ys1Var.a(0, 2, sr4Var5.a);
            int H = sr4Var5.H();
            if ((H >> 2) != 16382) {
                ys1Var.j();
                throw wr4.a("First frame does not start with sync code.", null);
            }
            ys1Var.j();
            this.l = H;
            zs1 zs1Var = this.f;
            String str3 = et6.a;
            long position = ys1Var.getPosition();
            long length = ys1Var.getLength();
            this.j.getClass();
            jy1 jy1Var3 = this.j;
            pr1 pr1Var = jy1Var3.k;
            if (pr1Var != null && ((long[]) pr1Var.b).length > 0) {
                ksVar = new ks(jy1Var3, position, (byte) 1);
                i = 0;
            } else if (length == -1 || jy1Var3.j <= 0) {
                i = 0;
                ksVar = new ks(jy1Var3.b());
            } else {
                int i6 = this.l;
                int i7 = jy1Var3.c;
                rr1 rr1Var = new rr1(jy1Var3, (byte) 11);
                gg ggVar = new gg(jy1Var3, i6);
                long b2 = jy1Var3.b();
                long j5 = jy1Var3.j;
                int i8 = jy1Var3.d;
                i = 0;
                if (i8 > 0) {
                    j = ((i8 + i7) / 2) + 1;
                } else {
                    int i9 = jy1Var3.a;
                    j = 64 + (((((i9 != jy1Var3.b || i9 <= 0) ? 4096L : i9) * jy1Var3.g) * jy1Var3.h) / 8);
                }
                fy1 fy1Var = new fy1(rr1Var, ggVar, b2, j5, position, length, j, Math.max(6, i7));
                this.m = fy1Var;
                ksVar = fy1Var.a;
            }
            zs1Var.seekMap(ksVar);
            this.h = (byte) 5;
            return i;
        }
        if (b != 5) {
            le6.d();
            return 0;
        }
        this.g.getClass();
        this.j.getClass();
        fy1 fy1Var2 = this.m;
        if (fy1Var2 != null && fy1Var2.c != null) {
            return fy1Var2.a(ys1Var, zy4Var);
        }
        if (this.o == -1) {
            jy1 jy1Var4 = this.j;
            ys1Var.j();
            ys1Var.h(1);
            byte[] bArr4 = new byte[1];
            ys1Var.a(0, 1, bArr4);
            boolean z5 = (bArr4[0] & 1) == 1;
            ys1Var.h(2);
            r11 = z5 ? 7 : 6;
            sr4 sr4Var6 = new sr4(r11);
            byte[] bArr5 = sr4Var6.a;
            int i10 = 0;
            while (i10 < r11) {
                int d = ys1Var.d(i10, r11 - i10, bArr5);
                if (d == -1) {
                    break;
                }
                i10 += d;
            }
            sr4Var6.M(i10);
            ys1Var.j();
            try {
                I = sr4Var6.I();
                if (!z5) {
                    I *= jy1Var4.b;
                }
                j3 = jy1Var4.j;
            } catch (NumberFormatException unused) {
            }
            if (j3 == 0 || I <= j3) {
                j4 = I;
                if (r4) {
                    throw wr4.a(null, null);
                }
                this.o = j4;
            }
            r4 = false;
            if (r4) {
            }
        } else {
            sr4 sr4Var7 = this.b;
            int i11 = sr4Var7.c;
            if (i11 < 32768) {
                int read = ys1Var.read(sr4Var7.a, i11, 32768 - i11);
                r4 = read == -1;
                if (!r4) {
                    sr4Var7.M(i11 + read);
                } else if (sr4Var7.a() == 0) {
                    long j6 = this.o * 1000000;
                    jy1 jy1Var5 = this.j;
                    String str4 = et6.a;
                    this.g.sampleMetadata(j6 / jy1Var5.e, 1, this.n, 0, null);
                    return -1;
                }
            } else {
                r4 = false;
            }
            int i12 = sr4Var7.b;
            int i13 = this.n;
            int i14 = this.k;
            if (i13 < i14) {
                sr4Var7.O(Math.min(i14 - i13, sr4Var7.a()));
            }
            this.j.getClass();
            int i15 = sr4Var7.b;
            while (true) {
                int i16 = sr4Var7.c - 16;
                hy1 hy1Var = this.e;
                if (i15 <= i16) {
                    sr4Var7.N(i15);
                    if (ln8.a(sr4Var7, this.j, this.l, hy1Var)) {
                        sr4Var7.N(i15);
                        j2 = hy1Var.a;
                        break;
                    }
                    i15++;
                } else {
                    if (r4) {
                        while (true) {
                            int i17 = sr4Var7.c;
                            if (i15 > i17 - this.k) {
                                sr4Var7.N(i17);
                                break;
                            }
                            sr4Var7.N(i15);
                            try {
                                z = ln8.a(sr4Var7, this.j, this.l, hy1Var);
                            } catch (IndexOutOfBoundsException unused2) {
                                z = false;
                            }
                            if (sr4Var7.b > sr4Var7.c) {
                                z = false;
                            }
                            if (z) {
                                sr4Var7.N(i15);
                                j2 = hy1Var.a;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        sr4Var7.N(i15);
                    }
                    j2 = -1;
                }
            }
            int i18 = sr4Var7.b - i12;
            sr4Var7.N(i12);
            this.g.sampleData(sr4Var7, i18);
            int i19 = this.n + i18;
            this.n = i19;
            if (j2 != -1) {
                long j7 = this.o * 1000000;
                jy1 jy1Var6 = this.j;
                String str5 = et6.a;
                this.g.sampleMetadata(j7 / jy1Var6.e, 1, i19, 0, null);
                this.n = 0;
                this.o = j2;
            }
            int length2 = sr4Var7.a.length - sr4Var7.c;
            if (sr4Var7.a() < 16 && length2 < 16) {
                int a4 = sr4Var7.a();
                byte[] bArr6 = sr4Var7.a;
                System.arraycopy(bArr6, sr4Var7.b, bArr6, 0, a4);
                sr4Var7.N(0);
                sr4Var7.M(a4);
            }
        }
        return 0;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            fy1 fy1Var = this.m;
            if (fy1Var != null) {
                fy1Var.d(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.b.K(0);
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        rn8.a(ys1Var, false, false);
        sr4 sr4Var = new sr4(4);
        ys1Var.a(0, 4, sr4Var.a);
        return sr4Var.C() == 1716281667;
    }

    @Override // xs1
    public final void release() {
    }
}
