package org.telegram.ui.Opexgram;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.Collections;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.ConnectionsManager;

public final class f73 implements xs1 {
    public static final byte[] r0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public b73 A;
    public e73 B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final xb1 a;
    public int[] a0;
    public final mt6 b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final ua6 h;
    public int h0;
    public final sr4 i;
    public int i0;
    public final sr4 j;
    public int j0;
    public final sr4 k;
    public boolean k0;
    public final sr4 l;
    public boolean l0;
    public final sr4 m;
    public boolean m0;
    public final sr4 n;
    public short n0;
    public final sr4 o;
    public byte o0;
    public final sr4 p;
    public boolean p0;
    public final sr4 q;
    public zs1 q0;
    public final sr4 r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = et6.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        xu0.t(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        xu0.t(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = Collections.unmodifiableMap(hashMap);
    }

    public f73(ua6 ua6Var, int i) {
        xb1 xb1Var = new xb1();
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = xb1Var;
        xb1Var.d = new zd7(this);
        this.h = ua6Var;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = true;
        this.b = new mt6();
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new sr4(4);
        this.l = new sr4(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new sr4(4);
        this.i = new sr4(ok7.a);
        this.j = new sr4(4);
        this.n = new sr4();
        this.o = new sr4();
        this.p = new sr4(8);
        this.q = new sr4();
        this.r = new sr4();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] d(long j, long j2, String str) {
        wy8.g(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = et6.a;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    public final void a(int i) {
        try {
        if (this.G) {
            return;
        }
        throw wr4.a("Element " + i + " must be in a Cues", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void b(int i) {
        try {
        if (this.B != null) {
            return;
        }
        throw wr4.a("Element " + i + " must be in a TrackEntry", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(e73 e73Var, long j, int i, int i2, int i3) {
        byte[] d;
        int i4;
        int i5;
        wn6 wn6Var = e73Var.W;
        if (wn6Var != null) {
            wn6Var.b(e73Var.d0, j, i, i2, i3, e73Var.l);
        } else {
            if ("S_TEXT/UTF8".equals(e73Var.c) || "S_TEXT/ASS".equals(e73Var.c) || "S_TEXT/SSA".equals(e73Var.c) || "S_TEXT/WEBVTT".equals(e73Var.c)) {
                if (this.Z > 1) {
                    ak7.f("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.X;
                    if (j2 == -9223372036854775807L) {
                        ak7.f("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = e73Var.c;
                        sr4 sr4Var = this.o;
                        byte[] bArr = sr4Var.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                d = d(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                d = d(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                d = d(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                eu4.f();
                                return;
                        }
                        System.arraycopy(d, 0, bArr, i4, d.length);
                        int i6 = sr4Var.b;
                        while (true) {
                            if (i6 < sr4Var.c) {
                                if (sr4Var.a[i6] == 0) {
                                    sr4Var.M(i6);
                                    break;
                                } else {
                                    i6++;
                                }
                            } else {
                                break;
                            }
                        }
                        e73Var.d0.sampleData(sr4Var, sr4Var.c);
                        i5 = i2 + sr4Var.c;
                        if ((i & 268435456) != 0) {
                            int i7 = this.Z;
                            sr4 sr4Var2 = this.r;
                            if (i7 > 1) {
                                sr4Var2.K(0);
                            } else {
                                int i8 = sr4Var2.c;
                                e73Var.d0.sampleData(sr4Var2, i8, 2);
                                i5 += i8;
                            }
                        }
                        e73Var.d0.sampleMetadata(j, i, i5, i3, e73Var.l);
                    }
                }
            }
            i5 = i2;
            if ((i & 268435456) != 0) {
            }
            e73Var.d0.sampleMetadata(j, i, i5, i3, e73Var.l);
        }
        this.U = true;
    }

    public final b73 e(int i) {
        try {
        b73 b73Var = this.A;
        if (b73Var != null) {
            return b73Var;
        }
        throw wr4.a("Element " + i + " must be in an EditionEntry", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void f() {
        if (!this.z) {
            return;
        }
        if (this.P != -1 && !this.S) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                zs1 zs1Var = this.q0;
                zs1Var.getClass();
                zs1Var.endTracks();
                this.z = false;
                return;
            }
            if (((e73) sparseArray.valueAt(i)).X) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void g() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        zs1 zs1Var = this.q0;
        zs1Var.getClass();
        zs1Var.seekMap(new ks(this.x));
        this.C = true;
    }

    @Override // xs1
    public final List getSniffFailureDetails() {
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    public final void h(ys1 ys1Var, int i) {
        try {
        sr4 sr4Var = this.k;
        if (sr4Var.c >= i) {
            return;
        }
        byte[] bArr = sr4Var.a;
        if (bArr.length < i) {
            sr4Var.c(Math.max(bArr.length << 1, i));
        }
        byte[] bArr2 = sr4Var.a;
        int i2 = sr4Var.c;
        ys1Var.readFully(bArr2, i2, i - i2);
        sr4Var.M(i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void i() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.K(0);
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        if (this.g) {
            zs1Var = new ax1(zs1Var, this.h);
        }
        this.q0 = zs1Var;
    }

    public final long j(long j) {
        try {
        long j2 = this.v;
        if (j2 == -9223372036854775807L) {
            throw wr4.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = et6.a;
        return et6.b0(j, j2, 1000L, RoundingMode.DOWN);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(e73 e73Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        int r29;
        boolean z2;
        tu3 a;
        boolean z3;
        long j6 = 0;
        int i = 1;
        boolean z4 = false;
        if (!e73Var.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    b73 b73Var = (b73) longSparseArray.valueAt(i2);
                    long j7 = b73Var.e;
                    if (j7 == 0 || j7 == e73Var.e) {
                        long j8 = b73Var.b;
                        String str = et6.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = b73Var.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new xd0(j9, j10, b73Var.d, b73Var.f != null ? new cr2(b73Var.g, b73Var.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    t02 t02Var = e73Var.e0;
                    t02Var.getClass();
                    s02 a2 = t02Var.a();
                    tu3 tu3Var = e73Var.e0.m;
                    a2.l = tu3Var != null ? tu3Var.a((su3[]) arrayList.toArray(new vd0[0])) : new tu3(arrayList);
                    e73Var.e0 = new t02(a2);
                    e73Var.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (e73Var.f != 2) {
            return;
        }
        List list = (List) this.F.get(e73Var.d);
        if (e73Var.Z || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            j = -9223372036854775807L;
            z3 = false;
        } else {
            int min = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (i3 >= min) {
                    z = z4;
                    break;
                }
                long j14 = j6;
                c73 c73Var = (c73) list.get(i3);
                boolean z5 = z4;
                long j15 = j11;
                long j16 = c73Var.a;
                z = z5;
                int i5 = i;
                long j17 = c73Var.c;
                long j18 = j12;
                long j19 = c73Var.b;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    c73 c73Var2 = (c73) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (c73Var2.b + c73Var2.c) - (j19 + j17);
                    j5 = c73Var2.a - j16;
                } else {
                    j3 = j13;
                    j4 = (j18 + j3) - (j19 + j17);
                    j5 = j15 - j16;
                }
                if (j5 > j14) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i4 = i3;
                        d = d2;
                    }
                }
                i3++;
                z4 = z;
                j6 = j14;
                j11 = j15;
                j12 = j18;
                j13 = j3;
                i = 1;
            }
            z3 = z;
            if (i4 != -1) {
                j2 = ((c73) list.get(i4)).a;
                r29 = z ? 1 : 0;
                if (j2 == j) {
                    t02 t02Var2 = e73Var.e0;
                    t02Var2.getClass();
                    tu3 tu3Var2 = t02Var2.m;
                    zf6 zf6Var = new zf6(j2);
                    if (tu3Var2 == null) {
                        z2 = true;
                        su3[] su3VarArr = new su3[1];
                        su3VarArr[r29] = zf6Var;
                        a = new tu3(su3VarArr);
                    } else {
                        z2 = true;
                        su3[] su3VarArr2 = new su3[1];
                        su3VarArr2[r29] = zf6Var;
                        a = tu3Var2.a(su3VarArr2);
                    }
                    s02 a3 = e73Var.e0.a();
                    a3.l = a;
                    e73Var.e0 = new t02(a3);
                    e73Var.Z = z2;
                    return;
                }
                return;
            }
        }
        j2 = j;
        r29 = z3 ? 1 : 0;
        if (j2 == j) {
        }
    }

    /* JADX WARN: Type inference failed for: r6v64, types: [int, short] */
    public final int l(ys1 ys1Var, e73 e73Var, int i, boolean z) {
        try {
        int sampleData;
        int sampleData2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(e73Var.c)) {
            m(ys1Var, r0, i);
            int i3 = this.i0;
            i();
            return i3;
        }
        if ("S_TEXT/ASS".equals(e73Var.c) || "S_TEXT/SSA".equals(e73Var.c)) {
            m(ys1Var, t0, i);
            int i4 = this.i0;
            i();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(e73Var.c)) {
            m(ys1Var, u0, i);
            int i5 = this.i0;
            i();
            return i5;
        }
        if (e73Var.X) {
            e73Var.e0.getClass();
            t02 h = fj7.h(ys1Var, i, e73Var.e0);
            e73Var.e0 = h;
            e73Var.d0.format(h);
            e73Var.X = false;
            f();
        }
        fm6 fm6Var = e73Var.d0;
        boolean z2 = this.k0;
        sr4 sr4Var = this.n;
        int i6 = 2;
        if (!z2) {
            boolean z3 = e73Var.j;
            sr4 sr4Var2 = this.k;
            if (z3) {
                this.d0 &= -1073741825;
                boolean z4 = this.l0;
                int i7 = ConnectionsManager.RequestFlagNeedQuickAck;
                if (!z4) {
                    ys1Var.readFully(sr4Var2.a, 0, 1);
                    this.h0++;
                    byte b = sr4Var2.a[0];
                    if ((b & 128) == 128) {
                        throw wr4.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) == 1) {
                    boolean z5 = (b2 & 2) == 2;
                    this.d0 |= 1073741824;
                    if (!this.p0) {
                        sr4 sr4Var3 = this.p;
                        ys1Var.readFully(sr4Var3.a, 0, 8);
                        this.h0 += 8;
                        this.p0 = true;
                        byte[] bArr = sr4Var2.a;
                        if (!z5) {
                            i7 = 0;
                        }
                        bArr[0] = (byte) (i7 | 8);
                        sr4Var2.N(0);
                        fm6Var.sampleData(sr4Var2, 1, 1);
                        this.i0++;
                        sr4Var3.N(0);
                        fm6Var.sampleData(sr4Var3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z5) {
                        if (!this.m0) {
                            ys1Var.readFully(sr4Var2.a, 0, 1);
                            this.h0++;
                            sr4Var2.N(0);
                            this.n0 = (short) (sr4Var2.A());
                            this.m0 = true;
                        }
                        int i8 = this.n0 << 2;
                        sr4Var2.K(i8);
                        ys1Var.readFully(sr4Var2.a, 0, i8);
                        this.h0 += i8;
                        short s2 = (short) ((this.n0 / 2) + 1);
                        int i9 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.s;
                        if (byteBuffer == null || byteBuffer.capacity() < i9) {
                            this.s = ByteBuffer.allocate(i9);
                        }
                        this.s.position(0);
                        this.s.putShort(s2);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            s = this.n0;
                            if (i10 >= s) {
                                break;
                            }
                            int E = sr4Var2.E();
                            int i12 = i10 % 2;
                            int i13 = i6;
                            ByteBuffer byteBuffer2 = this.s;
                            int i14 = E - i11;
                            if (i12 == 0) {
                                byteBuffer2.putShort((short) i14);
                            } else {
                                byteBuffer2.putInt(i14);
                            }
                            i10++;
                            i11 = E;
                            i6 = i13;
                        }
                        i2 = i6;
                        int i15 = (i - this.h0) - i11;
                        int i16 = s % 2;
                        ByteBuffer byteBuffer3 = this.s;
                        if (i16 == 1) {
                            byteBuffer3.putInt(i15);
                        } else {
                            byteBuffer3.putShort((short) i15);
                            this.s.putInt(0);
                        }
                        byte[] array = this.s.array();
                        sr4 sr4Var4 = this.q;
                        sr4Var4.L(i9, array);
                        fm6Var.sampleData(sr4Var4, i9, 1);
                        this.i0 += i9;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr2 = e73Var.k;
                if (bArr2 != null) {
                    sr4Var.L(bArr2.length, bArr2);
                }
            }
            if ("A_OPUS".equals(e73Var.c) ? z : e73Var.h > 0) {
                this.d0 |= 268435456;
                this.r.K(0);
                int i17 = (sr4Var.c + i) - this.h0;
                sr4Var2.K(4);
                byte[] bArr3 = sr4Var2.a;
                bArr3[0] = (byte) ((i17 >> 24) & 255);
                bArr3[1] = (byte) ((i17 >> 16) & 255);
                bArr3[i2] = (byte) ((i17 >> 8) & 255);
                bArr3[3] = (byte) (i17 & 255);
                fm6Var.sampleData(sr4Var2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i18 = i + sr4Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(e73Var.c) && !"V_MPEGH/ISO/HEVC".equals(e73Var.c)) {
            if (e73Var.W != null) {
                wy8.p(sr4Var.c == 0);
                e73Var.W.c(ys1Var);
            }
            while (true) {
                int i19 = this.h0;
                if (i19 >= i18) {
                    break;
                }
                int i20 = i18 - i19;
                int a = sr4Var.a();
                if (a > 0) {
                    sampleData2 = Math.min(i20, a);
                    fm6Var.sampleData(sr4Var, sampleData2);
                } else {
                    sampleData2 = fm6Var.sampleData((j81) ys1Var, i20, false);
                }
                this.h0 += sampleData2;
                this.i0 += sampleData2;
            }
        } else {
            sr4 sr4Var5 = this.j;
            byte[] bArr4 = sr4Var5.a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i21 = e73Var.f0;
            int i22 = 4 - i21;
            while (this.h0 < i18) {
                int i23 = this.j0;
                if (i23 == 0) {
                    int min = Math.min(i21, sr4Var.a());
                    ys1Var.readFully(bArr4, i22 + min, i21 - min);
                    if (min > 0) {
                        sr4Var.k(i22, min, bArr4);
                    }
                    this.h0 += i21;
                    sr4Var5.N(0);
                    this.j0 = sr4Var5.E();
                    sr4 sr4Var6 = this.i;
                    sr4Var6.N(0);
                    fm6Var.sampleData(sr4Var6, 4);
                    this.i0 += 4;
                } else {
                    int a2 = sr4Var.a();
                    if (a2 > 0) {
                        sampleData = Math.min(i23, a2);
                        fm6Var.sampleData(sr4Var, sampleData);
                    } else {
                        sampleData = fm6Var.sampleData((j81) ys1Var, i23, false);
                    }
                    this.h0 += sampleData;
                    this.i0 += sampleData;
                    this.j0 -= sampleData;
                }
            }
        }
        if ("A_VORBIS".equals(e73Var.c)) {
            sr4 sr4Var7 = this.l;
            sr4Var7.N(0);
            fm6Var.sampleData(sr4Var7, 4);
            this.i0 += 4;
        }
        int i24 = this.i0;
        i();
        return i24;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void m(ys1 ys1Var, byte[] bArr, int i) {
        try {
        int length = bArr.length + i;
        sr4 sr4Var = this.o;
        byte[] bArr2 = sr4Var.a;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            sr4Var.getClass();
            sr4Var.L(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        ys1Var.readFully(sr4Var.a, bArr.length, i);
        sr4Var.N(0);
        sr4Var.M(length);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        int i = 0;
        this.U = false;
        boolean z = true;
        while (z) {
            if (this.U) {
                return 0;
            }
            z = this.a.a(ys1Var);
            if (z) {
                long position = ys1Var.getPosition();
                if (this.Q) {
                    this.R = position;
                    zy4Var.a = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j = this.R;
                    if (j != -1) {
                        zy4Var.a = j;
                        this.R = -1L;
                        return 1;
                    }
                }
                long position2 = ys1Var.getPosition();
                if (this.M) {
                    this.O = position2;
                    zy4Var.a = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j2 = this.O;
                    if (j2 != -1) {
                        zy4Var.a = j2;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return -1;
            }
            e73 e73Var = (e73) sparseArray.valueAt(i);
            e73Var.d0.getClass();
            wn6 wn6Var = e73Var.W;
            if (wn6Var != null) {
                wn6Var.a(e73Var.d0, e73Var.l);
            }
            i++;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        xb1 xb1Var = this.a;
        xb1Var.e = (byte) 0;
        xb1Var.b.clear();
        mt6 mt6Var = xb1Var.c;
        mt6Var.b = false;
        mt6Var.a = 0;
        mt6 mt6Var2 = this.b;
        mt6Var2.b = false;
        mt6Var2.a = 0;
        i();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            wn6 wn6Var = ((e73) sparseArray.valueAt(i)).W;
            if (wn6Var != null) {
                wn6Var.b = false;
                wn6Var.c = 0;
            }
            i++;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        i8 i8Var = new i8((byte) 11);
        sr4 sr4Var = (sr4) i8Var.c;
        long length = ys1Var.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i = (int) j;
        ys1Var.a(0, 4, sr4Var.a);
        long C = sr4Var.C();
        i8Var.b = 4;
        while (true) {
            if (C != 440786851) {
                int i2 = i8Var.b + 1;
                i8Var.b = i2;
                if (i2 == i) {
                    break;
                }
                ys1Var.a(0, 1, sr4Var.a);
                C = ((C << 8) & (-256)) | (sr4Var.a[0] & 255);
            } else {
                long q = i8Var.q(ys1Var);
                long j2 = i8Var.b;
                if (q != Long.MIN_VALUE && (length == -1 || j2 + q < length)) {
                    while (true) {
                        long j3 = i8Var.b;
                        long j4 = j2 + q;
                        if (j3 < j4) {
                            if (i8Var.q(ys1Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long q2 = i8Var.q(ys1Var);
                            if (q2 < 0 || q2 > 2147483647L) {
                                break;
                            }
                            if (q2 != 0) {
                                int i3 = (int) q2;
                                ys1Var.h(i3);
                                i8Var.b += i3;
                            }
                        } else if (j3 == j4) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
    }
}
