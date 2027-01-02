package org.telegram.ui.Opexgram;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.telegram.tgnet.ConnectionsManager;

public final class v58 {
    public static final Logger e = Logger.getLogger(v58.class.getName());
    public static final boolean f = hp8.e;
    public k95 a;
    public final byte[] b;
    public final int c;
    public int d;

    public v58(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            bq2.j(yz4.h(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int a(String str) {
        int length;
        try {
            length = wp8.c(str);
        } catch (rp8 unused) {
            length = str.getBytes(bd8.a).length;
        }
        return b(length) + length;
    }

    public static int b(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int c(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int r(int i, k18 k18Var, uk8 uk8Var) {
        return k18Var.b(uk8Var) + (b(i << 3) << 1);
    }

    public final void d(int i, byte[] bArr) {
        try {
        try {
            System.arraycopy(bArr, 0, this.b, this.d, i);
            this.d += i;
        } catch (IndexOutOfBoundsException e2) {
            throw new iv0(this.d, this.c, i, e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void e(int i, s48 s48Var) {
        o((i << 3) | 2);
        o(s48Var.j());
        d(s48Var.j(), s48Var.b);
    }

    public final void f(int i, int i2) {
        o((i << 3) | 5);
        g(i2);
    }

    public final void g(int i) {
        try {
        int i2 = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.d = i2 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new iv0(i2, this.c, 4, e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void h(int i, long j) {
        o((i << 3) | 1);
        i(j);
    }

    public final void i(long j) {
        try {
        int i = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.d = i + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new iv0(i, this.c, 8, e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void j(int i, int i2) {
        o(i << 3);
        k(i2);
    }

    public final void k(int i) {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    public final void l(int i, String str) {
        try {
        o((i << 3) | 2);
        int i2 = this.d;
        try {
            int b = b(str.length() * 3);
            int b2 = b(str.length());
            int i3 = this.c;
            byte[] bArr = this.b;
            if (b2 != b) {
                o(wp8.c(str));
                int i4 = this.d;
                this.d = wp8.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + b2;
                this.d = i5;
                int b3 = wp8.b(str, bArr, i5, i3 - i5);
                this.d = i2;
                o((b3 - i2) - b2);
                this.d = b3;
            }
        } catch (IndexOutOfBoundsException e2) {
            throw new iv0(e2);
        } catch (rp8 e3) {
            this.d = i2;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(bd8.a);
            try {
                int length = bytes.length;
                o(length);
                d(length, bytes);
            } catch (IndexOutOfBoundsException e4) {
                throw new iv0(e4);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void m(int i, int i2) {
        o((i << 3) | i2);
    }

    public final void n(int i, int i2) {
        o(i << 3);
        o(i2);
    }

    public final void o(int i) {
        try {
        int i2 = this.d;
        while (true) {
            int i3 = i & (-128);
            try {
                byte[] bArr = this.b;
                int i4 = i2 + 1;
                if (i3 == 0) {
                    try {
                        bArr[i2] = (byte) i;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new iv0(i4, this.c, 1, e2);
                    }
                    this.d = i4;
                    return;
                }
                try {
                    bArr[i2] = (byte) (i | ConnectionsManager.RequestFlagNeedQuickAck);
                } catch (IndexOutOfBoundsException e3) {
                    throw new iv0(i4, this.c, 1, e3);
                }
                i >>>= 7;
                i2 = i4;
            } catch (IndexOutOfBoundsException e4) {
                throw new iv0(i2, this.c, 1, e4);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void p(int i, long j) {
        o(i << 3);
        q(j);
    }

    public final void q(long j) {
        try {
        int i;
        int i2 = this.d;
        boolean z = f;
        byte[] bArr = this.b;
        int i3 = this.c;
        if (!z || i3 - i2 < 10) {
            int i4 = i2;
            long j2 = j;
            while ((j2 & (-128)) != 0) {
                int i5 = i4 + 1;
                try {
                    bArr[i4] = (byte) (((int) j2) | ConnectionsManager.RequestFlagNeedQuickAck);
                    j2 >>>= 7;
                    i4 = i5;
                } catch (IndexOutOfBoundsException e2) {
                    i = i5;
                    throw new iv0(i, i3, 1, e2);
                }
            }
            i = i4 + 1;
            try {
                bArr[i4] = (byte) j2;
            } catch (IndexOutOfBoundsException e3) {
                throw new iv0(i, i3, 1, e3);
            }
        } else {
            int i6 = i2;
            long j3 = j;
            while ((j3 & (-128)) != 0) {
                hp8.c.u(bArr, hp8.f + i6, (byte) (((int) j3) | ConnectionsManager.RequestFlagNeedQuickAck));
                j3 >>>= 7;
                i6++;
            }
            i = i6 + 1;
            hp8.c.u(bArr, hp8.f + i6, (byte) j3);
        }
        this.d = i;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
