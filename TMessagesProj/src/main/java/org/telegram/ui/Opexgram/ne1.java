package org.telegram.ui.Opexgram;
import java.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

public final class ne1 extends le1 {
    public final boolean E;
    public byte F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public byte J;
    public boolean K;
    public final String L;
    public final boolean e;
    public final ie1 f;
    public boolean h;
    public boolean l;
    public boolean n;
    public int p;
    public int r;
    public final int s;
    public final int t;
    public final int v;
    public final int w;
    public final int x;
    public final boolean y;
    public final int z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0119 A[EDGE_INSN: B:162:0x0119->B:84:0x0119 BREAK  A[LOOP:1: B:77:0x0104->B:160:0x0116], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ne1(int i, bm6 bm6Var, int i2, ie1 ie1Var, int i3, String str, int i4, boolean z) {
        super(i, bm6Var, i2);
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        boolean z4;
        byte b;
        boolean z5;
        boolean z6;
        ie1 ie1Var2;
        t02 t02Var;
        int z7;
        String c;
        int i11;
        t02 t02Var2 = null;
        int i12;
        int i13;
        float f;
        int i14;
        t02 t02Var3;
        int i15;
        int i16;
        int i17;
        this.f = ie1Var;
        boolean z8 = ie1Var.x0;
        gb5 gb5Var = ie1Var.m;
        gb5 gb5Var2 = ie1Var.o;
        int i18 = z8 ? 24 : 16;
        byte b2 = 0;
        this.E = false;
        if (z && (((i15 = (t02Var3 = this.d).A) == -1 || i15 <= ie1Var.a) && ((i16 = t02Var3.B) == -1 || i16 <= ie1Var.b))) {
            float f2 = t02Var3.F;
            if ((f2 == -1.0f || f2 <= ie1Var.c) && ((i17 = t02Var3.k) == -1 || i17 <= ie1Var.d)) {
                z2 = true;
                this.e = z2;
                if (z && (((i12 = (t02Var2 = this.d).A) == -1 || i12 >= ie1Var.e) && ((i13 = t02Var2.B) == -1 || i13 >= ie1Var.f))) {
                    f = t02Var2.F;
                    if ((f != -1.0f || f >= ie1Var.g) && ((i14 = t02Var2.k) == -1 || i14 >= ie1Var.h)) {
                        z3 = true;
                        this.h = z3;
                        this.l = of4.b(i3, false);
                        t02 t02Var4 = this.d;
                        float f3 = t02Var4.F;
                        this.n = f3 == -1.0f && f3 >= 10.0f;
                        this.p = t02Var4.k;
                        int i19 = t02Var4.A;
                        this.r = (i19 != -1 || (i11 = t02Var4.B) == -1) ? -1 : i19 * i11;
                        i5 = 0;
                        while (true) {
                            i6 = gb5Var2.d;
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            if (i5 < i6) {
                                i8 = 0;
                                i5 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i8 = oe1.i(this.d, (String) gb5Var2.get(i5), false);
                                if (i8 > 0) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        this.t = i5;
                        this.v = i8;
                        int i20 = this.d.f;
                        int i21 = ie1Var.p;
                        cq4 cq4Var = oe1.l;
                        this.w = (i20 == 0 && i20 == i21) ? Integer.MAX_VALUE : Integer.bitCount(i20 & i21);
                        int i22 = this.d.f;
                        this.y = (i22 == 0 && (i22 & 1) == 0) ? false : true;
                        this.z = oe1.i(this.d, str, oe1.j(str) != null);
                        t02 t02Var5 = this.d;
                        str2 = t02Var5.t;
                        i9 = i3 & 384;
                        if (i9 == 256 && (c = b93.c(t02Var5)) != null) {
                            str2 = c;
                        }
                        i10 = 0;
                        while (true) {
                            if (i10 < gb5Var.d) {
                                if (str2 != null && str2.equals(gb5Var.get(i10))) {
                                    i7 = i10;
                                    break;
                                }
                                i10++;
                            } else {
                                break;
                            }
                        }
                        this.s = i7;
                        this.x = oe1.h(this.d, ie1Var.n);
                        this.G = i9 != 128 || i9 == 256;
                        z4 = i9 != 128;
                        this.H = z4;
                        this.I = (i3 & 64) != 64;
                        this.L = str2;
                        if (str2 != null) {
                            b = 4;
                            switch (str2.hashCode()) {
                                case -1851077871:
                                    if (str2.equals("video/dolby-vision")) {
                                        z7 = 0;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case -1662735862:
                                    if (str2.equals("video/av01")) {
                                        z7 = 1;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case -1662541442:
                                    if (str2.equals("video/hevc")) {
                                        z7 = 2;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case 1331836730:
                                    if (str2.equals("video/avc")) {
                                        z7 = 3;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                case 1599127257:
                                    if (str2.equals("video/x-vnd.on2.vp9")) {
                                        z7 = 4;
                                        break;
                                    }
                                    z7 = -1;
                                    break;
                                default:
                                    z7 = -1;
                                    break;
                            }
                            switch (z7) {
                                case 0:
                                    b = 5;
                                    break;
                                case 1:
                                    b = 4;
                                    break;
                                case 2:
                                    b = 3;
                                    break;
                                case 3:
                                    b = 1;
                                    break;
                                case 4:
                                    b = 2;
                                    break;
                            }
                            this.J = b;
                            if (z4) {
                                xv0 xv0Var = this.d.L;
                                if (xv0Var != null) {
                                    int i23 = xv0Var.c;
                                    if (i23 == 7 || i23 == 6) {
                                        z5 = true;
                                        this.K = z5;
                                        z6 = this.e;
                                        ie1Var2 = this.f;
                                        t02Var = this.d;
                                        if ((t02Var.f & 16384) == 0 && of4.b(i3, ie1Var2.B0) && (z6 || ie1Var2.w0)) {
                                            b2 = (of4.b(i3, false) || !this.h || !z6 || t02Var.k == -1 || ie1Var2.G || ie1Var2.F || (i3 & i18) == 0) ? (byte) 1 : (byte) 2;
                                        }
                                        this.F = b2;
                                    }
                                } else {
                                    xv0 xv0Var2 = xv0.h;
                                }
                            }
                            z5 = false;
                            this.K = z5;
                            z6 = this.e;
                            ie1Var2 = this.f;
                            t02Var = this.d;
                            if ((t02Var.f & 16384) == 0) {
                                if (of4.b(i3, false)) {
                                }
                            }
                            this.F = b2;
                        }
                        b = 0;
                        this.J = b;
                        if (z4) {
                        }
                        z5 = false;
                        this.K = z5;
                        z6 = this.e;
                        ie1Var2 = this.f;
                        t02Var = this.d;
                        if ((t02Var.f & 16384) == 0) {
                        }
                        this.F = b2;
                    }
                }
                z3 = false;
                this.h = z3;
                this.l = of4.b(i3, false);
                t02 t02Var42 = this.d;
                float f32 = t02Var42.F;
                this.n = f32 == -1.0f && f32 >= 10.0f;
                this.p = t02Var42.k;
                int i192 = t02Var42.A;
                this.r = (i192 != -1 || (i11 = t02Var42.B) == -1) ? -1 : i192 * i11;
                i5 = 0;
                while (true) {
                    i6 = gb5Var2.d;
                    i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    if (i5 < i6) {
                        i5++;
                    } else {
                        break;
                    }
                }
                this.t = i5;
                this.v = i8;
                int i202 = this.d.f;
                int i212 = ie1Var.p;
                cq4 cq4Var2 = oe1.l;
                this.w = (i202 == 0 && i202 == i212) ? Integer.MAX_VALUE : Integer.bitCount(i202 & i212);
                int i222 = this.d.f;
                this.y = (i222 == 0 && (i222 & 1) == 0) ? false : true;
                this.z = oe1.i(this.d, str, oe1.j(str) != null);
                t02 t02Var52 = this.d;
                str2 = t02Var52.t;
                i9 = i3 & 384;
                if (i9 == 256) {
                    str2 = c;
                }
                i10 = 0;
                while (true) {
                    if (i10 < gb5Var.d) {
                        i10++;
                    } else {
                        break;
                    }
                }
                this.s = i7;
                this.x = oe1.h(this.d, ie1Var.n);
                this.G = i9 != 128 || i9 == 256;
                if (i9 != 128) {
                }
                this.H = z4;
                this.I = (i3 & 64) != 64;
                this.L = str2;
                if (str2 != null) {
                }
                b = 0;
                this.J = b;
                if (z4) {
                }
                z5 = false;
                this.K = z5;
                z6 = this.e;
                ie1Var2 = this.f;
                t02Var = this.d;
                if ((t02Var.f & 16384) == 0) {
                }
                this.F = b2;
            }
        }
        z2 = false;
        this.e = z2;
        if (z) {
            f = t02Var2.F;
            if (f != -1.0f) {
            }
            z3 = true;
            this.h = z3;
            this.l = of4.b(i3, false);
            t02 t02Var422 = this.d;
            float f322 = t02Var422.F;
            this.n = f322 == -1.0f && f322 >= 10.0f;
            this.p = t02Var422.k;
            int i1922 = t02Var422.A;
            this.r = (i1922 != -1 || (i11 = t02Var422.B) == -1) ? -1 : i1922 * i11;
            i5 = 0;
            while (true) {
                i6 = gb5Var2.d;
                i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i5 < i6) {
                    i5++;
                } else {
                    break;
                }
            }
            this.t = i5;
            this.v = i8;
            int i2022 = this.d.f;
            int i2122 = ie1Var.p;
            cq4 cq4Var22 = oe1.l;
            this.w = (i2022 == 0 && i2022 == i2122) ? Integer.MAX_VALUE : Integer.bitCount(i2022 & i2122);
            int i2222 = this.d.f;
            this.y = (i2222 == 0 && (i2222 & 1) == 0) ? false : true;
            this.z = oe1.i(this.d, str, oe1.j(str) != null);
            t02 t02Var522 = this.d;
            str2 = t02Var522.t;
            i9 = i3 & 384;
            if (i9 == 256) {
            }
            i10 = 0;
            while (true) {
                if (i10 < gb5Var.d) {
                    i10++;
                } else {
                    break;
                }
            }
            this.s = i7;
            this.x = oe1.h(this.d, ie1Var.n);
            this.G = i9 != 128 || i9 == 256;
            if (i9 != 128) {
            }
            this.H = z4;
            this.I = (i3 & 64) != 64;
            this.L = str2;
            if (str2 != null) {
            }
            b = 0;
            this.J = b;
            if (z4) {
            }
            z5 = false;
            this.K = z5;
            z6 = this.e;
            ie1Var2 = this.f;
            t02Var = this.d;
            if ((t02Var.f & 16384) == 0) {
            }
            this.F = b2;
        }
        z3 = false;
        this.h = z3;
        this.l = of4.b(i3, false);
        t02 t02Var4222 = this.d;
        float f3222 = t02Var4222.F;
        this.n = f3222 == -1.0f && f3222 >= 10.0f;
        this.p = t02Var4222.k;
        int i19222 = t02Var4222.A;
        this.r = (i19222 != -1 || (i11 = t02Var4222.B) == -1) ? -1 : i19222 * i11;
        i5 = 0;
        while (true) {
            i6 = gb5Var2.d;
            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i5 < i6) {
                i5++;
            } else {
                break;
            }
        }
        this.t = i5;
        this.v = i8;
        int i20222 = this.d.f;
        int i21222 = ie1Var.p;
        cq4 cq4Var222 = oe1.l;
        this.w = (i20222 == 0 && i20222 == i21222) ? Integer.MAX_VALUE : Integer.bitCount(i20222 & i21222);
        int i22222 = this.d.f;
        this.y = (i22222 == 0 && (i22222 & 1) == 0) ? false : true;
        this.z = oe1.i(this.d, str, oe1.j(str) != null);
        t02 t02Var5222 = this.d;
        str2 = t02Var5222.t;
        i9 = i3 & 384;
        if (i9 == 256) {
        }
        i10 = 0;
        while (true) {
            if (i10 < gb5Var.d) {
                i10++;
            } else {
                break;
            }
        }
        this.s = i7;
        this.x = oe1.h(this.d, ie1Var.n);
        this.G = i9 != 128 || i9 == 256;
        if (i9 != 128) {
        }
        this.H = z4;
        this.I = (i3 & 64) != 64;
        this.L = str2;
        if (str2 != null) {
        }
        b = 0;
        this.J = b;
        if (z4) {
        }
        z5 = false;
        this.K = z5;
        z6 = this.e;
        ie1Var2 = this.f;
        t02Var = this.d;
        if ((t02Var.f & 16384) == 0) {
        }
        this.F = b2;
    }

    public static int c(ne1 ne1Var, ne1 ne1Var2) {
        nx0 c = nx0.a.c(ne1Var.l, ne1Var2.l);
        Integer valueOf = Integer.valueOf(ne1Var.t);
        Integer valueOf2 = Integer.valueOf(ne1Var2.t);
        gz3 gz3Var = gz3.c;
        return c.b(valueOf, valueOf2, gz3Var).a(ne1Var.v, ne1Var2.v).a(ne1Var.w, ne1Var2.w).b(Integer.valueOf(ne1Var.x), Integer.valueOf(ne1Var2.x), gz3Var).c(ne1Var.y, ne1Var2.y).a(ne1Var.z, ne1Var2.z).c(ne1Var.n, ne1Var2.n).c(ne1Var.e, ne1Var2.e).c(ne1Var.h, ne1Var2.h).b(Integer.valueOf(ne1Var.s), Integer.valueOf(ne1Var2.s), gz3Var).c(ne1Var.G, ne1Var2.G).c(ne1Var.I, ne1Var2.I).e();
    }

    @Override // le1
    public final int a() {
        return this.F;
    }

    @Override // le1
    public final boolean b(le1 le1Var) {
        ne1 ne1Var = (ne1) le1Var;
        if (!this.E && !Objects.equals(this.L, ne1Var.L)) {
            return false;
        }
        this.f.getClass();
        return this.G == ne1Var.G && this.I == ne1Var.I;
    }
}
