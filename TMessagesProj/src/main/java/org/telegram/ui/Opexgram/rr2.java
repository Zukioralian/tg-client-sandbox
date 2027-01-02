package org.telegram.ui.Opexgram;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;

public final class rr2 implements in1 {
    public final String a;
    public final int b;
    public final sr4 c;
    public final cb0 d;
    public fm6 e;
    public String f;
    public t02 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public rr2(String str, int i) {
        this.a = str;
        this.b = i;
        sr4 sr4Var = new sr4(ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        this.c = sr4Var;
        byte[] bArr = sr4Var.a;
        this.d = new cb0(bArr, bArr.length);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:

        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // in1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(sr4 sr4Var) {
        try {
        int f;
        boolean e;
        this.e.getClass();
        while (sr4Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    sr4 sr4Var2 = this.c;
                    cb0 cb0Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | sr4Var.A();
                        this.j = A;
                        if (A > sr4Var2.a.length) {
                            sr4Var2.K(A);
                            byte[] bArr = sr4Var2.a;
                            cb0Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            le6.d();
                            return;
                        }
                        int min = Math.min(sr4Var.a(), this.j - this.i);
                        sr4Var.k(this.i, min, cb0Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            cb0Var.l(0);
                            if (!cb0Var.e()) {
                                this.m = true;
                                int f2 = cb0Var.f(1);
                                int f3 = f2 == 1 ? cb0Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw wr4.a(null, null);
                                }
                                if (f2 == 1) {
                                    cb0Var.f((cb0Var.f(2) + 1) << 3);
                                }
                                if (!cb0Var.e()) {
                                    throw wr4.a(null, null);
                                }
                                this.o = cb0Var.f(6);
                                int f4 = cb0Var.f(4);
                                int f5 = cb0Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw wr4.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (cb0Var.c << 3) + cb0Var.d;
                                    int b2 = cb0Var.b();
                                    n0 c = dt.c(cb0Var, true);
                                    this.v = c.c;
                                    this.s = c.a;
                                    this.u = c.b;
                                    int b3 = b2 - cb0Var.b();
                                    cb0Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    cb0Var.g(b3, bArr2);
                                    s02 s02Var = new s02();
                                    s02Var.a = this.f;
                                    s02Var.r = ev3.n("video/mp2t");
                                    s02Var.s = ev3.n("audio/mp4a-latm");
                                    s02Var.k = this.v;
                                    s02Var.M = this.u;
                                    s02Var.O = this.s;
                                    s02Var.v = Collections.singletonList(bArr2);
                                    s02Var.d = this.a;
                                    s02Var.f = this.b;
                                    t02 t02Var = new t02(s02Var);
                                    if (!t02Var.equals(this.g)) {
                                        this.g = t02Var;
                                        this.t = 1024000000 / t02Var.P;
                                        this.e.format(t02Var);
                                    }
                                } else {
                                    int b4 = cb0Var.b();
                                    n0 c2 = dt.c(cb0Var, true);
                                    this.v = c2.c;
                                    this.s = c2.a;
                                    this.u = c2.b;
                                    cb0Var.n(cb0Var.f((cb0Var.f(2) + 1) << 3) - (b4 - cb0Var.b()));
                                }
                                int f6 = cb0Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    cb0Var.n(8);
                                } else if (f6 == 1) {
                                    cb0Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    cb0Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        le6.d();
                                        return;
                                    }
                                    cb0Var.n(1);
                                }
                                boolean e2 = cb0Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = cb0Var.f((cb0Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = cb0Var.e();
                                            this.r = (this.r << 8) + cb0Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (cb0Var.e()) {
                                    cb0Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw wr4.a(null, null);
                            }
                            if (this.o != 0) {
                                throw wr4.a(null, null);
                            }
                            if (this.p != 0) {
                                throw wr4.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = cb0Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (cb0Var.c << 3) + cb0Var.d;
                            if ((i4 & 7) == 0) {
                                sr4Var2.N(i4 >> 3);
                            } else {
                                cb0Var.g(i3 << 3, sr4Var2.a);
                                sr4Var2.N(0);
                            }
                            this.e.sampleData(sr4Var2, i3);
                            wy8.p(this.l != -9223372036854775807L);
                            this.e.sampleMetadata(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                cb0Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int A2 = sr4Var.A();
                    if ((A2 & 224) == 224) {
                        this.k = (short) (A2);
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (sr4Var.A() == 86) {
                this.h = (byte) 1;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // in1
    public final void c() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
    }

    @Override // in1
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.e = zs1Var.track(bo6Var.d, 1);
        bo6Var.b();
        this.f = bo6Var.e;
    }
}
