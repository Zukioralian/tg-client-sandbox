package org.telegram.ui.Opexgram;
import java.util.logging.Logger;
import org.telegram.tgnet.ConnectionsManager;

public final class ft8 {
    public static final Logger e = Logger.getLogger(ft8.class.getName());
    public static final boolean f = ca9.e;
    public vn5 a;
    public final byte[] b;
    public final int c;
    public int d;

    public ft8(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int f(String str) {
        int length;
        try {
            length = ka9.a(str);
        } catch (ta9 unused) {
            length = str.getBytes(ay8.a).length;
        }
        return t(length) + length;
    }

    public static int h(int i, jn8 jn8Var, q69 q69Var) {
        int t = t(i << 3) << 1;
        int c = jn8Var.c();
        if (c == -1) {
            c = q69Var.zzb(jn8Var);
            jn8Var.b(c);
        }
        return t + c;
    }

    public static int i(int i, ms8 ms8Var) {
        int t = t(i << 3);
        int i2 = ms8Var.i();
        return s47.s(i2, i2, t);
    }

    public static int m(int i) {
        return t(i << 3);
    }

    public static int n(int i, long j) {
        return o(j) + t(i << 3);
    }

    public static int o(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int p(int i) {
        if (i >= 0) {
            return t(i);
        }
        return 10;
    }

    public static int q(int i, long j) {
        return o((j << 1) ^ (j >> 63)) + t(i << 3);
    }

    public static int r(int i) {
        return t(i << 3) + 8;
    }

    public static int s(int i, int i2) {
        return t(i2) + t(i << 3);
    }

    public static int t(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int u(int i, int i2) {
        return t((i2 << 1) ^ (i2 >> 31)) + t(i << 3);
    }

    public static int v(int i) {
        return t(i << 3) + 4;
    }

    public final void a(byte b) {
        try {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            this.d = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e2) {
            throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void b(int i) {
        if (i >= 0) {
            g(i);
        } else {
            d(i);
        }
    }

    public final void c(int i, int i2) {
        g((i << 3) | i2);
    }

    public final void d(long j) {
        try {
        boolean z = f;
        byte[] bArr = this.b;
        if (!z || e() < 10) {
            while (true) {
                long j2 = j & (-128);
                try {
                    int i = this.d;
                    if (j2 == 0) {
                        this.d = i + 1;
                        bArr[i] = (byte) j;
                        return;
                    } else {
                        this.d = i + 1;
                        bArr[i] = (byte) ((((int) j) & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
                        j >>>= 7;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.d;
                if (j3 == 0) {
                    this.d = i2 + 1;
                    ca9.e(bArr, i2, (byte) j);
                    return;
                } else {
                    this.d = i2 + 1;
                    ca9.e(bArr, i2, (byte) ((((int) j) & 127) | ConnectionsManager.RequestFlagNeedQuickAck));
                    j >>>= 7;
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final int e() {
        return this.c - this.d;
    }

    public final void g(int i) {
        try {
        boolean z = f;
        byte[] bArr = this.b;
        if (z && !do8.a() && e() >= 5) {
            int i2 = i & (-128);
            int i3 = this.d;
            if (i2 == 0) {
                this.d = i3 + 1;
                ca9.e(bArr, i3, (byte) i);
                return;
            }
            this.d = i3 + 1;
            ca9.e(bArr, i3, (byte) (i | ConnectionsManager.RequestFlagNeedQuickAck));
            int i4 = i >>> 7;
            int i5 = i4 & (-128);
            int i6 = this.d;
            if (i5 == 0) {
                this.d = i6 + 1;
                ca9.e(bArr, i6, (byte) i4);
                return;
            }
            this.d = i6 + 1;
            ca9.e(bArr, i6, (byte) (i4 | ConnectionsManager.RequestFlagNeedQuickAck));
            int i7 = i >>> 14;
            int i8 = i7 & (-128);
            int i9 = this.d;
            if (i8 == 0) {
                this.d = i9 + 1;
                ca9.e(bArr, i9, (byte) i7);
                return;
            }
            this.d = i9 + 1;
            ca9.e(bArr, i9, (byte) (i7 | ConnectionsManager.RequestFlagNeedQuickAck));
            int i10 = i >>> 21;
            int i11 = i10 & (-128);
            int i12 = this.d;
            if (i11 == 0) {
                this.d = i12 + 1;
                ca9.e(bArr, i12, (byte) i10);
                return;
            }
            this.d = i12 + 1;
            ca9.e(bArr, i12, (byte) (i10 | ConnectionsManager.RequestFlagNeedQuickAck));
            int i13 = this.d;
            this.d = i13 + 1;
            ca9.e(bArr, i13, (byte) (i >>> 28));
            return;
        }
        while (true) {
            int i14 = i & (-128);
            try {
                int i15 = this.d;
                if (i14 == 0) {
                    this.d = i15 + 1;
                    bArr[i15] = (byte) i;
                    return;
                } else {
                    this.d = i15 + 1;
                    bArr[i15] = (byte) ((i & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
                    i >>>= 7;
                }
            } catch (IndexOutOfBoundsException e2) {
                throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void j(long j) {
        try {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            bArr[i] = (byte) j;
            int i3 = i + 2;
            this.d = i3;
            bArr[i2] = (byte) (j >> 8);
            int i4 = i + 3;
            this.d = i4;
            bArr[i3] = (byte) (j >> 16);
            int i5 = i + 4;
            this.d = i5;
            bArr[i4] = (byte) (j >> 24);
            int i6 = i + 5;
            this.d = i6;
            bArr[i5] = (byte) (j >> 32);
            int i7 = i + 6;
            this.d = i7;
            bArr[i6] = (byte) (j >> 40);
            int i8 = i + 7;
            this.d = i8;
            bArr[i7] = (byte) (j >> 48);
            this.d = i + 8;
            bArr[i8] = (byte) (j >> 56);
        } catch (IndexOutOfBoundsException e2) {
            throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void k(byte[] bArr, int i, int i2) {
        try {
        try {
            System.arraycopy(bArr, i, this.b, this.d, i2);
            this.d += i2;
        } catch (IndexOutOfBoundsException e2) {
            throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(i2)), e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void l(int i) {
        try {
        try {
            byte[] bArr = this.b;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            bArr[i2] = (byte) i;
            int i4 = i2 + 2;
            this.d = i4;
            bArr[i3] = (byte) (i >> 8);
            int i5 = i2 + 3;
            this.d = i5;
            bArr[i4] = (byte) (i >> 16);
            this.d = i2 + 4;
            bArr[i5] = (byte) (i >>> 24);
        } catch (IndexOutOfBoundsException e2) {
            throw new gt8(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
