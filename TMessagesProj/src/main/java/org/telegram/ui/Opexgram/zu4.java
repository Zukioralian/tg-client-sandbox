package org.telegram.ui.Opexgram;

public final class zu4 implements co6 {
    public final in1 a;
    public final cb0 b = new cb0(new byte[10], 10);
    public byte c = 0;
    public int d;
    public qg6 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public zu4(in1 in1Var) {
        this.a = in1Var;
    }

    @Override // co6
    public final void a(sr4 sr4Var, int i) {
        int i2 = 0;
        byte b = (byte) 0;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        in1 in1Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    ak7.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        le6.d();
                        return;
                    }
                    if (this.j != -1) {
                        ak7.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    in1Var.d();
                }
            }
            if (sr4Var.c == 0) {
                in1Var.e();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (sr4Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                cb0 cb0Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (d(sr4Var, cb0Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (d(sr4Var, cb0Var.b, Math.min(10, this.i)) && d(sr4Var, null, this.i)) {
                        cb0Var.l(i5);
                        if (this.f) {
                            cb0Var.n(4);
                            cb0Var.n(1);
                            cb0Var.n(1);
                            long f = (cb0Var.f(b3) << 30) | (cb0Var.f(15) << 15) | cb0Var.f(15);
                            cb0Var.n(1);
                            if (!this.h && this.g) {
                                cb0Var.n(4);
                                cb0Var.n(1);
                                cb0Var.n(1);
                                cb0Var.n(1);
                                this.e.b((cb0Var.f(b3) << 30) | (cb0Var.f(15) << 15) | cb0Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        in1Var.f(i6, j);
                        this.c = (byte) 3;
                        this.d = 0;
                        b3 = 3;
                        i4 = -1;
                        b2 = 2;
                        i5 = 0;
                    } else {
                        b = b3;
                        i2 = i5;
                    }
                } else {
                    if (b5 != b3) {
                        le6.d();
                        return;
                    }
                    int a = sr4Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        sr4Var.M(sr4Var.b + a);
                    }
                    in1Var.a(sr4Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            in1Var.d();
                            this.c = (byte) 1;
                            this.d = i5;
                        }
                    }
                    i2 = i5;
                    b = b3;
                }
            } else {
                i2 = i5;
                b = b3;
                sr4Var.O(sr4Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    @Override // co6
    public final void b(qg6 qg6Var, zs1 zs1Var, bo6 bo6Var) {
        this.e = qg6Var;
        this.a.g(zs1Var, bo6Var);
    }

    @Override // co6
    public final void c() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public final boolean d(sr4 sr4Var, byte[] bArr, int i) {
        int min = Math.min(sr4Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            sr4Var.O(min);
        } else {
            sr4Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean e() {
        cb0 cb0Var = this.b;
        cb0Var.l(0);
        int f = cb0Var.f(24);
        if (f != 1) {
            yz4.t(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        cb0Var.n(8);
        int f2 = cb0Var.f(16);
        cb0Var.n(5);
        this.k = cb0Var.e();
        cb0Var.n(2);
        this.f = cb0Var.e();
        this.g = cb0Var.e();
        cb0Var.n(6);
        int f3 = cb0Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            ak7.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
