package org.telegram.ui.Opexgram;

public final class i55 {
    public final /* synthetic */ byte a;
    public final qg6 b;
    public final sr4 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public i55(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new qg6(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new sr4();
                break;
            default:
                this.b = new qg6(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new sr4();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(sr4 sr4Var) {
        int i = sr4Var.b;
        if (sr4Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        sr4Var.k(0, 9, bArr);
        sr4Var.N(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return (((56 & j) >> 3) << 30) | ((j & 3) << 28) | ((bArr[1] & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
    }

    public final void a(ys1 ys1Var) {
        byte b = this.a;
        sr4 sr4Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = et6.b;
                sr4Var.L(bArr.length, bArr);
                this.d = true;
                ys1Var.j();
                break;
            default:
                byte[] bArr2 = et6.b;
                sr4Var.L(bArr2.length, bArr2);
                this.d = true;
                ys1Var.j();
                break;
        }
    }
}
