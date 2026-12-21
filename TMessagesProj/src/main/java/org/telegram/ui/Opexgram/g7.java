package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;

public final class g7 implements in1 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public fm6 h;
    public fm6 i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public fm6 v;
    public long w;
    public final cb0 b = new cb0(new byte[7], 7);
    public final sr4 c = new sr4(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public g7(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r8v16 */
    @Override // in1
    public final void a(sr4 sr4Var) {
        int i;
        byte b;
        byte b2;
        int r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = et6.a;
        while (sr4Var.a() > 0) {
            byte b4 = this.j;
            sr4 sr4Var2 = this.c;
            byte b5 = 3;
            cb0 cb0Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = sr4Var.a;
                int i7 = sr4Var.b;
                int i8 = sr4Var.c;
                while (true) {
                    if (i7 >= i8) {
                        sr4Var.N(i7);
                        break;
                    }
                    i = i7 + 1;
                    b = b5;
                    b2 = bArr[i7];
                    int i9 = b2 & 255;
                    if (this.l != 512 || (((65280 | ((((byte) i9) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        r4 = i6;
                    } else {
                        if (this.n) {
                            break;
                        }
                        int i10 = i7 - 1;
                        sr4Var.N(i7);
                        byte[] bArr2 = cb0Var.b;
                        if (sr4Var.a() >= i6) {
                            sr4Var.k(i4, i6, bArr2);
                            cb0Var.l(i5);
                            int f = cb0Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = cb0Var.b;
                                    if (sr4Var.a() < i6) {
                                        break;
                                    }
                                    sr4Var.k(i4, i6, bArr3);
                                    cb0Var.l(2);
                                    i3 = 4;
                                    if (cb0Var.f(4) == this.p) {
                                        sr4Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = cb0Var.b;
                                if (sr4Var.a() < i3) {
                                    break;
                                }
                                sr4Var.k(i4, i3, bArr4);
                                cb0Var.l(14);
                                int f2 = cb0Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = sr4Var.a;
                                    int i12 = sr4Var.c;
                                    int i13 = i10 + f2;
                                    if (i13 < i12) {
                                        byte b6 = bArr5[i13];
                                        if (b6 != -1) {
                                            if (b6 == 73) {
                                                int i14 = i13 + 1;
                                                if (i14 == i12) {
                                                    break;
                                                }
                                                if (bArr5[i14] == 68) {
                                                    int i15 = i13 + 2;
                                                    if (i15 == i12) {
                                                        break;
                                                    } else if (bArr5[i15] == 51) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i16 = i13 + 1;
                                            if (i16 == i12) {
                                                break;
                                            }
                                            byte b7 = bArr5[i16];
                                            if ((((65280 | ((b7 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b7 & 8) >> 3) == f) {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                        r4 = 1;
                    }
                    short s = this.l;
                    int i17 = i9 | s;
                    if (i17 == 329) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 768;
                    } else if (i17 == 511) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 512;
                    } else if (i17 == 836) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 1024;
                    } else {
                        if (i17 == 1075) {
                            this.j = (byte) 2;
                            this.k = 3;
                            this.t = 0;
                            sr4Var2.N(0);
                            sr4Var.N(i);
                            break;
                        }
                        if (s != 256) {
                            this.l = (short) 256;
                            b3 = 3;
                            i2 = 0;
                            i6 = r4;
                            i5 = 4;
                            i4 = i2;
                            b5 = b3;
                        } else {
                            b3 = 3;
                            i2 = 0;
                        }
                    }
                    i7 = i;
                    i6 = r4;
                    i5 = 4;
                    i4 = i2;
                    b5 = b3;
                }
                this.q = (b2 & 8) >> 3;
                this.m = (b2 & 1) == 0;
                if (this.n) {
                    this.j = b;
                    this.k = 0;
                } else {
                    this.j = (byte) 1;
                    this.k = 0;
                }
                sr4Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = sr4Var2.a;
                    int min = Math.min(sr4Var.a(), 10 - this.k);
                    sr4Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.sampleData(sr4Var2, 10);
                        sr4Var2.N(6);
                        fm6 fm6Var = this.i;
                        int z = sr4Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = fm6Var;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = cb0Var.b;
                    int min2 = Math.min(sr4Var.a(), i19 - this.k);
                    sr4Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        cb0Var.l(0);
                        if (this.r) {
                            cb0Var.n(10);
                        } else {
                            int f3 = cb0Var.f(2) + 1;
                            if (f3 != 2) {
                                ak7.f("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            cb0Var.n(5);
                            int f4 = cb0Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & 248) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & ConnectionsManager.RequestFlagNeedQuickAck) | ((f4 << 3) & 120))};
                            n0 c = dt.c(new cb0(bArr8, 2), false);
                            s02 s02Var = new s02();
                            s02Var.a = this.g;
                            s02Var.r = ev3.n(this.f);
                            s02Var.s = ev3.n("audio/mp4a-latm");
                            s02Var.k = c.c;
                            s02Var.M = c.b;
                            s02Var.O = c.a;
                            s02Var.v = Collections.singletonList(bArr8);
                            s02Var.d = this.d;
                            s02Var.f = this.e;
                            t02 t02Var = new t02(s02Var);
                            this.s = 1024000000 / t02Var.P;
                            this.h.format(t02Var);
                            this.r = true;
                        }
                        cb0Var.n(4);
                        int f5 = cb0Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        fm6 fm6Var2 = this.h;
                        long j = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = fm6Var2;
                        this.w = j;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        le6.d();
                        return;
                    }
                    int min3 = Math.min(sr4Var.a(), this.t - this.k);
                    this.v.sampleData(sr4Var, min3);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        wy8.p(this.u != -9223372036854775807L);
                        this.v.sampleMetadata(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (sr4Var.a() != 0) {
                cb0Var.b[0] = sr4Var.a[sr4Var.b];
                cb0Var.l(2);
                int f6 = cb0Var.f(4);
                int i24 = this.p;
                if (i24 == -1 || f6 == i24) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = f6;
                    }
                    this.j = (byte) 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = (byte) 0;
                    this.k = 0;
                    this.l = (short) 256;
                }
            }
        }
    }

    @Override // in1
    public final void c() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
    }

    @Override // in1
    public final void f(int i, long j) {
        this.u = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.g = bo6Var.e;
        bo6Var.b();
        fm6 track = zs1Var.track(bo6Var.d, 1);
        this.h = track;
        this.v = track;
        if (!this.a) {
            this.i = new wj1();
            return;
        }
        bo6Var.a();
        bo6Var.b();
        fm6 track2 = zs1Var.track(bo6Var.d, 5);
        this.i = track2;
        s02 s02Var = new s02();
        bo6Var.b();
        s02Var.a = bo6Var.e;
        s02Var.r = ev3.n(this.f);
        s02Var.s = ev3.n("application/id3");
        s47.q(s02Var, track2);
    }
}
