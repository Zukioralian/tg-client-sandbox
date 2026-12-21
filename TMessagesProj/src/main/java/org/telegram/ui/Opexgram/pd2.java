package org.telegram.ui.Opexgram;
import java.util.Collections;

public final class pd2 implements in1 {
    public final zm5 a;
    public String b;
    public fm6 c;
    public od2 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final gy3 g = new gy3(32);
    public final gy3 h = new gy3(33);
    public final gy3 i = new gy3(34);
    public final gy3 j = new gy3(39);
    public final gy3 k = new gy3(40);
    public long m = -9223372036854775807L;
    public final sr4 n = new sr4();

    public pd2(zm5 zm5Var) {
        this.a = zm5Var;
    }

    @Override // in1
    public final void a(sr4 sr4Var) {
        int i;
        this.c.getClass();
        String str = et6.a;
        while (sr4Var.a() > 0) {
            int i2 = sr4Var.b;
            int i3 = sr4Var.c;
            byte[] bArr = sr4Var.a;
            this.l += sr4Var.a();
            this.c.sampleData(sr4Var, sr4Var.a());
            while (i2 < i3) {
                int b = ok7.b(bArr, i2, i3, this.f);
                if (b == i3) {
                    h(i2, i3, bArr);
                    return;
                }
                int i4 = (bArr[b + 3] & 126) >> 1;
                if (b <= 0 || bArr[b - 1] != 0) {
                    i = 3;
                } else {
                    b--;
                    i = 4;
                }
                int i5 = b;
                int i6 = i;
                int i7 = i5 - i2;
                if (i7 > 0) {
                    h(i2, i5, bArr);
                }
                int i8 = i3 - i5;
                long j = this.l - i8;
                b(j, i8, i7 < 0 ? -i7 : 0, this.m);
                i(j, i8, i4, this.m);
                i2 = i5 + i6;
            }
        }
    }

    public final void b(long j, int i, int i2, long j2) {
        gf gfVar = this.a.d;
        od2 od2Var = this.d;
        boolean z = this.e;
        if (od2Var.j && od2Var.g) {
            od2Var.m = od2Var.c;
            od2Var.j = false;
        } else if (od2Var.h || od2Var.g) {
            if (z && od2Var.i) {
                od2Var.a(i + ((int) (j - od2Var.b)));
            }
            od2Var.k = od2Var.b;
            od2Var.l = od2Var.e;
            od2Var.m = od2Var.c;
            od2Var.i = true;
        }
        if (!this.e) {
            gy3 gy3Var = this.g;
            gy3Var.b(i2);
            gy3 gy3Var2 = this.h;
            gy3Var2.b(i2);
            gy3 gy3Var3 = this.i;
            gy3Var3.b(i2);
            if (gy3Var.c && gy3Var2.c && gy3Var3.c) {
                String str = this.b;
                int i3 = gy3Var.e;
                byte[] bArr = new byte[gy3Var2.e + i3 + gy3Var3.e];
                System.arraycopy(gy3Var.d, 0, bArr, 0, i3);
                System.arraycopy(gy3Var2.d, 0, bArr, gy3Var.e, gy3Var2.e);
                System.arraycopy(gy3Var3.d, 0, bArr, gy3Var.e + gy3Var2.e, gy3Var3.e);
                String str2 = null;
                my3 i4 = ok7.i(gy3Var2.d, 3, gy3Var2.e, null);
                iy3 iy3Var = i4.b;
                if (iy3Var != null) {
                    str2 = dv0.a(iy3Var.a, iy3Var.c, iy3Var.b, iy3Var.e, iy3Var.d, iy3Var.f);
                }
                s02 s02Var = new s02();
                s02Var.a = str;
                s02Var.r = ev3.n("video/mp2t");
                s02Var.s = ev3.n("video/hevc");
                s02Var.k = str2;
                s02Var.z = i4.e;
                s02Var.A = i4.f;
                s02Var.C = i4.g;
                s02Var.D = i4.h;
                s02Var.K = new xv0(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                s02Var.H = i4.i;
                s02Var.u = i4.j;
                s02Var.L = i4.a + 1;
                s02Var.v = Collections.singletonList(bArr);
                t02 t02Var = new t02(s02Var);
                this.c.format(t02Var);
                int i5 = t02Var.v;
                wy8.p(i5 != -1);
                gfVar.k(i5);
                this.e = true;
            }
        }
        gy3 gy3Var4 = this.j;
        boolean b = gy3Var4.b(i2);
        sr4 sr4Var = this.n;
        if (b) {
            sr4Var.L(ok7.m(gy3Var4.e, gy3Var4.d), gy3Var4.d);
            sr4Var.O(5);
            gfVar.a(j2, sr4Var);
        }
        gy3 gy3Var5 = this.k;
        if (gy3Var5.b(i2)) {
            sr4Var.L(ok7.m(gy3Var5.e, gy3Var5.d), gy3Var5.d);
            sr4Var.O(5);
            gfVar.a(j2, sr4Var);
        }
    }

    @Override // in1
    public final void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        ok7.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.c(0);
        od2 od2Var = this.d;
        if (od2Var != null) {
            od2Var.f = false;
            od2Var.g = false;
            od2Var.h = false;
            od2Var.i = false;
            od2Var.j = false;
        }
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
        this.c.getClass();
        String str = et6.a;
        this.a.d.c(0);
        b(this.l, 0, 0, this.m);
        i(this.l, 0, 48, this.m);
    }

    @Override // in1
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.b = bo6Var.e;
        bo6Var.b();
        fm6 track = zs1Var.track(bo6Var.d, 2);
        this.c = track;
        this.d = new od2(track);
        this.a.b(zs1Var, bo6Var);
    }

    public final void h(int i, int i2, byte[] bArr) {
        od2 od2Var = this.d;
        if (od2Var.f) {
            int i3 = od2Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                od2Var.g = (bArr[i4] & 128) != 0;
                od2Var.f = false;
            } else {
                od2Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, i2, bArr);
            this.h.a(i, i2, bArr);
            this.i.a(i, i2, bArr);
        }
        this.j.a(i, i2, bArr);
        this.k.a(i, i2, bArr);
    }

    public final void i(long j, int i, int i2, long j2) {
        od2 od2Var = this.d;
        boolean z = this.e;
        od2Var.g = false;
        od2Var.h = false;
        od2Var.e = j2;
        od2Var.d = 0;
        od2Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (od2Var.i && !od2Var.j) {
                if (z) {
                    od2Var.a(i);
                }
                od2Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                od2Var.h = !od2Var.j;
                od2Var.j = true;
            }
        }
        boolean z2 = i2 >= 16 && i2 <= 21;
        od2Var.c = z2;
        od2Var.f = z2 || i2 <= 9;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }
}
