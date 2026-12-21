package org.telegram.ui.Opexgram;
import android.util.SparseArray;

public final class tx implements u30 {
    public int a;
    public int b;
    public final Object c;

    public tx(bx3 bx3Var, t02 t02Var) {
        sr4 sr4Var = bx3Var.c;
        this.c = sr4Var;
        sr4Var.N(12);
        int E = sr4Var.E();
        if ("audio/raw".equals(t02Var.t)) {
            int u = et6.u(t02Var.Q) * t02Var.N;
            if (E % u != 0) {
                ak7.f("BoxParsers", "Audio sample size mismatch. stsd sample size: " + u + ", stsz sample size: " + E);
                E = u;
            }
        }
        this.a = E == 0 ? -1 : E;
        this.b = sr4Var.E();
    }

    @Override // u30
    public final int a() {
        return this.a;
    }

    @Override // u30
    public final int b() {
        return this.b;
    }

    @Override // u30
    public final int c() {
        int i = this.a;
        return i == -1 ? ((sr4) this.c).E() : i;
    }

    public final int d() {
        return ((((byte[]) this.c).length - this.a) << 3) - this.b;
    }

    public final int e(int i) {
        byte[] bArr = (byte[]) this.c;
        int i2 = 0;
        if (i < 1 || i > 32 || i > d()) {
            bq2.j(String.valueOf(i));
            return 0;
        }
        int i3 = this.b;
        if (i3 > 0) {
            int i4 = 8 - i3;
            int min = Math.min(i, i4);
            int i5 = i4 - min;
            int i6 = this.a;
            int i7 = (bArr[i6] & ((255 >> (8 - min)) << i5)) >> i5;
            i -= min;
            int i8 = this.b + min;
            this.b = i8;
            if (i8 == 8) {
                this.b = 0;
                this.a = i6 + 1;
            }
            i2 = i7;
        }
        if (i <= 0) {
            return i2;
        }
        while (i >= 8) {
            int i9 = this.a;
            i2 = (i2 << 8) | (bArr[i9] & 255);
            this.a = i9 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i2;
        }
        int i10 = 8 - i;
        int i11 = (i2 << i) | ((bArr[this.a] & ((255 >> i10) << i10)) >> i10);
        this.b += i;
        return i11;
    }

    public tx() {
        this.c = new xo0();
    }

    public tx(int i, int i2, SparseArray sparseArray) {
        this.a = i;
        this.b = i2;
        this.c = sparseArray;
    }

    public tx(byte[] bArr) {
        this.c = bArr;
    }
}
