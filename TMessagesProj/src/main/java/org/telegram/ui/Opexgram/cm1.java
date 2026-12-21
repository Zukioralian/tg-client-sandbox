package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.List;

public final class cm1 implements in1 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public cm1(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new fm6[list.size()];
        this.c = -9223372036854775807L;
    }

    private final void b() {
    }

    private final void h() {
    }

    @Override // in1
    public final void a(sr4 sr4Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (sr4Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (sr4Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (sr4Var.a() == 0) {
                            z = false;
                        } else {
                            if (sr4Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = sr4Var.b;
                    int a = sr4Var.a();
                    for (fm6 fm6Var : (fm6[]) this.g) {
                        sr4Var.N(i);
                        fm6Var.sampleData(sr4Var, a);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                sr4 sr4Var2 = (sr4) this.f;
                ((fm6) this.g).getClass();
                if (this.b) {
                    int a2 = sr4Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(sr4Var.a, sr4Var.b, sr4Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            sr4Var2.N(0);
                            if (73 != sr4Var2.A() || 68 != sr4Var2.A() || 51 != sr4Var2.A()) {
                                ak7.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                sr4Var2.O(3);
                                this.d = sr4Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((fm6) this.g).sampleData(sr4Var, min2);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // in1
    public final void c() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // in1
    public final void d() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    wy8.p(this.c != -9223372036854775807L);
                    for (fm6 fm6Var : (fm6[]) this.g) {
                        fm6Var.sampleMetadata(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((fm6) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    wy8.p(this.c != -9223372036854775807L);
                    ((fm6) this.g).sampleMetadata(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // in1
    public final void e() {
        byte b = this.a;
    }

    @Override // in1
    public final void f(int i, long j) {
        int i2 = i & 4;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        switch (this.a) {
            case 0:
                fm6[] fm6VarArr = (fm6[]) this.g;
                for (int i = 0; i < fm6VarArr.length; i++) {
                    ao6 ao6Var = (ao6) ((List) this.f).get(i);
                    bo6Var.a();
                    bo6Var.b();
                    fm6 track = zs1Var.track(bo6Var.d, 3);
                    s02 s02Var = new s02();
                    bo6Var.b();
                    s02Var.a = bo6Var.e;
                    s02Var.r = ev3.n("video/mp2t");
                    s02Var.s = ev3.n("application/dvbsubs");
                    s02Var.v = Collections.singletonList(ao6Var.b);
                    s02Var.d = ao6Var.a;
                    s47.q(s02Var, track);
                    fm6VarArr[i] = track;
                }
                break;
            default:
                bo6Var.a();
                bo6Var.b();
                fm6 track2 = zs1Var.track(bo6Var.d, 5);
                this.g = track2;
                s02 s02Var2 = new s02();
                bo6Var.b();
                s02Var2.a = bo6Var.e;
                s02Var2.r = ev3.n("video/mp2t");
                s02Var2.s = ev3.n("application/id3");
                s47.q(s02Var2, track2);
                break;
        }
    }

    public cm1() {
        this.a = (byte) 1;
        this.f = new sr4(10);
        this.c = -9223372036854775807L;
    }
}
