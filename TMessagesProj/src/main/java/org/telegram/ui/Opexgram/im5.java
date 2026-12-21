package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class im5 implements co6 {
    public final hm5 a;
    public final sr4 b = new sr4(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public im5(hm5 hm5Var) {
        this.a = hm5Var;
    }

    @Override // co6
    public final void a(sr4 sr4Var, int i) {
        boolean z = (i & 1) != 0;
        int A = z ? sr4Var.b + sr4Var.A() : -1;
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            sr4Var.N(A);
            this.d = 0;
        }
        while (sr4Var.a() > 0) {
            int i2 = this.d;
            sr4 sr4Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int A2 = sr4Var.A();
                    sr4Var.N(sr4Var.b - 1);
                    if (A2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(sr4Var.a(), 3 - this.d);
                sr4Var.k(this.d, min, sr4Var2.a);
                int i3 = this.d + min;
                this.d = i3;
                if (i3 == 3) {
                    sr4Var2.N(0);
                    sr4Var2.M(3);
                    sr4Var2.O(1);
                    int A3 = sr4Var2.A();
                    int A4 = sr4Var2.A();
                    this.e = (A3 & ConnectionsManager.RequestFlagNeedQuickAck) != 0;
                    int i4 = (((A3 & 15) << 8) | A4) + 3;
                    this.c = i4;
                    byte[] bArr = sr4Var2.a;
                    if (bArr.length < i4) {
                        sr4Var2.c(Math.min(4098, Math.max(i4, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(sr4Var.a(), this.c - this.d);
                sr4Var.k(this.d, min2, sr4Var2.a);
                int i5 = this.d + min2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        sr4Var2.M(i6);
                    } else {
                        if (et6.p(0, i6, -1, sr4Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        sr4Var2.M(this.c - 4);
                    }
                    sr4Var2.N(0);
                    this.a.a(sr4Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // co6
    public final void b(qg6 qg6Var, zs1 zs1Var, bo6 bo6Var) {
        this.a.b(qg6Var, zs1Var, bo6Var);
        this.f = true;
    }

    @Override // co6
    public final void c() {
        this.f = true;
    }
}
