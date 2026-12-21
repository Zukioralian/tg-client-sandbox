package org.telegram.ui.Opexgram;

public final class ix3 implements in1 {
    public final sr4 a;
    public final jx3 b;
    public final String c;
    public final int d;
    public final String e;
    public fm6 f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public ix3(String str, int i, String str2) {
        sr4 sr4Var = new sr4(4);
        this.a = sr4Var;
        sr4Var.a[0] = -1;
        this.b = new jx3();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // in1
    public final void a(sr4 sr4Var) {
        this.f.getClass();
        while (sr4Var.a() > 0) {
            byte b = this.h;
            sr4 sr4Var2 = this.a;
            if (b == 0) {
                byte[] bArr = sr4Var.a;
                int i = sr4Var.b;
                int i2 = sr4Var.c;
                while (true) {
                    if (i >= i2) {
                        sr4Var.N(i2);
                        break;
                    }
                    byte b2 = bArr[i];
                    boolean z = (b2 & 255) == 255;
                    boolean z2 = this.k && (b2 & 224) == 224;
                    this.k = z;
                    if (z2) {
                        sr4Var.N(i + 1);
                        this.k = false;
                        sr4Var2.a[1] = bArr[i];
                        this.i = 2;
                        this.h = (byte) 1;
                        break;
                    }
                    i++;
                }
            } else if (b == 1) {
                int min = Math.min(sr4Var.a(), 4 - this.i);
                sr4Var.k(this.i, min, sr4Var2.a);
                int i3 = this.i + min;
                this.i = i3;
                if (i3 >= 4) {
                    sr4Var2.N(0);
                    int m = sr4Var2.m();
                    jx3 jx3Var = this.b;
                    if (jx3Var.a(m)) {
                        this.m = jx3Var.c;
                        if (!this.j) {
                            this.l = (jx3Var.g * 1000000) / jx3Var.d;
                            s02 s02Var = new s02();
                            s02Var.a = this.g;
                            s02Var.r = ev3.n(this.e);
                            s02Var.s = ev3.n(jx3Var.b);
                            s02Var.t = 4096;
                            s02Var.M = jx3Var.e;
                            s02Var.O = jx3Var.d;
                            s02Var.d = this.c;
                            s02Var.f = this.d;
                            this.f.format(new t02(s02Var));
                            this.j = true;
                        }
                        sr4Var2.N(0);
                        this.f.sampleData(sr4Var2, 4);
                        this.h = (byte) 2;
                    } else {
                        this.i = 0;
                        this.h = (byte) 1;
                    }
                }
            } else {
                if (b != 2) {
                    le6.d();
                    return;
                }
                int min2 = Math.min(sr4Var.a(), this.m - this.i);
                this.f.sampleData(sr4Var, min2);
                int i4 = this.i + min2;
                this.i = i4;
                if (i4 >= this.m) {
                    wy8.p(this.n != -9223372036854775807L);
                    this.f.sampleMetadata(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = (byte) 0;
                }
            }
        }
    }

    @Override // in1
    public final void c() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
    }

    @Override // in1
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.g = bo6Var.e;
        bo6Var.b();
        this.f = zs1Var.track(bo6Var.d, 1);
    }
}
