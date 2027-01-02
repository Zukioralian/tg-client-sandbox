package org.telegram.ui.Opexgram;
import java.math.RoundingMode;

public final class g37 implements h37 {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final zs1 a;
    public final fm6 b;
    public final k37 c;
    public final int d;
    public final byte[] e;
    public final sr4 f;
    public final int g;
    public final t02 h;
    public int i;
    public long j;
    public int k;
    public long l;

    public g37(zs1 zs1Var, fm6 fm6Var, k37 k37Var) {
        try {
        this.a = zs1Var;
        this.b = fm6Var;
        this.c = k37Var;
        int i = k37Var.b;
        int max = Math.max(1, i / 10);
        this.g = max;
        sr4 sr4Var = new sr4(k37Var.e);
        sr4Var.t();
        int t = sr4Var.t();
        this.d = t;
        int i2 = k37Var.a;
        int i3 = k37Var.c;
        int i4 = (((i3 - (i2 << 2)) << 3) / (k37Var.d * i2)) + 1;
        if (t != i4) {
            throw wr4.a("Expected frames per block: " + i4 + "; got: " + t, null);
        }
        int g = et6.g(max, t);
        this.e = new byte[g * i3];
        this.f = new sr4((t << 1) * i2 * g);
        int i5 = ((i3 * i) << 3) / t;
        s02 s02Var = new s02();
        s02Var.s = ev3.n("audio/raw");
        s02Var.i = i5;
        s02Var.j = i5;
        s02Var.t = (max << 1) * i2;
        s02Var.M = i2;
        int i6 = k37Var.f;
        s02Var.N = i6 == 0 ? -1 : i6 << 2;
        s02Var.O = i;
        s02Var.P = 2;
        this.h = new t02(s02Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // h37
    public final void a(long j) {
        this.i = 0;
        this.j = j;
        this.k = 0;
        this.l = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:

        r9 = true;
     */
    @Override // h37
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ys1 ys1Var, long j) {
        try {
        boolean z;
        byte[] bArr;
        int i;
        sr4 sr4Var;
        int i2;
        int i3 = this.k;
        k37 k37Var = this.c;
        boolean z2 = true;
        int i4 = i3 / (k37Var.a << 1);
        int i5 = this.g;
        int i6 = this.d;
        int g = et6.g(i5 - i4, i6);
        int i7 = k37Var.c;
        int i8 = g * i7;
        if (j != 0) {
            z = false;
            while (true) {
                bArr = this.e;
                if (z || (i2 = this.i) >= i8) {
                    break;
                }
                int read = ys1Var.read(bArr, this.i, (int) Math.min(i8 - i2, j));
                if (read != -1) {
                    this.i += read;
                }
            }
            int i9 = this.i / i7;
            if (i9 > 0) {
                int i10 = 0;
                while (true) {
                    sr4Var = this.f;
                    if (i10 >= i9) {
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = k37Var.a;
                        if (i11 < i12) {
                            byte[] bArr2 = sr4Var.a;
                            int i13 = (i10 * i7) + (i11 << 2);
                            int i14 = i13 + (i12 << 2);
                            int i15 = (i7 / i12) - 4;
                            boolean z3 = z2;
                            int i16 = (short) (((bArr[i13 + 1] & 255) << 8) | (bArr[i13] & 255));
                            int min = Math.min(bArr[i13 + 2] & 255, 88);
                            int[] iArr = n;
                            int i17 = iArr[min];
                            int i18 = (((i10 * i6) * i12) + i11) << 1;
                            bArr2[i18] = (byte) (i16 & 255);
                            int i19 = i9;
                            bArr2[i18 + 1] = (byte) (i16 >> 8);
                            int i20 = 0;
                            while (i20 < (i15 << 1)) {
                                byte b = bArr[i14 + (((i20 / 8) * i12) << 2) + ((i20 / 2) % 4)];
                                int i21 = i20;
                                int i22 = i21 % 2 == 0 ? b & 15 : (b & 255) >> 4;
                                int i23 = ((((i22 & 7) << 1) + 1) * i17) >> 3;
                                if ((i22 & 8) != 0) {
                                    i23 = -i23;
                                }
                                i16 = et6.i(i16 + i23, -32768, 32767);
                                i18 += i12 << 1;
                                bArr2[i18] = (byte) (i16 & 255);
                                bArr2[i18 + 1] = (byte) (i16 >> 8);
                                min = et6.i(min + m[i22], 0, 88);
                                i10 = i10;
                                i17 = iArr[min];
                                i20 = i21 + 1;
                            }
                            i11++;
                            i9 = i19;
                            z2 = z3;
                        } else {
                            break;
                        }
                    }
                    i10++;
                }
                int i24 = i9;
                int i25 = ((i6 * i24) << 1) * k37Var.a;
                sr4Var.N(0);
                sr4Var.M(i25);
                this.i -= i24 * i7;
                int i26 = sr4Var.c;
                this.b.sampleData(sr4Var, i26);
                int i27 = this.k + i26;
                this.k = i27;
                if (i27 / (k37Var.a << 1) >= i5) {
                    d(i5);
                }
            }
            if (z && (i = this.k / (k37Var.a << 1)) > 0) {
                d(i);
            }
            return z;
        }
        z = true;

        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // h37
    public final void c(int i, long j) {
        m37 m37Var = new m37(this.c, this.d, i, j);
        this.a.seekMap(m37Var);
        t02 t02Var = this.h;
        fm6 fm6Var = this.b;
        fm6Var.format(t02Var);
        fm6Var.durationUs(m37Var.e);
    }

    public final void d(int i) {
        long j = this.j;
        long j2 = this.l;
        k37 k37Var = this.c;
        long j3 = k37Var.b;
        String str = et6.a;
        long b0 = j + et6.b0(j2, 1000000L, j3, RoundingMode.DOWN);
        int i2 = (i << 1) * k37Var.a;
        this.b.sampleMetadata(b0, 1, i2, this.k - i2, null);
        this.l += i;
        this.k -= i2;
    }
}
