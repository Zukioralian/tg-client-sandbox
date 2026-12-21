package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

public final class li2 extends v09 {
    public static final h12 b = new h12((byte) 16);
    public static final h12 c = new h12((byte) 17);
    public final ji2 a;

    public li2(ji2 ji2Var) {
        this.a = ji2Var;
    }

    public static ef d(sr4 sr4Var, int i, int i2) {
        int v;
        String concat;
        int A = sr4Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        sr4Var.k(0, i3, bArr);
        if (i2 == 2) {
            concat = "image/" + qv7.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = qv7.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
            concat = c2.indexOf(47) == -1 ? "image/".concat(c2) : c2;
        }
        int i4 = bArr[v + 1] & 255;
        int i5 = v + 2;
        int u = u(i5, A, bArr);
        String str = new String(bArr, i5, u - i5, s);
        int r = r(A) + u;
        return new ef(i4, concat, str, i3 <= r ? et6.b : Arrays.copyOfRange(bArr, r, i3));
    }

    public static wd0 e(sr4 sr4Var, int i, int i2, boolean z, int i3, ji2 ji2Var) {
        int i4 = sr4Var.b;
        int v = v(i4, sr4Var.a);
        String str = new String(sr4Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        sr4Var.N(v + 1);
        int m = sr4Var.m();
        int m2 = sr4Var.m();
        if (m > m2) {
            return null;
        }
        long C = sr4Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = sr4Var.C();
        long j = C2 == 4294967295L ? -1L : C2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (sr4Var.b < i5) {
            mi2 h = h(i2, sr4Var, z, i3, ji2Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new wd0(str, m, m2, C, j, (mi2[]) arrayList.toArray(new mi2[0]));
    }

    public static yd0 f(sr4 sr4Var, int i, int i2, boolean z, int i3, ji2 ji2Var) {
        int i4 = sr4Var.b;
        int v = v(i4, sr4Var.a);
        String str = new String(sr4Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        sr4Var.N(v + 1);
        int A = sr4Var.A();
        boolean z2 = (A & 2) != 0;
        boolean z3 = (A & 1) != 0;
        int A2 = sr4Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = sr4Var.b;
            int v2 = v(i6, sr4Var.a);
            strArr[i5] = new String(sr4Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            sr4Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (sr4Var.b < i7) {
            mi2 h = h(i2, sr4Var, z, i3, ji2Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new yd0(str, z2, z3, strArr, (mi2[]) arrayList.toArray(new mi2[0]));
    }

    public static hw0 g(sr4 sr4Var, int i) {
        if (i < 4) {
            return null;
        }
        int A = sr4Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        sr4Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        sr4Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new hw0(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0195, code lost:

        if (r5 == 67) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0247  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [mi2] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [sr4] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [sr4] */
    /* JADX WARN: Type inference failed for: r1v8, types: [sr4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mi2 h(int i, sr4 sr4Var, boolean z, int i2, ji2 ji2Var) {
        int i3 = sr4Var.A();
        int i4 = sr4Var.A();
        int i5 = sr4Var.A();
        int i6 = i >= 3 ? sr4Var.A() : 0;
        int i7;
        if (i == 4) {
            i7 = sr4Var.E();
            if (!z) {
                i7 = (((i7 >> 24) & 255) << 21) | (i7 & 255) | (((i7 >> 8) & 255) << 7) | (((i7 >> 16) & 255) << 14);
            }
        } else {
            i7 = i == 3 ? sr4Var.E() : sr4Var.D();
        }
        int i8 = i >= 3 ? sr4Var.H() : 0;
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            sr4Var.N(sr4Var.c);
            return null;
        }
        int i9 = sr4Var.b + i7;
        if (i9 > sr4Var.c) {
            ak7.f("Id3Decoder", "Frame size exceeds remaining tag data");
            sr4Var.N(sr4Var.c);
            return null;
        }
        if (ji2Var != null && !ji2Var.a(i, i3, i4, i5, i6)) {
            sr4Var.N(i9);
            return null;
        }
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        if (i == 3) {
            z2 = (i8 & 0x80) != 0;
            z4 = (i8 & 0x20) != 0;
            z5 = (i8 & 0x40) != 0;
            z6 = false;
            z3 = z2;
        } else if (i == 4) {
            z2 = (i8 & 0x8) != 0;
            z4 = (i8 & 0x40) != 0;
            z5 = (i8 & 0x4) != 0;
            z6 = (i8 & 0x2) != 0;
            z3 = (i8 & 0x1) != 0;
        }
        if (z2 || z5) {
            ak7.f("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            sr4Var.N(i9);
            return null;
        }
        if (z4) {
            i7--;
            sr4Var.O(1);
        }
        if (z3) {
            i7 -= 4;
            sr4Var.O(4);
        }
        if (z6) {
            i7 = w(sr4Var, i7);
        }
        mi2 mi2Var = null;
        Throwable th = null;
        try {
            if (i4 == 84 && i3 == 88 && i5 == 88 && (i == 2 || i6 == 88)) {
                mi2Var = o(sr4Var, i7);
            } else if (i4 == 84) {
                mi2Var = m(i7, sr4Var, t(i, i4, i3, i5, i6));
            } else if (i4 == 87 && i3 == 88 && i5 == 88 && (i == 2 || i6 == 88)) {
                mi2Var = q(sr4Var, i7);
            } else if (i4 == 87) {
                mi2Var = p(i7, sr4Var, t(i, i4, i3, i5, i6));
            } else if (i4 == 80 && i3 == 82 && i5 == 73 && i6 == 86) {
                mi2Var = k(sr4Var, i7);
            } else if (i4 == 71 && i3 == 69 && i5 == 79 && (i6 == 66 || i == 2)) {
                mi2Var = i(sr4Var, i7);
            } else if ((i == 2 && i4 == 80 && i3 == 73 && i5 == 67) || (i4 == 65 && i3 == 80 && i5 == 73 && i6 == 67)) {
                mi2Var = d(sr4Var, i7, i);
            } else if (i4 == 67 && i3 == 79 && i5 == 77 && (i6 == 77 || i == 2)) {
                mi2Var = g(sr4Var, i7);
            } else if (i4 == 67 && i3 == 72 && i5 == 65 && i6 == 80) {
                mi2Var = e(sr4Var, i7, i, z, i2, ji2Var);
            } else if (i4 == 67 && i3 == 84 && i5 == 79 && i6 == 67) {
                mi2Var = f(sr4Var, i7, i, z, i2, ji2Var);
            } else if (i4 == 77 && i3 == 76 && i5 == 76 && i6 == 84) {
                mi2Var = j(sr4Var, i7);
            } else {
                byte[] bArr = new byte[i7];
                sr4Var.k(0, i7, bArr);
                mi2Var = new lw(t(i, i4, i3, i5, i6), bArr);
            }
        } catch (Exception | OutOfMemoryError e) {
            th = e;
            mi2Var = null;
        } catch (Throwable th2) {
            sr4Var.N(i9);
            throw th2;
        }
        sr4Var.N(i9);
        if (mi2Var == null) {
            ak7.g("Id3Decoder", "Failed to decode frame: id=" + t(i, i4, i3, i5, i6) + ", frameSize=" + i7, th);
        }
        return mi2Var;
    }

    public static z52 i(sr4 sr4Var, int i) {
        int A = sr4Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        sr4Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = ev3.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        return new z52(n, i2 <= r2 ? et6.b : Arrays.copyOfRange(bArr, r2, i2), l, l2);
    }

    public static rv3 j(sr4 sr4Var, int i) {
        int H = sr4Var.H();
        int D = sr4Var.D();
        int D2 = sr4Var.D();
        int A = sr4Var.A();
        int A2 = sr4Var.A();
        cb0 cb0Var = new cb0();
        cb0Var.k(sr4Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = cb0Var.f(A);
            int f2 = cb0Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new rv3(H, D, iArr, iArr2, D2);
    }

    public static r05 k(sr4 sr4Var, int i) {
        byte[] bArr = new byte[i];
        sr4Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        return new r05(str, i <= i2 ? et6.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static ie6 m(int i, sr4 sr4Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = sr4Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        sr4Var.k(0, i2, bArr);
        return new ie6(str, null, n(A, 0, bArr));
    }

    public static gb5 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return sj2.u("");
        }
        pj2 p = sj2.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        gb5 f = p.f();
        return f.isEmpty() ? sj2.u("") : f;
    }

    public static ie6 o(sr4 sr4Var, int i) {
        if (i < 1) {
            return null;
        }
        int A = sr4Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        sr4Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new ie6("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static ms6 p(int i, sr4 sr4Var, String str) {
        byte[] bArr = new byte[i];
        sr4Var.k(0, i, bArr);
        return new ms6(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static ms6 q(sr4 sr4Var, int i) {
        if (i < 1) {
            return null;
        }
        int A = sr4Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        sr4Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new ms6("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int r(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String t(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int u(int i, int i2, byte[] bArr) {
        int v = v(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return v;
        }
        while (v < bArr.length - 1) {
            if ((v - i) % 2 == 0 && bArr[v + 1] == 0) {
                return v;
            }
            v = v(v + 1, bArr);
        }
        return bArr.length;
    }

    public static int v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int w(sr4 sr4Var, int i) {
        byte[] bArr = sr4Var.a;
        int i2 = sr4Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:

        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007a, code lost:

        if ((r10 & org.telegram.tgnet.ConnectionsManager.RequestFlagNeedQuickAck) == 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x0039, B:22:0x0041, B:27:0x0063, B:30:0x006a, B:34:0x0082, B:35:0x0084, B:37:0x0089, B:41:0x0097, B:47:0x0071, B:50:0x0078, B:54:0x0020), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092 A[ADDED_TO_REGION, EDGE_INSN: B:43:0x0092->B:24:0x0092 BREAK  A[LOOP:0: B:2:0x0006->B:41:0x0097], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(sr4 sr4Var, int i, int i2, boolean z) {
        int D;
        long D2;
        int i3;
        int i4;
        int i5 = sr4Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (sr4Var.a() >= i2) {
                    if (i >= 3) {
                        D = sr4Var.m();
                        D2 = sr4Var.C();
                        i3 = sr4Var.H();
                    } else {
                        D = sr4Var.D();
                        D2 = sr4Var.D();
                        i3 = 0;
                    }
                    if (D == 0 && D2 == 0 && i3 == 0) {
                        break;
                    }
                    if (i == 4 && !z) {
                        if ((8421504 & D2) != 0) {
                            break;
                        }
                        D2 = (((D2 >> 24) & 255) << 21) | (D2 & 255) | (((D2 >> 8) & 255) << 7) | (((D2 >> 16) & 255) << 14);
                    }
                    if (i == 4) {
                        i4 = (i3 & 64) != 0 ? 1 : 0;
                        if ((i3 & 1) != 0) {
                            if (z2) {
                                i4 += 4;
                            }
                            if (D2 < i4 || sr4Var.a() < D2) {
                                break;
                                break;
                            }
                            sr4Var.O((int) D2);
                        }
                        z2 = false;
                        if (z2) {
                        }
                        if (D2 < i4) {
                            break;
                        }
                        sr4Var.O((int) D2);
                    } else {
                        if (i == 3) {
                            i4 = (i3 & 32) != 0 ? 1 : 0;
                        } else {
                            i4 = 0;
                            z2 = false;
                        }
                        if (z2) {
                        }
                        if (D2 < i4) {
                        }
                    }
                } else {
                    break;
                }
            } finally {
                sr4Var.N(i5);
            }
        }
        return false;
    }

    @Override // v09
    public final tu3 b(vu3 vu3Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tu3 c(int i, byte[] bArr) {
        ki2 ki2Var;
        ArrayList arrayList = new ArrayList();
        sr4 sr4Var = new sr4(bArr, i);
        boolean z = false;
        if (sr4Var.a() < 10) {
            ak7.f("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int D = sr4Var.D();
            if (D != 4801587) {
                ak7.f("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(D))));
            } else {
                int A = sr4Var.A();
                if (A >= 2 && A <= 4) {
                    sr4Var.O(1);
                    int A2 = sr4Var.A();
                    int z2 = sr4Var.z();
                    if (A == 2) {
                        if ((A2 & 64) != 0) {
                            ak7.f("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                    } else if (A == 3) {
                        if ((A2 & 64) != 0) {
                            int m = sr4Var.m();
                            sr4Var.O(m);
                            z2 -= m + 4;
                        }
                    } else if (A == 4) {
                        if ((A2 & 64) != 0) {
                            int z3 = sr4Var.z();
                            sr4Var.O(z3 - 4);
                            z2 -= z3;
                        }
                        if ((A2 & 16) != 0) {
                            z2 -= 10;
                        }
                    }
                    ki2Var = new ki2(A, z2, A < 4 && (A2 & ConnectionsManager.RequestFlagNeedQuickAck) != 0);
                    if (ki2Var != null) {
                        return null;
                    }
                    short s = ki2Var.a;
                    int i2 = sr4Var.b;
                    int i3 = s == 2 ? 6 : 10;
                    int i4 = ki2Var.c;
                    if (ki2Var.b) {
                        i4 = w(sr4Var, i4);
                    }
                    sr4Var.M(i2 + i4);
                    if (!x(sr4Var, s, i3, false)) {
                        if (s != 4 || !x(sr4Var, 4, i3, true)) {
                            yz4.t(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                            return null;
                        }
                        z = true;
                    }
                    while (sr4Var.a() >= i3) {
                        mi2 h = h(s, sr4Var, z, i3, this.a);
                        if (h != null) {
                            arrayList.add(h);
                        }
                    }
                    return new tu3(arrayList);
                }
                yz4.t(A, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
            }
        }
        ki2Var = null;
        if (ki2Var != null) {
        }
    }
}
