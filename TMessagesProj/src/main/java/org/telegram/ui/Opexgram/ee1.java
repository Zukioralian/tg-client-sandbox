package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.Objects;
import org.telegram.tgnet.ConnectionsManager;

public final class ee1 extends le1 implements Comparable {
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final boolean I;
    public final boolean J;
    public final boolean K;
    public final byte e;
    public final boolean f;
    public final String h;
    public final ie1 l;
    public final boolean n;
    public final int p;
    public final int r;
    public final int s;
    public final int t;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final int y;
    public final boolean z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ee1(int i, bm6 bm6Var, int i2, ie1 ie1Var, int i3, boolean z, de1 de1Var, int i4) {
        super(i, bm6Var, i2);
        int i5;
        int i6;
        boolean z2 = false;
        String[] I;
        int i7;
        int i8;
        int i9;
        t02 t02Var;
        boolean z3;
        ie1 ie1Var2;
        boolean z4;
        im6 im6Var;
        int z5;
        this.l = ie1Var;
        boolean z6 = ie1Var.z0;
        gb5 gb5Var = ie1Var.v;
        gb5 gb5Var2 = ie1Var.q;
        int i10 = z6 ? 24 : 16;
        byte b = 0;
        this.v = false;
        this.h = oe1.j(this.d.d);
        this.n = of4.b(i3, false);
        int i11 = 0;
        while (true) {
            int i12 = gb5Var2.d;
            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (i11 >= i12) {
                i6 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = oe1.i(this.d, (String) gb5Var2.get(i11), false);
                if (i6 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.r = i11;
        this.p = i6;
        int i13 = this.d.f;
        int i14 = ie1Var.s;
        this.s = (i13 == 0 || i13 != i14) ? Integer.bitCount(i13 & i14) : Integer.MAX_VALUE;
        this.t = oe1.h(this.d, ie1Var.r);
        t02 t02Var2 = this.d;
        int i15 = t02Var2.f;
        this.w = i15 == 0 || (i15 & 1) != 0;
        this.z = (t02Var2.e & 1) != 0;
        String str = t02Var2.t;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        z5 = 0;
                        break;
                    }
                    z5 = -1;
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        z5 = 1;
                        break;
                    }
                    z5 = -1;
                    break;
                case 1504698186:
                    if (str.equals("audio/iamf")) {
                        z5 = 2;
                        break;
                    }
                    z5 = -1;
                    break;
                default:
                    z5 = -1;
                    break;
            }
            switch (z5) {
                case 0:
                case 1:
                case 2:
                    z2 = true;
                    break;
            }
            this.K = z2;
            int i16 = t02Var2.N;
            this.E = i16;
            this.F = t02Var2.P;
            int i17 = t02Var2.k;
            this.G = i17;
            this.f = (i17 != -1 || i17 <= ie1Var.u) && (i16 == -1 || i16 <= ie1Var.t) && de1Var.apply(t02Var2);
            I = et6.I();
            i7 = 0;
            while (true) {
                if (i7 < I.length) {
                    i8 = oe1.i(this.d, I[i7], false);
                    if (i8 <= 0) {
                        i7++;
                    } else {
                        break;
                    }
                } else {
                    i8 = 0;
                    i7 = Integer.MAX_VALUE;
                    break;
                }
            }
            this.x = i7;
            this.y = i8;
            i9 = 0;
            while (true) {
                if (i9 < gb5Var.d) {
                    String str2 = this.d.t;
                    if (str2 == null || !str2.equals(gb5Var.get(i9))) {
                        i9++;
                    } else {
                        i5 = i9;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.H = i5;
            this.I = (i3 & 384) != 128;
            this.J = (i3 & 64) != 64;
            t02Var = this.d;
            z3 = this.f;
            ie1Var2 = this.l;
            z4 = ie1Var2.B0;
            im6Var = ie1Var2.w;
            if (of4.b(i3, z4) && ((z3 || ie1Var2.y0) && (im6Var.a != 2 || oe1.k(ie1Var2, i3, t02Var)))) {
                b = (of4.b(i3, false) || !z3 || t02Var.k == -1 || ie1Var2.G || ie1Var2.F || (!ie1Var2.C0 && z) || im6Var.a == 2 || (i3 & i10) == 0) ? (byte) 1 : (byte) 2;
            }
            this.e = b;
        }
        z2 = false;
        this.K = z2;
        int i162 = t02Var2.N;
        this.E = i162;
        this.F = t02Var2.P;
        int i172 = t02Var2.k;
        this.G = i172;
        this.f = (i172 != -1 || i172 <= ie1Var.u) && (i162 == -1 || i162 <= ie1Var.t) && de1Var.apply(t02Var2);
        I = et6.I();
        i7 = 0;
        while (true) {
            if (i7 < I.length) {
                i7++;
            } else {
                break;
            }
        }
        this.x = i7;
        this.y = i8;
        i9 = 0;
        while (true) {
            if (i9 < gb5Var.d) {
                i9++;
            } else {
                break;
            }
        }
        this.H = i5;
        this.I = (i3 & 384) != 128;
        this.J = (i3 & 64) != 64;
        t02Var = this.d;
        z3 = this.f;
        ie1Var2 = this.l;
        z4 = ie1Var2.B0;
        im6Var = ie1Var2.w;
        if (of4.b(i3, z4)) {
            if (of4.b(i3, false)) {
            }
        }
        this.e = b;
    }

    @Override // le1
    public final int a() {
        return this.e;
    }

    @Override // le1
    public final boolean b(le1 le1Var) {
        int i;
        String str;
        ee1 ee1Var = (ee1) le1Var;
        t02 t02Var = ee1Var.d;
        this.l.getClass();
        t02 t02Var2 = this.d;
        int i2 = t02Var2.N;
        if (i2 == -1 || i2 != t02Var.N) {
            return false;
        }
        return (this.v || ((str = t02Var2.t) != null && TextUtils.equals(str, t02Var.t))) && (i = t02Var2.P) != -1 && i == t02Var.P && this.I == ee1Var.I && this.J == ee1Var.J;
    }

    @Override
    public final int compareTo(Object other) {
        return c((ee1) other);
    }

    public final int c(ee1 ee1Var) {
        cq4 cq4Var;
        cq4 a;
        boolean z = this.n;
        boolean z2 = this.f;
        if (z2 && z) {
            a = oe1.l;
            cq4Var = a;
        } else {
            cq4 cq4Var2 = oe1.l;
            cq4Var = cq4Var2;
            a = cq4Var2.a();
        }
        boolean z3 = ee1Var.n;
        int i = ee1Var.G;
        nx0 c = nx0.a.c(z, z3);
        Integer valueOf = Integer.valueOf(this.r);
        Integer valueOf2 = Integer.valueOf(ee1Var.r);
        gz3 gz3Var = gz3.c;
        nx0 b = c.b(valueOf, valueOf2, gz3Var).a(this.p, ee1Var.p).a(this.s, ee1Var.s).b(Integer.valueOf(this.t), Integer.valueOf(ee1Var.t), gz3Var).c(this.z, ee1Var.z).c(this.w, ee1Var.w).b(Integer.valueOf(this.x), Integer.valueOf(ee1Var.x), gz3Var).a(this.y, ee1Var.y).c(z2, ee1Var.f).b(Integer.valueOf(this.H), Integer.valueOf(ee1Var.H), gz3Var);
        boolean z4 = this.l.F;
        int i2 = this.G;
        if (z4) {
            b = b.b(Integer.valueOf(i2), Integer.valueOf(i), cq4Var.a());
        }
        nx0 b2 = b.c(this.I, ee1Var.I).c(this.J, ee1Var.J).c(this.K, ee1Var.K).b(Integer.valueOf(this.E), Integer.valueOf(ee1Var.E), a).b(Integer.valueOf(this.F), Integer.valueOf(ee1Var.F), a);
        if (Objects.equals(this.h, ee1Var.h)) {
            b2 = b2.b(Integer.valueOf(i2), Integer.valueOf(i), a);
        }
        return b2.e();
    }
}
