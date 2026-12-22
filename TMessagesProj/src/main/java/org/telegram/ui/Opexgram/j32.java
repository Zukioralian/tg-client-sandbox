package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class j32 {
    public final fm6 a;
    public gm6 d;
    public od1 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public t02 l;
    public t02 m;
    public boolean n;
    public final am6 b = new am6();
    public final sr4 c = new sr4();
    public final sr4 j = new sr4(1);
    public final sr4 k = new sr4();

    public j32(fm6 fm6Var, gm6 gm6Var, od1 od1Var, t02 t02Var) {
        this.a = fm6Var;
        this.d = gm6Var;
        this.e = od1Var;
        this.m = t02Var;
        if (fj7.e(t02Var.t)) {
            this.l = t02Var;
        }
        this.d = gm6Var;
        this.e = od1Var;
        if (this.l == null) {
            fm6Var.format(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | 1073741824 : i;
    }

    public final zl6 b() {
        if (this.n) {
            am6 am6Var = this.b;
            od1 od1Var = am6Var.a;
            String str = et6.a;
            int i = od1Var.a;
            zl6 zl6Var = am6Var.m;
            if (zl6Var == null) {
                zl6[] zl6VarArr = this.d.a.n;
                zl6Var = zl6VarArr == null ? null : zl6VarArr[i];
            }
            if (zl6Var != null && zl6Var.a) {
                return zl6Var;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        sr4 sr4Var;
        zl6 b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        am6 am6Var = this.b;
        if (i3 != 0) {
            sr4Var = am6Var.n;
        } else {
            byte[] bArr = b.e;
            String str = et6.a;
            int length = bArr.length;
            sr4 sr4Var2 = this.k;
            sr4Var2.L(length, bArr);
            i3 = bArr.length;
            sr4Var = sr4Var2;
        }
        boolean z = am6Var.k && am6Var.l[this.f];
        boolean z2 = z || i2 != 0;
        sr4 sr4Var3 = this.j;
        sr4Var3.a[0] = (byte) ((z2 ? ConnectionsManager.RequestFlagNeedQuickAck : 0) | i3);
        sr4Var3.N(0);
        fm6 fm6Var = this.a;
        fm6Var.sampleData(sr4Var3, 1, 1);
        fm6Var.sampleData(sr4Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        sr4 sr4Var4 = this.c;
        if (!z) {
            sr4Var4.K(8);
            byte[] bArr2 = sr4Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            fm6Var.sampleData(sr4Var4, 8, 1);
            return i3 + 9;
        }
        sr4 sr4Var5 = am6Var.n;
        int H = sr4Var5.H();
        sr4Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            sr4Var4.K(i4);
            byte[] bArr3 = sr4Var4.a;
            sr4Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & 255);
            bArr3[3] = (byte) (i5 & 255);
        } else {
            sr4Var4 = sr4Var5;
        }
        fm6Var.sampleData(sr4Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        am6 am6Var = this.b;
        am6Var.d = 0;
        am6Var.p = 0L;
        am6Var.q = false;
        am6Var.k = false;
        am6Var.o = false;
        am6Var.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
