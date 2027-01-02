package org.telegram.ui.Opexgram;
import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class ww3 implements xs1 {
    public static final gk3 w = new gk3((byte) 16);
    public final int a;
    public final long b;
    public final sr4 c;
    public final jx3 d;
    public final r52 e;
    public final vg5 f;
    public final wj1 g;
    public zs1 h;
    public fm6 i;
    public fm6 j;
    public int k;
    public tu3 l;
    public tu3 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public pm5 s;
    public boolean t;
    public boolean u;
    public long v;

    public ww3(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new sr4(10);
        this.d = new jx3();
        this.e = new r52();
        this.n = -9223372036854775807L;
        this.f = new vg5((byte) 23);
        wj1 wj1Var = new wj1();
        this.g = wj1Var;
        this.j = wj1Var;
        this.q = -1L;
    }

    public final g01 a(ys1 ys1Var) throws java.io.IOException {
        sr4 sr4Var = this.c;
        ys1Var.a(0, 4, sr4Var.a);
        sr4Var.N(0);
        int m = sr4Var.m();
        jx3 jx3Var = this.d;
        jx3Var.a(m);
        return new g01(ys1Var.getLength(), ys1Var.getPosition(), jx3Var.f, jx3Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void b() {
        lm5 lm5Var = this.s;
        if ((lm5Var instanceof g01) && ((f01) lm5Var).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            g01 g01Var = (g01) this.s;
            this.s = new g01(this.q, g01Var.b, g01Var.e, g01Var.c, g01Var.g, false, g01Var.i);
            zs1 zs1Var = this.h;
            zs1Var.getClass();
            zs1Var.seekMap(this.s);
            fm6 fm6Var = this.i;
            fm6Var.getClass();
            fm6Var.durationUs(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:

        if (r9.g() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ys1 ys1Var) throws java.io.IOException {
        pm5 pm5Var = this.s;
        if (pm5Var != null) {
            long a = pm5Var.a();
            if (a != -1) {
            }
        }
        try {
            return !ys1Var.f(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean d(ys1 ys1Var, boolean z) throws java.io.IOException {
        int i;
        int i2;
        int a;
        ys1Var.j();
        if (ys1Var.getPosition() == 0) {
            int i3 = this.a;
            tu3 r = this.f.r(ys1Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? li2.c : null, ConnectionsManager.RequestFlagSmallDownload);
            this.l = r;
            if (r != null) {
                this.e.b(r);
            }
            i = (int) ys1Var.g();
            if (!z) {
                ys1Var.k(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!c(ys1Var)) {
                sr4 sr4Var = this.c;
                sr4Var.N(0);
                int m = sr4Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = lk7.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    ys1Var.h(a - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        b();
                        throw new EOFException();
                    }
                    if (z) {
                        ys1Var.j();
                        ys1Var.h(i + i6);
                    } else {
                        ys1Var.k(1);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                }
            } else if (i4 <= 0) {
                b();
                throw new EOFException();
            }
        }
        if (z) {
            ys1Var.k(i + i5);
        } else {
            ys1Var.j();
        }
        this.k = i2;
        return true;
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
        this.h = zs1Var;
        fm6 track = zs1Var.track(0, 1);
        this.i = track;
        this.j = track;
        this.h.endTracks();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0074, code lost:

        if (r3 != 1231971951) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034e, code lost:

        if (mz4.a.apply(r9) == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0385, code lost:

        if (((ie6) r10).a.equals("TLEN") == false) goto L154;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0660  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3;
        long j5;
        int i4;
        int i5;
        int m;
        long[] jArr;
        int i6 = 0;
        int i7 = 0;
        yw3 yw3Var = null;
        int i8 = 0;
        pm5 g01Var;
        long j6;
        tu3 tu3Var;
        pm5 pm5Var;
        boolean z;
        pm5 pm5Var2 = null;
        pm5 g01Var2 = null;
        tu3 tu3Var2;
        su3 su3Var;
        su3 su3Var2;
        char c;
        long T;
        int A;
        this.i.getClass();
        String str = et6.a;
        int i9 = this.k;
        r52 r52Var = this.e;
        jx3 jx3Var = this.d;
        if (i9 == 0) {
            try {
                d(ys1Var, false);
            } catch (EOFException unused) {
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            sr4 sr4Var = new sr4(jx3Var.c);
            ys1Var.a(0, jx3Var.c, sr4Var.a);
            int i10 = jx3Var.a & 1;
            byte b = jx3Var.e;
            int i11 = 21;
            j2 = 1;
            if (i10 != 0) {
                if (b != 1) {
                    i4 = 36;
                    j5 = 0;
                    if (sr4Var.c >= i4 + 4) {
                        sr4Var.N(i4);
                        i5 = sr4Var.m();
                        if (i5 != 1483304551) {
                        }
                        if (i5 != 1231971951) {
                            if (i5 == 1447187017) {
                                long length = ys1Var.getLength();
                                long position = ys1Var.getPosition();
                                sr4Var.O(6);
                                long j7 = position + jx3Var.c;
                                long m2 = j7 + sr4Var.m();
                                int m3 = sr4Var.m();
                                if (m3 > 0) {
                                    long Z = et6.Z(jx3Var.d, (m3 * jx3Var.g) - 1);
                                    int H = sr4Var.H();
                                    int H2 = sr4Var.H();
                                    int H3 = sr4Var.H();
                                    sr4Var.O(2);
                                    long[] jArr2 = new long[H];
                                    long[] jArr3 = new long[H];
                                    long j8 = position + jx3Var.c;
                                    int i12 = 0;
                                    while (true) {
                                        long[] jArr4 = jArr2;
                                        long[] jArr5 = jArr3;
                                        if (i12 < H) {
                                            jArr4[i12] = (i12 * Z) / H;
                                            jArr5[i12] = j8;
                                            if (H3 == 1) {
                                                A = sr4Var.A();
                                            } else if (H3 == 2) {
                                                A = sr4Var.H();
                                            } else if (H3 == 3) {
                                                A = sr4Var.D();
                                            } else {
                                                if (H3 != 4) {
                                                    break;
                                                }
                                                A = sr4Var.E();
                                            }
                                            j8 += A * H2;
                                            i12++;
                                            jArr2 = jArr4;
                                            jArr3 = jArr5;
                                            H = H;
                                        } else {
                                            if (length != -1 && length != m2) {
                                                StringBuilder k = yz4.k(length, "VBRI data size mismatch: ", ", ");
                                                k.append(m2);
                                                ak7.f("VbriSeeker", k.toString());
                                            }
                                            if (m2 != j8) {
                                                StringBuilder k2 = yz4.k(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                                k2.append(j8);
                                                k2.append("\nSeeking will be inaccurate.");
                                                ak7.f("VbriSeeker", k2.toString());
                                                m2 = Math.max(m2, j8);
                                            }
                                            g01Var = new ot6(jArr4, jArr5, Z, j7, m2);
                                        }
                                    }
                                }
                                g01Var = null;
                                ys1Var.k(jx3Var.c);
                                tu3Var = this.l;
                                long position2 = ys1Var.getPosition();
                                if (tu3Var != null) {
                                }
                                pm5Var = null;
                                z = this.t;
                                int i13 = this.a;
                                if (z) {
                                }
                                this.s = pm5Var2;
                                this.i.durationUs(pm5Var2.h());
                                this.h.seekMap(this.s);
                                tu3Var2 = this.l;
                                if (tu3Var2 == null) {
                                }
                                tu3Var2 = this.m;
                                s02 s02Var = new s02();
                                s02Var.r = ev3.n("audio/mpeg");
                                s02Var.s = ev3.n(jx3Var.b);
                                s02Var.t = 4096;
                                s02Var.M = jx3Var.e;
                                s02Var.O = jx3Var.d;
                                s02Var.Q = r52Var.a;
                                s02Var.R = r52Var.b;
                                s02Var.l = tu3Var2;
                                if (this.s.g() != -2147483647) {
                                }
                                this.j.format(new t02(s02Var));
                                this.p = ys1Var.getPosition();
                            } else if (i5 != 1483304551) {
                                ys1Var.j();
                                g01Var = null;
                                tu3Var = this.l;
                                long position22 = ys1Var.getPosition();
                                if (tu3Var != null) {
                                    su3[] su3VarArr = tu3Var.a;
                                    int length2 = su3VarArr.length;
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= length2) {
                                            su3Var = null;
                                            break;
                                        }
                                        su3 su3Var3 = su3VarArr[i14];
                                        if (rv3.class.isAssignableFrom(su3Var3.getClass())) {
                                            su3Var = (su3) rv3.class.cast(su3Var3);
                                        }
                                        su3Var = null;
                                        if (su3Var != null) {
                                            break;
                                        }
                                        i14++;
                                    }
                                    rv3 rv3Var = (rv3) su3Var;
                                    if (rv3Var != null) {
                                        int[] iArr = rv3Var.e;
                                        su3[] su3VarArr2 = tu3Var.a;
                                        int length3 = su3VarArr2.length;
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 >= length3) {
                                                su3Var2 = null;
                                                break;
                                            }
                                            su3 su3Var4 = su3VarArr2[i15];
                                            if (ie6.class.isAssignableFrom(su3Var4.getClass())) {
                                                su3Var2 = (su3) ie6.class.cast(su3Var4);
                                            }
                                            su3Var2 = null;
                                            if (su3Var2 != null) {
                                                break;
                                            }
                                            i15++;
                                        }
                                        ie6 ie6Var = (ie6) su3Var2;
                                        if (ie6Var == null) {
                                            T = -9223372036854775807L;
                                            c = 0;
                                        } else {
                                            c = 0;
                                            T = et6.T(Long.parseLong((String) ie6Var.c.get(0)));
                                        }
                                        int length4 = iArr.length;
                                        int i16 = length4 + 1;
                                        long[] jArr6 = new long[i16];
                                        long[] jArr7 = new long[i16];
                                        jArr6[c] = position22;
                                        jArr7[c] = 0;
                                        int i17 = 1;
                                        long j9 = 0;
                                        while (i17 <= length4) {
                                            int i18 = i17 - 1;
                                            int i19 = length4;
                                            long j10 = position22 + rv3Var.c + iArr[i18];
                                            j9 += rv3Var.d + rv3Var.f[i18];
                                            jArr6[i17] = j10;
                                            jArr7[i17] = j9;
                                            i17++;
                                            length4 = i19;
                                            position22 = j10;
                                        }
                                        pm5Var = new sv3(T, jArr6, jArr7);
                                        z = this.t;
                                        int i132 = this.a;
                                        if (z) {
                                            pm5Var2 = new om5(-9223372036854775807L);
                                        } else {
                                            if (pm5Var == null) {
                                                if (g01Var == null) {
                                                    g01Var = a(ys1Var);
                                                }
                                                pm5Var = g01Var;
                                            }
                                            if ((i132 & 4) != 0 && !pm5Var.d()) {
                                                g01Var2 = new mk2(pm5Var.h(), ys1Var.getPosition(), pm5Var.a());
                                            } else if ((pm5Var instanceof g01) || pm5Var.d() || (i132 & 1) == 0) {
                                                pm5Var2 = pm5Var;
                                            } else {
                                                long h = pm5Var.h();
                                                long a = pm5Var.a() != -1 ? pm5Var.a() : ys1Var.getLength();
                                                if (h == -9223372036854775807L || a == -1) {
                                                    pm5Var2 = a(ys1Var);
                                                } else {
                                                    long c2 = pm5Var.c() != -1 ? pm5Var.c() : 0L;
                                                    int a2 = ww8.a(a - c2, h);
                                                    if (a2 == -2147483647) {
                                                        pm5Var2 = a(ys1Var);
                                                    } else {
                                                        g01Var2 = new g01(a, c2, a2, -1, false, true, h);
                                                    }
                                                }
                                            }
                                            pm5Var2 = g01Var2;
                                        }
                                        this.s = pm5Var2;
                                        this.i.durationUs(pm5Var2.h());
                                        this.h.seekMap(this.s);
                                        tu3Var2 = this.l;
                                        if (tu3Var2 == null && (i132 & 8) == 0) {
                                            tu3 tu3Var3 = this.m;
                                            if (tu3Var3 != null) {
                                                tu3Var2 = tu3Var2.b(tu3Var3);
                                            }
                                        } else {
                                            tu3Var2 = this.m;
                                        }
                                        s02 s02Var2 = new s02();
                                        s02Var2.r = ev3.n("audio/mpeg");
                                        s02Var2.s = ev3.n(jx3Var.b);
                                        s02Var2.t = 4096;
                                        s02Var2.M = jx3Var.e;
                                        s02Var2.O = jx3Var.d;
                                        s02Var2.Q = r52Var.a;
                                        s02Var2.R = r52Var.b;
                                        s02Var2.l = tu3Var2;
                                        if (this.s.g() != -2147483647) {
                                            s02Var2.i = this.s.g();
                                        }
                                        this.j.format(new t02(s02Var2));
                                        this.p = ys1Var.getPosition();
                                    }
                                }
                                pm5Var = null;
                                z = this.t;
                                int i1322 = this.a;
                                if (z) {
                                }
                                this.s = pm5Var2;
                                this.i.durationUs(pm5Var2.h());
                                this.h.seekMap(this.s);
                                tu3Var2 = this.l;
                                if (tu3Var2 == null) {
                                }
                                tu3Var2 = this.m;
                                s02 s02Var22 = new s02();
                                s02Var22.r = ev3.n("audio/mpeg");
                                s02Var22.s = ev3.n(jx3Var.b);
                                s02Var22.t = 4096;
                                s02Var22.M = jx3Var.e;
                                s02Var22.O = jx3Var.d;
                                s02Var22.Q = r52Var.a;
                                s02Var22.R = r52Var.b;
                                s02Var22.l = tu3Var2;
                                if (this.s.g() != -2147483647) {
                                }
                                this.j.format(new t02(s02Var22));
                                this.p = ys1Var.getPosition();
                            }
                        }
                        m = sr4Var.m();
                        int E = (m & 1) == 0 ? sr4Var.E() : -1;
                        long C = (m & 2) == 0 ? sr4Var.C() : -1L;
                        if ((m & 4) != 4) {
                            long[] jArr8 = new long[100];
                            int i20 = 0;
                            while (i20 < 100) {
                                jArr8[i20] = sr4Var.A();
                                i20++;
                                C = C;
                            }
                            jArr = jArr8;
                        } else {
                            jArr = null;
                        }
                        long j11 = C;
                        if ((m & 8) != 0) {
                            sr4Var.O(4);
                        }
                        if (sr4Var.a() < 24) {
                            String y = sr4Var.y(9, StandardCharsets.UTF_8);
                            sr4Var.O(2);
                            float intBitsToFloat = Float.intBitsToFloat(sr4Var.m());
                            int H4 = sr4Var.H();
                            int H5 = sr4Var.H();
                            xw3 a3 = xw3.a(H4);
                            xw3 a4 = xw3.a(H5);
                            yw3Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new yw3(intBitsToFloat, a3, a4);
                            sr4Var.O(2);
                            int D = sr4Var.D();
                            i7 = (16773120 & D) >> 12;
                            i6 = D & 4095;
                            if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                                i7 += 529;
                                i6 = Math.max(0, i6 - 529);
                            }
                        } else {
                            i6 = -1;
                            i7 = -1;
                            yw3Var = null;
                        }
                        long j12 = E;
                        j87 j87Var = new j87();
                        jx3 jx3Var2 = new jx3();
                        jx3Var2.a = jx3Var.a;
                        jx3Var2.b = jx3Var.b;
                        jx3Var2.c = jx3Var.c;
                        jx3Var2.d = jx3Var.d;
                        jx3Var2.e = jx3Var.e;
                        jx3Var2.f = jx3Var.f;
                        jx3Var2.g = jx3Var.g;
                        j87Var.d = jx3Var2;
                        j87Var.b = j12;
                        j87Var.a = i7;
                        j87Var.c = i6;
                        jx3 jx3Var3 = (jx3) j87Var.d;
                        if ((r52Var.a != -1 || r52Var.b == -1) && i7 != -1 && i6 != -1) {
                            r52Var.a = i7;
                            r52Var.b = i6;
                        }
                        this.m = yw3Var == null ? new tu3(yw3Var) : null;
                        long position3 = ys1Var.getPosition();
                        ys1Var.k(jx3Var.c);
                        if (i5 != 1483304551) {
                            long length5 = ys1Var.getLength();
                            long a5 = j87Var.a();
                            if (a5 != -9223372036854775807L) {
                                if (j11 == -1 || length5 == -1 || position3 + j11 == length5) {
                                    j6 = j11;
                                } else {
                                    long j13 = length5 - position3;
                                    StringBuilder k3 = yz4.k(j13, "Data size mismatch between stream (", ") and Xing frame (");
                                    k3.append(j11);
                                    k3.append("), using smaller value.");
                                    ak7.e("XingSeeker", k3.toString());
                                    j6 = Math.min(j11, j13);
                                }
                                g01Var = new k87(position3, jx3Var3.c, a5, j6, jArr);
                                tu3Var = this.l;
                                long position222 = ys1Var.getPosition();
                                if (tu3Var != null) {
                                }
                                pm5Var = null;
                                z = this.t;
                                int i13222 = this.a;
                                if (z) {
                                }
                                this.s = pm5Var2;
                                this.i.durationUs(pm5Var2.h());
                                this.h.seekMap(this.s);
                                tu3Var2 = this.l;
                                if (tu3Var2 == null) {
                                }
                                tu3Var2 = this.m;
                                s02 s02Var222 = new s02();
                                s02Var222.r = ev3.n("audio/mpeg");
                                s02Var222.s = ev3.n(jx3Var.b);
                                s02Var222.t = 4096;
                                s02Var222.M = jx3Var.e;
                                s02Var222.O = jx3Var.d;
                                s02Var222.Q = r52Var.a;
                                s02Var222.R = r52Var.b;
                                s02Var222.l = tu3Var2;
                                if (this.s.g() != -2147483647) {
                                }
                                this.j.format(new t02(s02Var222));
                                this.p = ys1Var.getPosition();
                            }
                            g01Var = null;
                            tu3Var = this.l;
                            long position2222 = ys1Var.getPosition();
                            if (tu3Var != null) {
                            }
                            pm5Var = null;
                            z = this.t;
                            int i132222 = this.a;
                            if (z) {
                            }
                            this.s = pm5Var2;
                            this.i.durationUs(pm5Var2.h());
                            this.h.seekMap(this.s);
                            tu3Var2 = this.l;
                            if (tu3Var2 == null) {
                            }
                            tu3Var2 = this.m;
                            s02 s02Var2222 = new s02();
                            s02Var2222.r = ev3.n("audio/mpeg");
                            s02Var2222.s = ev3.n(jx3Var.b);
                            s02Var2222.t = 4096;
                            s02Var2222.M = jx3Var.e;
                            s02Var2222.O = jx3Var.d;
                            s02Var2222.Q = r52Var.a;
                            s02Var2222.R = r52Var.b;
                            s02Var2222.l = tu3Var2;
                            if (this.s.g() != -2147483647) {
                            }
                            this.j.format(new t02(s02Var2222));
                            this.p = ys1Var.getPosition();
                        } else {
                            long j14 = j11;
                            long length6 = ys1Var.getLength();
                            long a6 = j87Var.a();
                            if (a6 != -9223372036854775807L) {
                                if (j14 != -1) {
                                    length6 = position3 + j14;
                                    i8 = jx3Var3.c;
                                } else if (length6 != -1) {
                                    j14 = length6 - position3;
                                    i8 = jx3Var3.c;
                                }
                                long j15 = length6;
                                long j16 = j14 - i8;
                                int a7 = ww8.a(j16, a6);
                                if (a7 != -2147483647) {
                                    g01Var = new g01(j15, position3 + jx3Var3.c, a7, wr8.b(zt8.b(j16, j12, RoundingMode.HALF_UP)), false, true, a6);
                                    tu3Var = this.l;
                                    long position22222 = ys1Var.getPosition();
                                    if (tu3Var != null) {
                                    }
                                    pm5Var = null;
                                    z = this.t;
                                    int i1322222 = this.a;
                                    if (z) {
                                    }
                                    this.s = pm5Var2;
                                    this.i.durationUs(pm5Var2.h());
                                    this.h.seekMap(this.s);
                                    tu3Var2 = this.l;
                                    if (tu3Var2 == null) {
                                    }
                                    tu3Var2 = this.m;
                                    s02 s02Var22222 = new s02();
                                    s02Var22222.r = ev3.n("audio/mpeg");
                                    s02Var22222.s = ev3.n(jx3Var.b);
                                    s02Var22222.t = 4096;
                                    s02Var22222.M = jx3Var.e;
                                    s02Var22222.O = jx3Var.d;
                                    s02Var22222.Q = r52Var.a;
                                    s02Var22222.R = r52Var.b;
                                    s02Var22222.l = tu3Var2;
                                    if (this.s.g() != -2147483647) {
                                    }
                                    this.j.format(new t02(s02Var22222));
                                    this.p = ys1Var.getPosition();
                                }
                            }
                            g01Var = null;
                            tu3Var = this.l;
                            long position222222 = ys1Var.getPosition();
                            if (tu3Var != null) {
                            }
                            pm5Var = null;
                            z = this.t;
                            int i13222222 = this.a;
                            if (z) {
                            }
                            this.s = pm5Var2;
                            this.i.durationUs(pm5Var2.h());
                            this.h.seekMap(this.s);
                            tu3Var2 = this.l;
                            if (tu3Var2 == null) {
                            }
                            tu3Var2 = this.m;
                            s02 s02Var222222 = new s02();
                            s02Var222222.r = ev3.n("audio/mpeg");
                            s02Var222222.s = ev3.n(jx3Var.b);
                            s02Var222222.t = 4096;
                            s02Var222222.M = jx3Var.e;
                            s02Var222222.O = jx3Var.d;
                            s02Var222222.Q = r52Var.a;
                            s02Var222222.R = r52Var.b;
                            s02Var222222.l = tu3Var2;
                            if (this.s.g() != -2147483647) {
                            }
                            this.j.format(new t02(s02Var222222));
                            this.p = ys1Var.getPosition();
                        }
                    }
                    if (sr4Var.c >= 40) {
                        sr4Var.N(36);
                        if (sr4Var.m() == 1447187017) {
                            i5 = 1447187017;
                            if (i5 != 1231971951) {
                            }
                            m = sr4Var.m();
                            int E = (m & 1) == 0 ? sr4Var.E() : -1;
                            long C = (m & 2) == 0 ? sr4Var.C() : -1L;
                            if ((m & 4) != 4) {
                            }
                            long j112 = C;
                            if ((m & 8) != 0) {
                            }
                            if (sr4Var.a() < 24) {
                            }
                            long j122 = E;
                            j87 j87Var2 = new j87();
                            jx3 jx3Var22 = new jx3();
                            jx3Var22.a = jx3Var.a;
                            jx3Var22.b = jx3Var.b;
                            jx3Var22.c = jx3Var.c;
                            jx3Var22.d = jx3Var.d;
                            jx3Var22.e = jx3Var.e;
                            jx3Var22.f = jx3Var.f;
                            jx3Var22.g = jx3Var.g;
                            j87Var2.d = jx3Var22;
                            j87Var2.b = j122;
                            j87Var2.a = i7;
                            j87Var2.c = i6;
                            jx3 jx3Var32 = (jx3) j87Var2.d;
                            if (r52Var.a != -1) {
                            }
                            r52Var.a = i7;
                            r52Var.b = i6;
                            this.m = yw3Var == null ? new tu3(yw3Var) : null;
                            long position32 = ys1Var.getPosition();
                            ys1Var.k(jx3Var.c);
                            if (i5 != 1483304551) {
                            }
                        }
                    }
                    i5 = 0;
                    if (i5 != 1231971951) {
                    }
                    m = sr4Var.m();
                    int E = (m & 1) == 0 ? sr4Var.E() : -1;
                    long C = (m & 2) == 0 ? sr4Var.C() : -1L;
                    if ((m & 4) != 4) {
                    }
                    long j1122 = C;
                    if ((m & 8) != 0) {
                    }
                    if (sr4Var.a() < 24) {
                    }
                    long j1222 = E;
                    j87 j87Var22 = new j87();
                    jx3 jx3Var222 = new jx3();
                    jx3Var222.a = jx3Var.a;
                    jx3Var222.b = jx3Var.b;
                    jx3Var222.c = jx3Var.c;
                    jx3Var222.d = jx3Var.d;
                    jx3Var222.e = jx3Var.e;
                    jx3Var222.f = jx3Var.f;
                    jx3Var222.g = jx3Var.g;
                    j87Var22.d = jx3Var222;
                    j87Var22.b = j1222;
                    j87Var22.a = i7;
                    j87Var22.c = i6;
                    jx3 jx3Var322 = (jx3) j87Var22.d;
                    if (r52Var.a != -1) {
                    }
                    r52Var.a = i7;
                    r52Var.b = i6;
                    this.m = yw3Var == null ? new tu3(yw3Var) : null;
                    long position322 = ys1Var.getPosition();
                    ys1Var.k(jx3Var.c);
                    if (i5 != 1483304551) {
                    }
                }
            } else if (b == 1) {
                i11 = 13;
            }
            i4 = i11;
            j5 = 0;
            if (sr4Var.c >= i4 + 4) {
            }
            if (sr4Var.c >= 40) {
            }
            i5 = 0;
            if (i5 != 1231971951) {
            }
            m = sr4Var.m();
            int E = (m & 1) == 0 ? sr4Var.E() : -1;
            long C = (m & 2) == 0 ? sr4Var.C() : -1L;
            if ((m & 4) != 4) {
            }
            long j11222 = C;
            if ((m & 8) != 0) {
            }
            if (sr4Var.a() < 24) {
            }
            long j12222 = E;
            j87 j87Var222 = new j87();
            jx3 jx3Var2222 = new jx3();
            jx3Var2222.a = jx3Var.a;
            jx3Var2222.b = jx3Var.b;
            jx3Var2222.c = jx3Var.c;
            jx3Var2222.d = jx3Var.d;
            jx3Var2222.e = jx3Var.e;
            jx3Var2222.f = jx3Var.f;
            jx3Var2222.g = jx3Var.g;
            j87Var222.d = jx3Var2222;
            j87Var222.b = j12222;
            j87Var222.a = i7;
            j87Var222.c = i6;
            jx3 jx3Var3222 = (jx3) j87Var222.d;
            if (r52Var.a != -1) {
            }
            r52Var.a = i7;
            r52Var.b = i6;
            this.m = yw3Var == null ? new tu3(yw3Var) : null;
            long position3222 = ys1Var.getPosition();
            ys1Var.k(jx3Var.c);
            if (i5 != 1483304551) {
            }
        } else {
            j = 1000000;
            j2 = 1;
            j5 = 0;
            if (this.p != 0) {
                long position4 = ys1Var.getPosition();
                long j17 = this.p;
                if (position4 < j17) {
                    ys1Var.k((int) (j17 - position4));
                }
            }
        }
        if (this.r == 0) {
            ys1Var.j();
            if (c(ys1Var)) {
                j3 = -9223372036854775807L;
                i = -1;
                i2 = -1;
                if (i2 == i) {
                    pm5 pm5Var3 = this.s;
                    if (pm5Var3 instanceof mk2) {
                        long j18 = this.o - j2;
                        if (j18 >= 0) {
                            int i21 = r52Var.a;
                            if (i21 != i && (i3 = r52Var.b) != i) {
                                j18 = (j18 - i21) - i3;
                            }
                            if (j18 >= 0) {
                                j4 = ((j18 * j) / jx3Var.d) + this.n;
                                if (pm5Var3.h() != j4) {
                                    pm5 pm5Var4 = this.s;
                                    ((mk2) pm5Var4).d.c = j4;
                                    this.h.seekMap(pm5Var4);
                                    this.i.durationUs(this.s.h());
                                }
                            }
                        }
                        j4 = j3;
                        if (pm5Var3.h() != j4) {
                        }
                    }
                }
                return i2;
            }
            sr4 sr4Var2 = this.c;
            sr4Var2.N(0);
            int m4 = sr4Var2.m();
            if (((-128000) & m4) != (this.k & (-128000)) || lk7.a(m4) == -1) {
                j3 = -9223372036854775807L;
                ys1Var.k(1);
                this.k = 0;
                i = -1;
                i2 = 0;
                if (i2 == i) {
                }
                return i2;
            }
            jx3Var.a(m4);
            j3 = -9223372036854775807L;
            if (this.n == -9223372036854775807L) {
                this.n = this.s.b(ys1Var.getPosition());
                long j19 = this.b;
                if (j19 != -9223372036854775807L) {
                    this.n = (j19 - this.s.b(j5)) + this.n;
                }
            }
            this.r = jx3Var.c;
            long position5 = ys1Var.getPosition() + jx3Var.c;
            this.q = position5;
            pm5 pm5Var5 = this.s;
            if (pm5Var5 instanceof mk2) {
                lk2 lk2Var = ((mk2) pm5Var5).d;
                long j20 = (((this.o + jx3Var.g) * j) / jx3Var.d) + this.n;
                i8 i8Var = lk2Var.b;
                int i22 = i8Var.b;
                if (i22 == 0 || j20 - i8Var.h(i22 - 1) >= 100000) {
                    lk2Var.i(j20, position5);
                }
                if (this.u) {
                    long j21 = this.v;
                    i8 i8Var2 = lk2Var.b;
                    int i23 = i8Var2.b;
                    if (i23 != 0 && j21 - i8Var2.h(i23 - 1) < 100000) {
                        this.u = false;
                        this.j = this.i;
                    }
                }
            }
        } else {
            j3 = -9223372036854775807L;
        }
        int sampleData = this.j.sampleData((j81) ys1Var, this.r, true);
        if (sampleData != -1) {
            int i24 = this.r - sampleData;
            this.r = i24;
            if (i24 <= 0) {
                this.j.sampleMetadata(((this.o * j) / jx3Var.d) + this.n, 1, jx3Var.c, 0, null);
                this.o += jx3Var.g;
                this.r = 0;
                i2 = 0;
                i = -1;
                if (i2 == i) {
                }
                return i2;
            }
            i = -1;
            i2 = 0;
            if (i2 == i) {
            }
            return i2;
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        pm5 pm5Var = this.s;
        if (pm5Var instanceof mk2) {
            i8 i8Var = ((mk2) pm5Var).d.b;
            int i = i8Var.b;
            if (i == 0 || j2 - i8Var.h(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        return d(ys1Var, true);
    }

    @Override // xs1
    public final void release() {
    }

    public ww3(int i) {
        this(i, -9223372036854775807L);
    }
}
