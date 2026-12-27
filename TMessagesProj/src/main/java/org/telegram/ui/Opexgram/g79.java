package org.telegram.ui.Opexgram;

public abstract class g79 {
    public static int a(byte[] bArr, int i, j87 j87Var) {
        int f = f(bArr, i, j87Var);
        int i2 = j87Var.a;
        if (i2 < 0) {
            f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - f) {
            f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            j87Var.d = s48.c;
            return f;
        }
        j87Var.d = s48.l(f, i2, bArr);
        return f + i2;
    }

    public static int b(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static int c(uk8 uk8Var, int i, byte[] bArr, int i2, int i3, uc8 uc8Var, j87 j87Var) {
        wb8 zze = uk8Var.zze();
        uk8 uk8Var2 = uk8Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        j87 j87Var2 = j87Var;
        int k = k(zze, uk8Var2, bArr2, i2, i4, j87Var2);
        uk8Var2.zzf(zze);
        j87Var2.d = zze;
        uc8Var.add(zze);
        while (k < i4) {
            j87 j87Var3 = j87Var2;
            int i5 = i4;
            int f = f(bArr2, k, j87Var3);
            if (i != j87Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            uk8 uk8Var3 = uk8Var2;
            wb8 zze2 = uk8Var3.zze();
            k = k(zze2, uk8Var3, bArr3, f, i5, j87Var3);
            uk8Var2 = uk8Var3;
            bArr2 = bArr3;
            i4 = i5;
            j87Var2 = j87Var3;
            uk8Var2.zzf(zze2);
            j87Var2.d = zze2;
            uc8Var.add(zze2);
        }
        return k;
    }

    public static int d(byte[] bArr, int i, uc8 uc8Var, j87 j87Var) {
        bc8 bc8Var = (bc8) uc8Var;
        int f = f(bArr, i, j87Var);
        int i2 = j87Var.a + f;
        while (f < i2) {
            f = f(bArr, f, j87Var);
            bc8Var.j(j87Var.a);
        }
        if (f == i2) {
            return f;
        }
        f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int e(int i, byte[] bArr, int i2, int i3, co8 co8Var, j87 j87Var) {
        if ((i >>> 3) == 0) {
            f67.n("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int i5 = i(bArr, i2, j87Var);
            co8Var.c(i, Long.valueOf(j87Var.b));
            return i5;
        }
        if (i4 == 1) {
            co8Var.c(i, Long.valueOf(l(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int f = f(bArr, i2, j87Var);
            int i6 = j87Var.a;
            if (i6 < 0) {
                f67.n("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - f) {
                f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                co8Var.c(i, s48.c);
            } else {
                co8Var.c(i, s48.l(f, i6, bArr));
            }
            return f + i6;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                co8Var.c(i, Integer.valueOf(b(bArr, i2)));
                return i2 + 4;
            }
            f67.n("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i & (-8)) | 4;
        co8 b = co8.b();
        int i8 = j87Var.c + 1;
        j87Var.c = i8;
        if (i8 >= 100) {
            f67.n("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i9 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int f2 = f(bArr, i2, j87Var);
            int i10 = j87Var.a;
            if (i10 == i7) {
                i9 = i10;
                i2 = f2;
                break;
            }
            i2 = e(i10, bArr, f2, i3, b, j87Var);
            i9 = i10;
        }
        j87Var.c--;
        if (i2 > i3 || i9 != i7) {
            f67.n("Failed to parse the message.");
            return 0;
        }
        co8Var.c(i, b);
        return i2;
    }

    public static int f(byte[] bArr, int i, j87 j87Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return g(b, bArr, i2, j87Var);
        }
        j87Var.a = b;
        return i2;
    }

    public static int g(int i, byte[] bArr, int i2, j87 j87Var) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            j87Var.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            j87Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            j87Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            j87Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                j87Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int h(int i, byte[] bArr, int i2, int i3, uc8 uc8Var, j87 j87Var) {
        bc8 bc8Var = (bc8) uc8Var;
        int f = f(bArr, i2, j87Var);
        bc8Var.j(j87Var.a);
        while (f < i3) {
            int f2 = f(bArr, f, j87Var);
            if (i != j87Var.a) {
                break;
            }
            f = f(bArr, f2, j87Var);
            bc8Var.j(j87Var.a);
        }
        return f;
    }

    public static int i(byte[] bArr, int i, j87 j87Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            j87Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            byte next = bArr[i3];
            j2 |= (next & Byte.MAX_VALUE) << i4;
            b = next;
            i3 = i5;
        }
        j87Var.b = j2;
        return i3;
    }

    public static int j(Object obj, uk8 uk8Var, byte[] bArr, int i, int i2, int i3, j87 j87Var) {
        ej8 ej8Var = (ej8) uk8Var;
        int i4 = j87Var.c + 1;
        j87Var.c = i4;
        if (i4 >= 100) {
            f67.n("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int o = ej8Var.o(obj, bArr, i, i2, i3, j87Var);
        j87Var.c--;
        j87Var.d = obj;
        return o;
    }

    public static int k(Object obj, uk8 uk8Var, byte[] bArr, int i, int i2, j87 j87Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = g(i4, bArr, i3, j87Var);
            i4 = j87Var.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            f67.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = j87Var.c + 1;
        j87Var.c = i6;
        if (i6 >= 100) {
            f67.n("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return 0;
        }
        int i7 = i5 + i4;
        uk8Var.a(obj, bArr, i5, i7, j87Var);
        j87Var.c--;
        j87Var.d = obj;
        return i7;
    }

    public static long l(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }
}
