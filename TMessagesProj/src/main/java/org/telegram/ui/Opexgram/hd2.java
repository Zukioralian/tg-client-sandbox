package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;

public final class hd2 implements in1 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public fm6 b;
    public final zm5 c;
    public final String d;
    public final sr4 e;
    public final gy3 f;
    public final boolean[] g = new boolean[4];
    public final gd2 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    public hd2(zm5 zm5Var, String str) {
        this.c = zm5Var;
        this.d = str;
        gd2 gd2Var = new gd2();
        gd2Var.d = new byte[ConnectionsManager.RequestFlagNeedQuickAck];
        this.h = gd2Var;
        if (zm5Var != null) {
            this.f = new gy3(178);
            this.e = new sr4();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e0  */
    @Override // in1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(sr4 sr4Var) {
        gd2 gd2Var;
        gy3 gy3Var;
        int i;
        boolean z;
        long j;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        int i2;
        float f = 0.0f;
        int i3 = 0;
        float f2;
        int i4;
        long j4;
        this.b.getClass();
        int i5 = sr4Var.b;
        int i6 = sr4Var.c;
        byte[] bArr = sr4Var.a;
        this.i += sr4Var.a();
        this.b.sampleData(sr4Var, sr4Var.a());
        while (true) {
            int b = ok7.b(bArr, i5, i6, this.g);
            gd2Var = this.h;
            gy3Var = this.f;
            if (b == i6) {
                break;
            }
            int i7 = b + 3;
            int i8 = sr4Var.a[i7] & 255;
            int i9 = b - i5;
            if (this.k) {
                i = i6;
            } else {
                if (i9 > 0) {
                    gd2Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                if (gd2Var.c) {
                    int i11 = gd2Var.a - i10;
                    gd2Var.a = i11;
                    if (gd2Var.b == 0 && i8 == 181) {
                        gd2Var.b = i11;
                        i = i6;
                    } else {
                        gd2Var.c = false;
                        String str = this.a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf((byte[]) gd2Var.d, gd2Var.a);
                        int i12 = copyOf[4] & 255;
                        byte b2 = copyOf[5];
                        i = i6;
                        int i13 = (i12 << 4) | ((b2 & 255) >> 4);
                        int i14 = ((b2 & 15) << 8) | (copyOf[6] & 255);
                        int i15 = (copyOf[7] & 240) >> 4;
                        if (i15 == 2) {
                            f = i14 << 2;
                            i3 = i13 * 3;
                        } else if (i15 == 3) {
                            f = i14 << 4;
                            i3 = i13 * 9;
                        } else if (i15 != 4) {
                            f2 = 1.0f;
                            s02 s02Var = new s02();
                            s02Var.a = str;
                            s02Var.r = ev3.n(this.d);
                            s02Var.s = ev3.n("video/mpeg2");
                            s02Var.z = i13;
                            s02Var.A = i14;
                            s02Var.H = f2;
                            s02Var.v = Collections.singletonList(copyOf);
                            t02 t02Var = new t02(s02Var);
                            i4 = (copyOf[7] & 15) - 1;
                            if (i4 >= 0 || i4 >= 8) {
                                j4 = 0;
                            } else {
                                double d = r[i4];
                                byte b3 = copyOf[gd2Var.b + 9];
                                int i16 = (b3 & 96) >> 5;
                                int denominator = b3 & 31;
                                if (i16 != denominator) {
                                    d = ((i16 + 1.0d) / (denominator + 1)) * d;
                                }
                                j4 = (long) (1000000.0d / d);
                            }
                            Pair create = Pair.create(t02Var, Long.valueOf(j4));
                            this.b.format((t02) create.first);
                            this.l = ((Long) create.second).longValue();
                            this.k = true;
                        } else {
                            f = i14 * 121;
                            i3 = i13 * 100;
                        }
                        f2 = f / i3;
                        s02 s02Var2 = new s02();
                        s02Var2.a = str;
                        s02Var2.r = ev3.n(this.d);
                        s02Var2.s = ev3.n("video/mpeg2");
                        s02Var2.z = i13;
                        s02Var2.A = i14;
                        s02Var2.H = f2;
                        s02Var2.v = Collections.singletonList(copyOf);
                        t02 t02Var2 = new t02(s02Var2);
                        i4 = (copyOf[7] & 15) - 1;
                        if (i4 >= 0) {
                        }
                        j4 = 0;
                        Pair create2 = Pair.create(t02Var2, Long.valueOf(j4));
                        this.b.format((t02) create2.first);
                        this.l = ((Long) create2.second).longValue();
                        this.k = true;
                    }
                } else {
                    i = i6;
                    if (i8 == 179) {
                        gd2Var.c = true;
                    }
                }
                gd2Var.a(0, 3, gd2.e);
            }
            if (gy3Var != null) {
                if (i9 > 0) {
                    gy3Var.a(i5, b, bArr);
                    i2 = 0;
                } else {
                    i2 = -i9;
                }
                if (gy3Var.b(i2)) {
                    int m = ok7.m(gy3Var.e, gy3Var.d);
                    String str2 = et6.a;
                    byte[] bArr2 = gy3Var.d;
                    sr4 sr4Var2 = this.e;
                    sr4Var2.L(m, bArr2);
                    this.c.a(this.o, sr4Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (sr4Var.a[b + 2] == 1) {
                        gy3Var.d(i8);
                    }
                    if (i8 != 0 || i8 == 179) {
                        int i17 = i - b;
                        if (this.q && this.k) {
                            j3 = this.o;
                            if (j3 != -9223372036854775807L) {
                                j = -9223372036854775807L;
                                this.b.sampleMetadata(j3, this.p ? 1 : 0, ((int) (this.i - this.n)) - i17, i17, null);
                                if (this.j || this.q) {
                                    this.n = this.i - i17;
                                    j2 = this.m;
                                    if (j2 == j) {
                                        long j5 = this.o;
                                        j2 = j5 != j ? j5 + this.l : j;
                                    }
                                    this.o = j2;
                                    z2 = false;
                                    this.p = false;
                                    this.m = j;
                                    z3 = true;
                                    this.j = true;
                                } else {
                                    z3 = true;
                                    z2 = false;
                                }
                                this.q = i8 == 0 ? z3 : z2;
                            }
                        }
                        j = -9223372036854775807L;
                        if (this.j) {
                        }
                        this.n = this.i - i17;
                        j2 = this.m;
                        if (j2 == j) {
                        }
                        this.o = j2;
                        z2 = false;
                        this.p = false;
                        this.m = j;
                        z3 = true;
                        this.j = true;
                        this.q = i8 == 0 ? z3 : z2;
                    } else if (i8 == 184) {
                        this.p = z;
                    }
                    i5 = i7;
                    i6 = i;
                }
            }
            z = true;
            if (i8 != 0) {
            }
            int i172 = i - b;
            if (this.q) {
                j3 = this.o;
                if (j3 != -9223372036854775807L) {
                }
            }
            j = -9223372036854775807L;
            if (this.j) {
            }
            this.n = this.i - i172;
            j2 = this.m;
            if (j2 == j) {
            }
            this.o = j2;
            z2 = false;
            this.p = false;
            this.m = j;
            z3 = true;
            this.j = true;
            this.q = i8 == 0 ? z3 : z2;
            i5 = i7;
            i6 = i;
        }
        if (!this.k) {
            gd2Var.a(i5, i6, bArr);
        }
        if (gy3Var != null) {
            gy3Var.a(i5, i6, bArr);
        }
    }

    @Override // in1
    public final void c() {
        ok7.a(this.g);
        gd2 gd2Var = this.h;
        gd2Var.c = false;
        gd2Var.a = 0;
        gd2Var.b = 0;
        gy3 gy3Var = this.f;
        if (gy3Var != null) {
            gy3Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.sampleMetadata(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override // in1
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.a = bo6Var.e;
        bo6Var.b();
        this.b = zs1Var.track(bo6Var.d, 2);
        zm5 zm5Var = this.c;
        if (zm5Var != null) {
            zm5Var.b(zs1Var, bo6Var);
        }
    }
}
