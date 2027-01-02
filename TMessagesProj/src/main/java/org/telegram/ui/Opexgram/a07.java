package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Arrays;

public final class a07 extends d96 {
    public ir5 n;
    public int o;
    public boolean p;
    public c07 q;
    public b07 r;

    @Override // d96
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        c07 c07Var = this.q;
        this.o = c07Var != null ? c07Var.e : 0;
    }

    @Override // d96
    public final long b(sr4 sr4Var) {
        if ((sr4Var.a[0] & 1) == 1) {
            return -1L;
        }
        ir5 ir5Var = this.n;
        ir5Var.getClass();
        byte b = sr4Var.a[0];
        c07 c07Var = (c07) ir5Var.b;
        jk2[] jk2VarArr = (jk2[]) ir5Var.e;
        int i = jk2VarArr[(b >> 1) & (255 >>> (8 - r39.a(jk2VarArr.length - 1)))].b ? c07Var.f : c07Var.e;
        long j = this.p ? (this.o + i) / 4 : 0;
        byte[] bArr = sr4Var.a;
        int length = bArr.length;
        int i2 = sr4Var.c + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            sr4Var.L(copyOf.length, copyOf);
        } else {
            sr4Var.M(i2);
        }
        byte[] bArr2 = sr4Var.a;
        int i3 = sr4Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // d96
    public final boolean c(sr4 sr4Var, long j, by5 by5Var) {
        try {
        ir5 ir5Var;
        c07 c07Var;
        long j2;
        if (this.n != null) {
            ((t02) by5Var.b).getClass();
            return false;
        }
        c07 c07Var2 = this.q;
        int i = 4;
        if (c07Var2 == null) {
            r39.c(1, sr4Var, false);
            sr4Var.s();
            int A = sr4Var.A();
            int s = sr4Var.s();
            int o = sr4Var.o();
            int i2 = o <= 0 ? -1 : o;
            int o2 = sr4Var.o();
            int i3 = o2 <= 0 ? -1 : o2;
            sr4Var.o();
            int A2 = sr4Var.A();
            int pow = (int) Math.pow(2.0d, A2 & 15);
            int pow2 = (int) Math.pow(2.0d, (A2 & 240) >> 4);
            sr4Var.A();
            this.q = new c07(A, s, i2, i3, pow, pow2, Arrays.copyOf(sr4Var.a, sr4Var.c));
        } else {
            b07 b07Var = this.r;
            if (b07Var == null) {
                this.r = r39.b(sr4Var, true, true);
            } else {
                int i4 = sr4Var.c;
                byte[] bArr = new byte[i4];
                System.arraycopy(sr4Var.a, 0, bArr, 0, i4);
                short s2 = c07Var2.a;
                int i5 = 5;
                r39.c(5, sr4Var, false);
                int A3 = sr4Var.A() + 1;
                cb0 cb0Var = new cb0(sr4Var.a);
                int i6 = 3;
                cb0Var.n(sr4Var.b << 3);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = i6;
                    int i10 = 16;
                    if (i7 >= A3) {
                        c07 c07Var3 = c07Var2;
                        int i11 = 6;
                        int f = cb0Var.f(6) + 1;
                        for (int i12 = 0; i12 < f; i12++) {
                            if (cb0Var.f(16) != 0) {
                                throw wr4.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i13 = 1;
                        int f2 = cb0Var.f(6) + 1;
                        int i14 = 0;
                        while (i14 < f2) {
                            int f3 = cb0Var.f(i10);
                            if (f3 == 0) {
                                cb0Var.n(8);
                                cb0Var.n(16);
                                cb0Var.n(16);
                                cb0Var.n(6);
                                cb0Var.n(8);
                                int f4 = cb0Var.f(4) + 1;
                                for (int i15 = 0; i15 < f4; i15++) {
                                    cb0Var.n(8);
                                }
                            } else {
                                if (f3 != i13) {
                                    throw wr4.a("floor type greater than 1 not decodable: " + f3, null);
                                }
                                int f5 = cb0Var.f(i5);
                                int[] iArr = new int[f5];
                                int i16 = -1;
                                for (int i17 = 0; i17 < f5; i17++) {
                                    int f6 = cb0Var.f(4);
                                    iArr[i17] = f6;
                                    if (f6 > i16) {
                                        i16 = f6;
                                    }
                                }
                                int i18 = i16 + 1;
                                int[] iArr2 = new int[i18];
                                int i19 = 0;
                                while (i19 < i18) {
                                    iArr2[i19] = cb0Var.f(i9) + 1;
                                    int f7 = cb0Var.f(i8);
                                    if (f7 > 0) {
                                        cb0Var.n(8);
                                    }
                                    int[] iArr3 = iArr2;
                                    int i20 = 0;
                                    for (int i21 = 1; i20 < (i21 << f7); i21 = 1) {
                                        cb0Var.n(8);
                                        i20++;
                                    }
                                    i19++;
                                    iArr2 = iArr3;
                                    i9 = 3;
                                    i8 = 2;
                                }
                                int[] iArr4 = iArr2;
                                cb0Var.n(i8);
                                int f8 = cb0Var.f(4);
                                int i22 = 0;
                                int i23 = 0;
                                for (int i24 = 0; i24 < f5; i24++) {
                                    i22 += iArr4[iArr[i24]];
                                    while (i23 < i22) {
                                        cb0Var.n(f8);
                                        i23++;
                                    }
                                }
                            }
                            i14++;
                            i9 = 3;
                            i11 = 6;
                            i8 = 2;
                            i13 = 1;
                            i5 = 5;
                            i10 = 16;
                        }
                        int f9 = cb0Var.f(i11) + 1;
                        int i25 = 0;
                        while (i25 < f9) {
                            if (cb0Var.f(16) > 2) {
                                throw wr4.a("residueType greater than 2 is not decodable", null);
                            }
                            cb0Var.n(24);
                            cb0Var.n(24);
                            cb0Var.n(24);
                            int f10 = cb0Var.f(i11) + 1;
                            cb0Var.n(8);
                            int[] iArr5 = new int[f10];
                            for (int i26 = 0; i26 < f10; i26++) {
                                iArr5[i26] = ((cb0Var.e() ? cb0Var.f(5) : 0) << 3) + cb0Var.f(3);
                            }
                            for (int i27 = 0; i27 < f10; i27++) {
                                for (int i28 = 0; i28 < 8; i28++) {
                                    if ((iArr5[i27] & (1 << i28)) != 0) {
                                        cb0Var.n(8);
                                    }
                                }
                            }
                            i25++;
                            i11 = 6;
                        }
                        int f11 = cb0Var.f(i11) + 1;
                        for (int i29 = 0; i29 < f11; i29++) {
                            int f12 = cb0Var.f(16);
                            if (f12 != 0) {
                                ak7.c("VorbisUtil", "mapping type other than 0 not supported: " + f12);
                            } else {
                                int f13 = cb0Var.e() ? cb0Var.f(4) + 1 : 1;
                                if (cb0Var.e()) {
                                    int f14 = cb0Var.f(8) + 1;
                                    for (int i30 = 0; i30 < f14; i30++) {
                                        int i31 = s2 - 1;
                                        cb0Var.n(r39.a(i31));
                                        cb0Var.n(r39.a(i31));
                                    }
                                }
                                if (cb0Var.f(2) != 0) {
                                    throw wr4.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                                if (f13 > 1) {
                                    for (int i32 = 0; i32 < s2; i32++) {
                                        cb0Var.n(4);
                                    }
                                }
                                for (int i33 = 0; i33 < f13; i33++) {
                                    cb0Var.n(8);
                                    cb0Var.n(8);
                                    cb0Var.n(8);
                                }
                            }
                        }
                        int f15 = cb0Var.f(6) + 1;
                        jk2[] jk2VarArr = new jk2[f15];
                        for (int i34 = 0; i34 < f15; i34++) {
                            boolean e = cb0Var.e();
                            cb0Var.f(16);
                            cb0Var.f(16);
                            cb0Var.f(8);
                            jk2VarArr[i34] = new jk2((byte) 2, e);
                        }
                        if (!cb0Var.e()) {
                            throw wr4.a("framing bit after modes not set as expected", null);
                        }
                        ir5Var = new ir5(c07Var3, b07Var, bArr, jk2VarArr, (byte) 24);
                    } else {
                        if (cb0Var.f(24) != 5653314) {
                            throw wr4.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((cb0Var.d << 3) + cb0Var.e), null);
                        }
                        int f16 = cb0Var.f(16);
                        int f17 = cb0Var.f(24);
                        if (cb0Var.e()) {
                            cb0Var.n(5);
                            for (int i35 = 0; i35 < f17; i35 += cb0Var.f(r39.a(f17 - i35))) {
                            }
                        } else {
                            boolean e2 = cb0Var.e();
                            for (int i36 = 0; i36 < f17; i36++) {
                                if (!e2) {
                                    cb0Var.n(5);
                                } else if (cb0Var.e()) {
                                    cb0Var.n(5);
                                }
                            }
                        }
                        int f18 = cb0Var.f(i);
                        if (f18 > 2) {
                            throw wr4.a("lookup type greater than 2 not decodable: " + f18, null);
                        }
                        if (f18 == 1 || f18 == 2) {
                            cb0Var.n(32);
                            cb0Var.n(32);
                            int f19 = cb0Var.f(i) + 1;
                            cb0Var.n(1);
                            if (f18 != 1) {
                                c07Var = c07Var2;
                                j2 = f17 * f16;
                            } else if (f16 != 0) {
                                c07Var = c07Var2;
                                j2 = (long) Math.floor(Math.pow(f17, 1.0d / f16));
                            } else {
                                c07Var = c07Var2;
                                j2 = 0;
                            }
                            cb0Var.n((int) (j2 * f19));
                        } else {
                            c07Var = c07Var2;
                        }
                        i7++;
                        i6 = i9;
                        c07Var2 = c07Var;
                        i = 4;
                    }
                }
            }
        }
        ir5Var = null;
        this.n = ir5Var;
        if (ir5Var == null) {
            return true;
        }
        c07 c07Var4 = (c07) ir5Var.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c07Var4.g);
        arrayList.add((byte[]) ir5Var.d);
        tu3 a = d07.a(sj2.r(((b07) ir5Var.c).a));
        s02 s02Var = new s02();
        s02Var.r = ev3.n("audio/ogg");
        s02Var.s = ev3.n("audio/vorbis");
        s02Var.i = c07Var4.d;
        s02Var.j = c07Var4.c;
        s02Var.M = c07Var4.a;
        s02Var.O = c07Var4.b;
        s02Var.v = arrayList;
        s02Var.l = a;
        by5Var.b = new t02(s02Var);
        return true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // d96
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
