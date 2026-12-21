package org.telegram.ui.Opexgram;
import java.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

public final class c3 implements in1 {
    public final /* synthetic */ byte a;
    public final cb0 b;
    public final sr4 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public fm6 h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public t02 m;
    public int n;
    public long o;

    public c3(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                cb0 cb0Var = new cb0(new byte[16], 16);
                this.b = cb0Var;
                this.c = new sr4(cb0Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                cb0 cb0Var2 = new cb0(new byte[ConnectionsManager.RequestFlagNeedQuickAck], ConnectionsManager.RequestFlagNeedQuickAck);
                this.b = cb0Var2;
                this.c = new sr4(cb0Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
        }
    }

    private final void b() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03d0  */
    @Override // in1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(sr4 sr4Var) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        byte b = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        cb0 cb0Var = this.b;
        long j2 = -9223372036854775807L;
        byte b2 = 0;
        byte b3 = 1;
        int i19 = 2;
        sr4 sr4Var2 = this.c;
        int i20 = 16;
        switch (b) {
            case 0:
                this.h.getClass();
                while (sr4Var.a() > 0) {
                    int i21 = this.i;
                    if (i21 == 0) {
                        while (sr4Var.a() > 0) {
                            if (this.k) {
                                int A = sr4Var.A();
                                if (A == 119) {
                                    this.k = false;
                                    this.i = (byte) 1;
                                    byte[] bArr = sr4Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    i19 = 2;
                                    b3 = 1;
                                    i20 = 16;
                                    b2 = 0;
                                } else {
                                    this.k = A == 11;
                                }
                            } else {
                                this.k = sr4Var.A() == 11;
                            }
                        }
                        b2 = 0;
                        b3 = 1;
                        i19 = 2;
                        i20 = 16;
                    } else if (i21 == b3) {
                        byte[] bArr2 = sr4Var2.a;
                        int min = Math.min(sr4Var.a(), 128 - this.j);
                        sr4Var.k(this.j, min, bArr2);
                        int i22 = this.j + min;
                        this.j = i22;
                        if (i22 == 128) {
                            cb0Var.l(b2);
                            int i23 = (cb0Var.c << 3) + cb0Var.d;
                            cb0Var.n(40);
                            byte b4 = cb0Var.f(5) > 10 ? b3 : (byte) 0;
                            cb0Var.l(i23);
                            int[] iArr = p30.d;
                            int[] iArr2 = p30.b;
                            if (b4 != 0) {
                                cb0Var.n(i20);
                                int f = cb0Var.f(i19);
                                int i24 = f != 0 ? f != b3 ? f != i19 ? -1 : i19 : b3 : 0;
                                cb0Var.n(3);
                                i4 = (cb0Var.f(11) + b3) << b3;
                                int f2 = cb0Var.f(i19);
                                if (f2 == 3) {
                                    i7 = p30.c[cb0Var.f(i19)];
                                    i8 = 3;
                                    i9 = 6;
                                } else {
                                    int f3 = cb0Var.f(i19);
                                    int i25 = p30.a[f3];
                                    i7 = iArr2[f2];
                                    i8 = f3;
                                    i9 = i25;
                                }
                                int i26 = i9 << 8;
                                int i27 = (i4 * i7) / (i9 << 5);
                                int f4 = cb0Var.f(3);
                                boolean e = cb0Var.e();
                                i2 = iArr[f4] + (e ? 1 : 0);
                                cb0Var.n(10);
                                if (cb0Var.e()) {
                                    i10 = 8;
                                    cb0Var.n(8);
                                } else {
                                    i10 = 8;
                                }
                                if (f4 == 0) {
                                    cb0Var.n(5);
                                    if (cb0Var.e()) {
                                        cb0Var.n(i10);
                                    }
                                }
                                if (i24 == b3 && cb0Var.e()) {
                                    cb0Var.n(16);
                                }
                                if (cb0Var.e()) {
                                    if (f4 > 2) {
                                        cb0Var.n(2);
                                    }
                                    if ((f4 & 1) == 0 || f4 <= 2) {
                                        i15 = 6;
                                    } else {
                                        i15 = 6;
                                        cb0Var.n(6);
                                    }
                                    if ((f4 & 4) != 0) {
                                        cb0Var.n(i15);
                                    }
                                    if (e && cb0Var.e()) {
                                        cb0Var.n(5);
                                    }
                                    if (i24 == 0) {
                                        if (cb0Var.e()) {
                                            i16 = 6;
                                            cb0Var.n(6);
                                        } else {
                                            i16 = 6;
                                        }
                                        if (f4 == 0 && cb0Var.e()) {
                                            cb0Var.n(i16);
                                        }
                                        if (cb0Var.e()) {
                                            cb0Var.n(i16);
                                        }
                                        int i28 = 2;
                                        int f5 = cb0Var.f(2);
                                        if (f5 == b3) {
                                            cb0Var.n(5);
                                        } else {
                                            if (f5 == 2) {
                                                cb0Var.n(12);
                                            } else if (f5 == 3) {
                                                int f6 = cb0Var.f(5);
                                                if (cb0Var.e()) {
                                                    cb0Var.n(5);
                                                    if (cb0Var.e()) {
                                                        i17 = 4;
                                                        cb0Var.n(4);
                                                    } else {
                                                        i17 = 4;
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(i17);
                                                    }
                                                    if (cb0Var.e()) {
                                                        if (cb0Var.e()) {
                                                            cb0Var.n(i17);
                                                        }
                                                        if (cb0Var.e()) {
                                                            cb0Var.n(i17);
                                                        }
                                                    }
                                                }
                                                if (cb0Var.e()) {
                                                    cb0Var.n(5);
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(7);
                                                        if (cb0Var.e()) {
                                                            cb0Var.n(8);
                                                        }
                                                    }
                                                }
                                                i28 = 2;
                                                cb0Var.n((f6 + 2) << 3);
                                                cb0Var.c();
                                            }
                                            i28 = 2;
                                        }
                                        if (f4 < i28) {
                                            if (cb0Var.e()) {
                                                cb0Var.n(14);
                                            }
                                            if (f4 == 0 && cb0Var.e()) {
                                                cb0Var.n(14);
                                            }
                                        }
                                        if (cb0Var.e()) {
                                            i11 = i8;
                                            if (i11 == 0) {
                                                cb0Var.n(5);
                                            } else {
                                                for (int i29 = 0; i29 < i9; i29++) {
                                                    if (cb0Var.e()) {
                                                        cb0Var.n(5);
                                                    }
                                                }
                                            }
                                            if (cb0Var.e()) {
                                                i12 = 3;
                                            } else {
                                                cb0Var.n(5);
                                                if (f4 == 2) {
                                                    cb0Var.n(4);
                                                }
                                                if (f4 >= 6) {
                                                    cb0Var.n(2);
                                                }
                                                if (cb0Var.e()) {
                                                    i14 = 8;
                                                    cb0Var.n(8);
                                                } else {
                                                    i14 = 8;
                                                }
                                                if (f4 == 0 && cb0Var.e()) {
                                                    cb0Var.n(i14);
                                                }
                                                i12 = 3;
                                                if (f2 < 3) {
                                                    cb0Var.m();
                                                }
                                            }
                                            if (i24 == 0 && i11 != i12) {
                                                cb0Var.m();
                                            }
                                            if (i24 == 2 || !(i11 == i12 || cb0Var.e())) {
                                                i13 = 6;
                                            } else {
                                                i13 = 6;
                                                cb0Var.n(6);
                                            }
                                            str = (!cb0Var.e() && cb0Var.f(i13) == 1 && cb0Var.f(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                            i6 = i7;
                                            i3 = i26;
                                            i5 = i27;
                                        }
                                    }
                                }
                                i11 = i8;
                                if (cb0Var.e()) {
                                }
                                if (i24 == 0) {
                                    cb0Var.m();
                                }
                                if (i24 == 2) {
                                }
                                i13 = 6;
                                if (!cb0Var.e()) {
                                }
                                i6 = i7;
                                i3 = i26;
                                i5 = i27;
                            } else {
                                cb0Var.n(32);
                                int f7 = cb0Var.f(2);
                                str = f7 == 3 ? null : "audio/ac3";
                                int f8 = cb0Var.f(6);
                                int i30 = p30.e[f8 / 2] * 1000;
                                int b5 = p30.b(f7, f8);
                                cb0Var.n(8);
                                int f9 = cb0Var.f(3);
                                if ((f9 & 1) == 0 || f9 == 1) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    cb0Var.n(2);
                                }
                                if ((f9 & 4) != 0) {
                                    cb0Var.n(i);
                                }
                                if (f9 == i) {
                                    cb0Var.n(i);
                                }
                                int i31 = f7 < 3 ? iArr2[f7] : -1;
                                i2 = iArr[f9] + (cb0Var.e() ? 1 : 0);
                                i3 = 1536;
                                i4 = b5;
                                i5 = i30;
                                i6 = i31;
                            }
                            int i32 = i2;
                            t02 t02Var = this.m;
                            if (t02Var == null || i32 != t02Var.N || i6 != t02Var.P || !Objects.equals(str, t02Var.t)) {
                                s02 s02Var = new s02();
                                s02Var.a = this.g;
                                s02Var.r = ev3.n(str3);
                                s02Var.s = ev3.n(str);
                                s02Var.M = i32;
                                s02Var.O = i6;
                                s02Var.d = str2;
                                s02Var.f = i18;
                                s02Var.j = i5;
                                if ("audio/ac3".equals(str)) {
                                    s02Var.i = i5;
                                }
                                t02 t02Var2 = new t02(s02Var);
                                this.m = t02Var2;
                                this.h.format(t02Var2);
                            }
                            this.n = i4;
                            this.l = (i3 * 1000000) / this.m.P;
                            sr4Var2.N(0);
                            this.h.sampleData(sr4Var2, ConnectionsManager.RequestFlagNeedQuickAck);
                            this.i = (byte) 2;
                            i19 = 2;
                            b2 = 0;
                            b3 = 1;
                            i20 = 16;
                        }
                    } else if (i21 == i19) {
                        int min2 = Math.min(sr4Var.a(), this.n - this.j);
                        this.h.sampleData(sr4Var, min2);
                        int i33 = this.j + min2;
                        this.j = i33;
                        if (i33 == this.n) {
                            wy8.p(this.o != -9223372036854775807L ? b3 : b2);
                            this.h.sampleMetadata(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = b2;
                        }
                    }
                }
                break;
            default:
                this.h.getClass();
                while (sr4Var.a() > 0) {
                    byte b6 = this.i;
                    if (b6 == 0) {
                        j = j2;
                        while (sr4Var.a() > 0) {
                            if (this.k) {
                                int A2 = sr4Var.A();
                                this.k = A2 == 172;
                                if (A2 == 64 || A2 == 65) {
                                    Object[] objArr = A2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = sr4Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = sr4Var.A() == 172;
                            }
                        }
                    } else if (b6 == 1) {
                        j = j2;
                        byte[] bArr4 = sr4Var2.a;
                        int min3 = Math.min(sr4Var.a(), 16 - this.j);
                        sr4Var.k(this.j, min3, bArr4);
                        int i34 = this.j + min3;
                        this.j = i34;
                        if (i34 == 16) {
                            cb0Var.l(0);
                            f3 c = b50.c(cb0Var);
                            char c2 = c.a;
                            t02 t02Var3 = this.m;
                            if (t02Var3 == null || 2 != t02Var3.N || c2 != t02Var3.P || !"audio/ac4".equals(t02Var3.t)) {
                                s02 s02Var2 = new s02();
                                s02Var2.a = this.g;
                                s02Var2.r = ev3.n(str3);
                                s02Var2.s = ev3.n("audio/ac4");
                                s02Var2.M = 2;
                                s02Var2.O = c2;
                                s02Var2.d = str2;
                                s02Var2.f = i18;
                                t02 t02Var4 = new t02(s02Var2);
                                this.m = t02Var4;
                                this.h.format(t02Var4);
                            }
                            this.n = c.b;
                            this.l = (c.c * 1000000) / this.m.P;
                            sr4Var2.N(0);
                            this.h.sampleData(sr4Var2, 16);
                            this.i = (byte) 2;
                        }
                    } else if (b6 == 2) {
                        int min4 = Math.min(sr4Var.a(), this.n - this.j);
                        this.h.sampleData(sr4Var, min4);
                        int i35 = this.j + min4;
                        this.j = i35;
                        if (i35 == this.n) {
                            wy8.p(this.o != j2);
                            j = j2;
                            this.h.sampleMetadata(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = (byte) 0;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    @Override // in1
    public final void c() {
        switch (this.a) {
            case 0:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
            default:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
        }
    }

    @Override // in1
    public final void d() {
        byte b = this.a;
    }

    @Override // in1
    public final void e() {
        byte b = this.a;
    }

    @Override // in1
    public final void f(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        switch (this.a) {
            case 0:
                bo6Var.a();
                bo6Var.b();
                this.g = bo6Var.e;
                bo6Var.b();
                this.h = zs1Var.track(bo6Var.d, 1);
                break;
            default:
                bo6Var.a();
                bo6Var.b();
                this.g = bo6Var.e;
                bo6Var.b();
                this.h = zs1Var.track(bo6Var.d, 1);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c3(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
