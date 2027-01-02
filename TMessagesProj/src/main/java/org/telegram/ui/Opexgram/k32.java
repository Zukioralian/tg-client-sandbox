package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.util.SparseArray;
import androidx.car.app.hardware.info.EnergyProfile;
import java.util.Collections;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class k32 implements xs1 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final t02 Q;
    public long A;
    public long B;
    public j32 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public zs1 I;
    public fm6[] J;
    public fm6[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final ua6 a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final sr4 i;
    public final qg6 j;
    public final gf o;
    public final by4 p;
    public final dt0 q;
    public gb5 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public sr4 w;
    public long x;
    public int y;
    public long z;
    public final ni3 k = new ni3((byte) 29);
    public final sr4 l = new sr4(16);
    public final sr4 e = new sr4(ok7.a);
    public final sr4 f = new sr4(6);
    public final sr4 g = new sr4();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        s02 s02Var = new s02();
        s02Var.s = ev3.n("application/x-emsg");
        Q = new t02(s02Var);
    }

    public k32(ua6 ua6Var, int i, qg6 qg6Var, List list, by4 by4Var) {
        this.a = ua6Var;
        this.b = i;
        this.j = qg6Var;
        this.c = Collections.unmodifiableList(list);
        this.p = by4Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new sr4(bArr);
        qj2 qj2Var = sj2.b;
        this.r = gb5.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = zs1.o;
        this.J = new fm6[0];
        this.K = new fm6[0];
        this.o = new gf(new rr1(this, (byte) 13));
        this.q = new dt0((byte) 0);
        this.N = -1L;
        this.O = -1L;
    }

    public static int a(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | ConnectionsManager.RequestFlagNeedQuickAck : i2;
    }

    public static bl1 c(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            bx3 bx3Var = (bx3) arrayList.get(i);
            if (bx3Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bx3Var.c.a;
                l55 b = lz8.b(bArr);
                UUID uuid = b == null ? null : (UUID) b.c;
                if (uuid == null) {
                    ak7.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new al1(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new bl1(null, false, (al1[]) arrayList2.toArray(new al1[0]));
    }

    public static void e(sr4 sr4Var, int i, am6 am6Var) {
        try {
        sr4Var.N(i + 8);
        int m = sr4Var.m();
        byte[] bArr = z30.a;
        if ((m & 1) != 0) {
            throw wr4.d("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (m & 2) != 0;
        int E = sr4Var.E();
        if (E == 0) {
            Arrays.fill(am6Var.l, 0, am6Var.e, false);
            return;
        }
        int i2 = am6Var.e;
        sr4 sr4Var2 = am6Var.n;
        if (E != i2) {
            StringBuilder r = rq5.r(E, "Senc sample count ", " is different from fragment sample count");
            r.append(am6Var.e);
            throw wr4.a(r.toString(), null);
        }
        Arrays.fill(am6Var.l, 0, E, z);
        sr4Var2.K(sr4Var.a());
        am6Var.k = true;
        am6Var.o = true;
        sr4Var.k(0, sr4Var2.c, sr4Var2.a);
        sr4Var2.N(0);
        am6Var.o = false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static Pair f(long j, sr4 sr4Var) {
        try {
        long G;
        long G2;
        sr4 sr4Var2 = sr4Var;
        sr4Var2.N(8);
        int e = z30.e(sr4Var2.m());
        sr4Var2.O(4);
        long C = sr4Var2.C();
        if (e == 0) {
            G = sr4Var2.C();
            G2 = sr4Var2.C();
        } else {
            G = sr4Var2.G();
            G2 = sr4Var2.G();
        }
        long j2 = G2 + j;
        String str = et6.a;
        long b0 = et6.b0(G, 1000000L, C, RoundingMode.DOWN);
        sr4Var2.O(2);
        int H = sr4Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = sr4Var2.m();
            if ((Integer.MIN_VALUE & m) != 0) {
                throw wr4.a("Unhandled indirect reference", null);
            }
            long C2 = sr4Var2.C();
            iArr[i] = m & ConnectionsManager.DEFAULT_DATACENTER_ID;
            jArr[i] = j3;
            jArr3[i] = j4;
            G += C2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long b02 = et6.b0(G, 1000000L, C, RoundingMode.DOWN);
            jArr4[i] = b02 - jArr5[i];
            sr4Var2.O(4);
            j3 += iArr[i];
            i++;
            H = H;
            sr4Var2 = sr4Var;
            j4 = b02;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(b0), new ct0(iArr, jArr, jArr2, jArr3));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void b() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void d(lm5 lm5Var, zy4 zy4Var) {
        this.I.seekMap(lm5Var);
        this.L = true;
        zy4Var.a = this.O;
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:440:0x0804, code lost:

        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0807, code lost:

        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        try {
        tu3 tu3Var;
        int i;
        tu3 tu3Var2;
        ArrayList arrayList;
        int i2;
        od1 od1Var;
        int i3;
        ArrayList arrayList2;
        od1 od1Var2;
        ArrayList arrayList3;
        int i4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList6;
        byte[] bArr;
        int i9;
        boolean z;
        int i10;
        int i11;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i12;
        int i13;
        int i14;
        boolean z2;
        boolean z3;
        int i15;
        od1 od1Var3;
        int i16;
        int i17;
        int i18;
        int i19 = 0;
        while (true) {
            ArrayDeque arrayDeque = this.m;
            if (arrayDeque.isEmpty() || ((ax3) arrayDeque.peek()).c != j) {
                break;
            }
            ax3 ax3Var = (ax3) arrayDeque.pop();
            int i20 = ax3Var.b;
            ArrayList arrayList9 = ax3Var.e;
            ArrayList arrayList10 = ax3Var.d;
            int i21 = 12;
            SparseArray sparseArray = this.d;
            int i22 = this.b;
            if (i20 == 1836019574) {
                bl1 c = c(arrayList10);
                ax3 d = ax3Var.d(1836475768);
                d.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList11 = d.d;
                int size = arrayList11.size();
                long j2 = -9223372036854775807L;
                int i23 = 0;
                while (i23 < size) {
                    bx3 bx3Var = (bx3) arrayList11.get(i23);
                    int i24 = bx3Var.b;
                    sr4 sr4Var = bx3Var.c;
                    if (i24 == 1953654136) {
                        sr4Var.N(i21);
                        arrayList3 = arrayList11;
                        Pair create = Pair.create(Integer.valueOf(sr4Var.m()), new od1(sr4Var.m() - 1, sr4Var.m(), sr4Var.m(), sr4Var.m()));
                        sparseArray2.put(((Integer) create.first).intValue(), (od1) create.second);
                    } else {
                        arrayList3 = arrayList11;
                        if (i24 == 1835362404) {
                            sr4Var.N(8);
                            j2 = z30.e(sr4Var.m()) == 0 ? sr4Var.C() : sr4Var.G();
                        }
                    }
                    i23++;
                    arrayList11 = arrayList3;
                    i21 = 12;
                }
                ax3 d2 = ax3Var.d(1835365473);
                tu3 f = d2 != null ? z30.f(d2) : null;
                r52 r52Var = new r52();
                bx3 e = ax3Var.e(1969517665);
                if (e != null) {
                    tu3 k = z30.k(e, (i22 & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0);
                    r52Var.b(k);
                    tu3Var = k;
                } else {
                    tu3Var = null;
                }
                bx3 e2 = ax3Var.e(1836476516);
                e2.getClass();
                tu3 tu3Var3 = new tu3(z30.g(e2.c));
                ArrayList j3 = z30.j(ax3Var, r52Var, j2, c, (i22 & 16) != 0, false, new g32(this, (byte) 0), false);
                int size2 = j3.size();
                if (sparseArray.size() == 0) {
                    String a = hw8.a(j3);
                    int i25 = 0;
                    while (i25 < size2) {
                        gm6 gm6Var = (gm6) j3.get(i25);
                        xl6 xl6Var = gm6Var.a;
                        boolean z4 = xl6Var.m;
                        int i26 = xl6Var.a;
                        t02 t02Var = xl6Var.g;
                        int i27 = size2;
                        String str = a;
                        long j4 = xl6Var.e;
                        int i28 = xl6Var.b;
                        if (z4) {
                            fm6 track = this.I.track(i25, i28);
                            track.durationUs(j4);
                            i = i25;
                            s02 a2 = t02Var.a();
                            tu3Var2 = tu3Var3;
                            a2.r = ev3.n(str);
                            if (i28 == 1) {
                                int i29 = r52Var.a;
                                i2 = i27;
                                arrayList = j3;
                                if (i29 != -1 && (i3 = r52Var.b) != -1) {
                                    a2.Q = i29;
                                    a2.R = i3;
                                }
                            } else {
                                arrayList = j3;
                                i2 = i27;
                            }
                            dw8.f(i28, f, a2, t02Var.m, tu3Var, tu3Var2);
                            if (sparseArray2.size() == 1) {
                                od1Var = (od1) sparseArray2.valueAt(0);
                            } else {
                                od1Var = (od1) sparseArray2.get(i26);
                                od1Var.getClass();
                            }
                            sparseArray.put(i26, new j32(track, gm6Var, od1Var, new t02(a2)));
                            this.A = Math.max(this.A, j4);
                        } else {
                            arrayList = j3;
                            i = i25;
                            tu3Var2 = tu3Var3;
                            i2 = i27;
                        }
                        i25 = i + 1;
                        a = str;
                        tu3Var3 = tu3Var2;
                        size2 = i2;
                        j3 = arrayList;
                    }
                    this.I.endTracks();
                } else {
                    ArrayList arrayList12 = j3;
                    int i30 = 0;
                    int i31 = 0;
                    while (true) {
                        arrayList2 = arrayList12;
                        if (i30 >= size2) {
                            break;
                        }
                        if (((gm6) arrayList2.get(i30)).a.m) {
                            i31++;
                        }
                        i30++;
                        arrayList12 = arrayList2;
                    }
                    wy8.p(sparseArray.size() == i31);
                    for (int i32 = 0; i32 < size2; i32++) {
                        gm6 gm6Var2 = (gm6) arrayList2.get(i32);
                        xl6 xl6Var2 = gm6Var2.a;
                        boolean z5 = xl6Var2.m;
                        int i33 = xl6Var2.a;
                        if (z5) {
                            j32 j32Var = (j32) sparseArray.get(i33);
                            if (sparseArray2.size() == 1) {
                                od1Var2 = (od1) sparseArray2.valueAt(0);
                            } else {
                                od1Var2 = (od1) sparseArray2.get(i33);
                                od1Var2.getClass();
                            }
                            j32Var.d = gm6Var2;
                            j32Var.e = od1Var2;
                            if (j32Var.l == null) {
                                j32Var.a.format(j32Var.m);
                            }
                            j32Var.e();
                        }
                    }
                }
            } else if (i20 == 1836019558) {
                int size3 = arrayList9.size();
                int i34 = 0;
                while (i34 < size3) {
                    ax3 ax3Var2 = (ax3) arrayList9.get(i34);
                    if (ax3Var2.b == 1953653094) {
                        bx3 e3 = ax3Var2.e(1952868452);
                        ArrayList arrayList13 = ax3Var2.d;
                        e3.getClass();
                        sr4 sr4Var2 = e3.c;
                        sr4Var2.N(8);
                        int m = sr4Var2.m();
                        byte[] bArr2 = z30.a;
                        j32 j32Var2 = (j32) sparseArray.get(sr4Var2.m());
                        if (j32Var2 == null) {
                            i4 = size3;
                            j32Var2 = null;
                        } else {
                            am6 am6Var = j32Var2.b;
                            if ((m & 1) != 0) {
                                long G = sr4Var2.G();
                                am6Var.b = G;
                                am6Var.c = G;
                            }
                            od1 od1Var4 = j32Var2.e;
                            int m2 = (m & 2) != 0 ? sr4Var2.m() - 1 : od1Var4.a;
                            int m3 = (m & 8) != 0 ? sr4Var2.m() : od1Var4.b;
                            if ((m & 16) != 0) {
                                i4 = size3;
                                i7 = sr4Var2.m();
                            } else {
                                i4 = size3;
                                i7 = od1Var4.c;
                            }
                            am6Var.a = new od1(m2, m3, i7, (m & 32) != 0 ? sr4Var2.m() : od1Var4.d);
                        }
                        if (j32Var2 != null) {
                            am6 am6Var2 = j32Var2.b;
                            long j5 = am6Var2.p;
                            boolean z6 = am6Var2.q;
                            j32Var2.e();
                            j32Var2.n = true;
                            bx3 e4 = ax3Var2.e(1952867444);
                            if (e4 == null || (i22 & 2) != 0) {
                                am6Var2.p = j5;
                                am6Var2.q = z6;
                            } else {
                                sr4 sr4Var3 = e4.c;
                                sr4Var3.N(8);
                                am6Var2.p = z30.e(sr4Var3.m()) == 1 ? sr4Var3.G() : sr4Var3.C();
                                am6Var2.q = true;
                            }
                            int size4 = arrayList13.size();
                            int i35 = 0;
                            int i36 = 0;
                            int i37 = 0;
                            while (true) {
                                i8 = 1953658222;
                                if (i35 >= size4) {
                                    break;
                                }
                                bx3 bx3Var2 = (bx3) arrayList13.get(i35);
                                ArrayList arrayList14 = arrayList9;
                                if (bx3Var2.b == 1953658222) {
                                    sr4 sr4Var4 = bx3Var2.c;
                                    sr4Var4.N(12);
                                    int E = sr4Var4.E();
                                    if (E > 0) {
                                        i37 += E;
                                        i36++;
                                    }
                                }
                                i35++;
                                arrayList9 = arrayList14;
                            }
                            arrayList4 = arrayList9;
                            j32Var2.h = 0;
                            j32Var2.g = 0;
                            j32Var2.f = 0;
                            am6Var2.d = i36;
                            am6Var2.e = i37;
                            if (am6Var2.g.length < i36) {
                                am6Var2.f = new long[i36];
                                am6Var2.g = new int[i36];
                            }
                            if (am6Var2.h.length < i37) {
                                int i38 = (i37 * 125) / 100;
                                am6Var2.h = new int[i38];
                                am6Var2.i = new long[i38];
                                am6Var2.j = new boolean[i38];
                                am6Var2.l = new boolean[i38];
                            }
                            int i39 = 0;
                            int i40 = 0;
                            int i41 = 0;
                            while (true) {
                                long j6 = 0;
                                if (i39 < size4) {
                                    bx3 bx3Var3 = (bx3) arrayList13.get(i39);
                                    if (bx3Var3.b == i8) {
                                        int i42 = i40 + 1;
                                        sr4 sr4Var5 = bx3Var3.c;
                                        sr4Var5.N(8);
                                        int m4 = sr4Var5.m();
                                        byte[] bArr3 = z30.a;
                                        i10 = size4;
                                        xl6 xl6Var3 = j32Var2.d.a;
                                        i11 = i39;
                                        od1 od1Var5 = am6Var2.a;
                                        String str2 = et6.a;
                                        arrayList7 = arrayList10;
                                        am6Var2.g[i40] = sr4Var5.E();
                                        long[] jArr = am6Var2.f;
                                        i12 = i34;
                                        i13 = i22;
                                        long j7 = am6Var2.b;
                                        jArr[i40] = j7;
                                        if ((m4 & 1) != 0) {
                                            jArr[i40] = j7 + sr4Var5.m();
                                        }
                                        boolean z7 = (m4 & 4) != 0;
                                        int i43 = od1Var5.d;
                                        if (z7) {
                                            i43 = sr4Var5.m();
                                        }
                                        boolean z8 = (m4 & FontInfo.NUMBER_OF_CHAR_CODES) != 0;
                                        boolean z9 = z7;
                                        boolean z10 = (m4 & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0;
                                        boolean z11 = (m4 & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0;
                                        boolean z12 = (m4 & ConnectionsManager.RequestFlagListenAfterCancel) != 0;
                                        boolean z13 = z11;
                                        uj2 uj2Var = xl6Var3.i;
                                        int i44 = i40;
                                        uj2 uj2Var2 = xl6Var3.j;
                                        if (uj2Var != null) {
                                            i14 = i43;
                                            z2 = z8;
                                            if (uj2Var.b != 1 || uj2Var2 == null) {
                                                arrayList8 = arrayList13;
                                            } else {
                                                if (uj2Var.a(0) == 0) {
                                                    arrayList8 = arrayList13;
                                                } else {
                                                    long a3 = uj2Var.a(0);
                                                    long j8 = xl6Var3.d;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long b0 = et6.b0(a3, 1000000L, j8, roundingMode);
                                                    arrayList8 = arrayList13;
                                                    i19 = b0 + et6.b0(uj2Var2.a(0), 1000000L, xl6Var3.c, roundingMode) >= xl6Var3.e ? 0 : 0;
                                                }
                                                j6 = uj2Var2.a(i19);
                                            }
                                        } else {
                                            arrayList8 = arrayList13;
                                            i14 = i43;
                                            z2 = z8;
                                        }
                                        int[] iArr = am6Var2.h;
                                        long[] jArr2 = am6Var2.i;
                                        boolean[] zArr = am6Var2.j;
                                        boolean z14 = xl6Var3.b == 2 && (i13 & 1) != 0;
                                        int i45 = am6Var2.g[i44] + i41;
                                        long j9 = xl6Var3.c;
                                        long j10 = am6Var2.p;
                                        while (i41 < i45) {
                                            int m5 = z2 ? sr4Var5.m() : od1Var5.b;
                                            boolean[] zArr2 = zArr;
                                            if (m5 < 0) {
                                                throw wr4.a("Unexpected negative value: " + m5, null);
                                            }
                                            if (z10) {
                                                z3 = z14;
                                                i15 = sr4Var5.m();
                                            } else {
                                                z3 = z14;
                                                i15 = od1Var5.c;
                                            }
                                            if (i15 < 0) {
                                                throw wr4.a("Unexpected negative value: " + i15, null);
                                            }
                                            int m6 = z13 ? sr4Var5.m() : (i41 == 0 && z9) ? i14 : od1Var5.d;
                                            if (z12) {
                                                od1Var3 = od1Var5;
                                                i16 = sr4Var5.m();
                                                i18 = i41;
                                                i17 = i45;
                                            } else {
                                                od1Var3 = od1Var5;
                                                i16 = 0;
                                                i17 = i45;
                                                i18 = i41;
                                            }
                                            long b02 = et6.b0((i16 + j10) - j6, 1000000L, j9, RoundingMode.DOWN);
                                            jArr2[i18] = b02;
                                            if (!am6Var2.q) {
                                                jArr2[i18] = b02 + j32Var2.d.i;
                                            }
                                            iArr[i18] = i15;
                                            zArr2[i18] = ((m6 >> 16) & 1) == 0 && (!z3 || i18 == 0);
                                            j10 += m5;
                                            i41 = i18 + 1;
                                            i45 = i17;
                                            zArr = zArr2;
                                            z14 = z3;
                                            od1Var5 = od1Var3;
                                        }
                                        am6Var2.p = j10;
                                        i40 = i42;
                                        i41 = i45;
                                    } else {
                                        i10 = size4;
                                        i11 = i39;
                                        arrayList7 = arrayList10;
                                        arrayList8 = arrayList13;
                                        i12 = i34;
                                        i13 = i22;
                                    }
                                    i39 = i11 + 1;
                                    size4 = i10;
                                    arrayList10 = arrayList7;
                                    i22 = i13;
                                    i34 = i12;
                                    arrayList13 = arrayList8;
                                    i8 = 1953658222;
                                } else {
                                    arrayList5 = arrayList10;
                                    ArrayList arrayList15 = arrayList13;
                                    i5 = i34;
                                    i6 = i22;
                                    xl6 xl6Var4 = j32Var2.d.a;
                                    od1 od1Var6 = am6Var2.a;
                                    od1Var6.getClass();
                                    int i46 = od1Var6.a;
                                    zl6[] zl6VarArr = xl6Var4.n;
                                    zl6 zl6Var = zl6VarArr == null ? null : zl6VarArr[i46];
                                    bx3 e5 = ax3Var2.e(1935763834);
                                    if (e5 != null) {
                                        zl6Var.getClass();
                                        sr4 sr4Var6 = e5.c;
                                        short s = zl6Var.d;
                                        sr4Var6.N(8);
                                        int m7 = sr4Var6.m();
                                        byte[] bArr4 = z30.a;
                                        if ((m7 & 1) == 1) {
                                            sr4Var6.O(8);
                                        }
                                        int A = sr4Var6.A();
                                        int E2 = sr4Var6.E();
                                        if (E2 > am6Var2.e) {
                                            StringBuilder r = rq5.r(E2, "Saiz sample count ", " is greater than fragment sample count");
                                            r.append(am6Var2.e);
                                            throw wr4.a(r.toString(), null);
                                        }
                                        if (A == 0) {
                                            boolean[] zArr3 = am6Var2.l;
                                            i9 = 0;
                                            for (int i47 = 0; i47 < E2; i47++) {
                                                int A2 = sr4Var6.A();
                                                i9 += A2;
                                                zArr3[i47] = A2 > s;
                                            }
                                            z = false;
                                        } else {
                                            i9 = A * E2;
                                            z = false;
                                            Arrays.fill(am6Var2.l, 0, E2, A > s);
                                        }
                                        Arrays.fill(am6Var2.l, E2, am6Var2.e, z);
                                        if (i9 > 0) {
                                            am6Var2.n.K(i9);
                                            am6Var2.k = true;
                                            am6Var2.o = true;
                                        }
                                    }
                                    bx3 e6 = ax3Var2.e(1935763823);
                                    if (e6 != null) {
                                        sr4 sr4Var7 = e6.c;
                                        sr4Var7.N(8);
                                        int m8 = sr4Var7.m();
                                        byte[] bArr5 = z30.a;
                                        if ((m8 & 1) == 1) {
                                            sr4Var7.O(8);
                                        }
                                        int E3 = sr4Var7.E();
                                        if (E3 != 1) {
                                            throw wr4.a("Unexpected saio entry count: " + E3, null);
                                        }
                                        am6Var2.c += z30.e(m8) == 0 ? sr4Var7.C() : sr4Var7.G();
                                    }
                                    bx3 e7 = ax3Var2.e(1936027235);
                                    if (e7 != null) {
                                        e(e7.c, 0, am6Var2);
                                    }
                                    String str3 = zl6Var != null ? zl6Var.b : null;
                                    sr4 sr4Var8 = null;
                                    sr4 sr4Var9 = null;
                                    int i48 = 0;
                                    while (true) {
                                        arrayList6 = arrayList15;
                                        if (i48 >= arrayList15.size()) {
                                            break;
                                        }
                                        bx3 bx3Var4 = (bx3) arrayList6.get(i48);
                                        sr4 sr4Var10 = bx3Var4.c;
                                        int i49 = bx3Var4.b;
                                        if (i49 == 1935828848) {
                                            sr4Var10.N(12);
                                            if (sr4Var10.m() == 1936025959) {
                                                sr4Var8 = sr4Var10;
                                            }
                                        } else if (i49 == 1936158820) {
                                            sr4Var10.N(12);
                                            if (sr4Var10.m() == 1936025959) {
                                                sr4Var9 = sr4Var10;
                                            }
                                        }
                                        i48++;
                                        arrayList15 = arrayList6;
                                    }
                                    if (sr4Var8 != null && sr4Var9 != null) {
                                        sr4Var8.N(8);
                                        int e8 = z30.e(sr4Var8.m());
                                        sr4Var8.O(4);
                                        if (e8 == 1) {
                                            sr4Var8.O(4);
                                        }
                                        if (sr4Var8.m() != 1) {
                                            throw wr4.d("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        sr4Var9.N(8);
                                        int e9 = z30.e(sr4Var9.m());
                                        sr4Var9.O(4);
                                        long C = e9 >= 1 ? sr4Var9.C() : 0L;
                                        if (e9 >= 2) {
                                            sr4Var9.O(4);
                                        }
                                        if (sr4Var9.C() != 1) {
                                            throw wr4.d("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        if (e9 >= 1 && C == 0) {
                                            sr4Var9.O(4);
                                        }
                                        sr4Var9.O(1);
                                        int A3 = sr4Var9.A();
                                        int i50 = (A3 & 240) >> 4;
                                        int i51 = A3 & 15;
                                        boolean z15 = sr4Var9.A() == 1;
                                        if (z15) {
                                            int A4 = sr4Var9.A();
                                            byte[] bArr6 = new byte[16];
                                            sr4Var9.k(0, 16, bArr6);
                                            if (A4 == 0) {
                                                int A5 = sr4Var9.A();
                                                byte[] bArr7 = new byte[A5];
                                                sr4Var9.k(0, A5, bArr7);
                                                bArr = bArr7;
                                            } else {
                                                bArr = null;
                                            }
                                            am6Var2.k = true;
                                            am6Var2.m = new zl6(z15, str3, A4, bArr6, i50, i51, bArr);
                                        }
                                    }
                                    int size5 = arrayList6.size();
                                    for (int i52 = 0; i52 < size5; i52++) {
                                        bx3 bx3Var5 = (bx3) arrayList6.get(i52);
                                        if (bx3Var5.b == 1970628964) {
                                            sr4 sr4Var11 = bx3Var5.c;
                                            sr4Var11.N(8);
                                            byte[] bArr8 = this.h;
                                            sr4Var11.k(0, 16, bArr8);
                                            if (Arrays.equals(bArr8, P)) {
                                                e(sr4Var11, 16, am6Var2);
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            i34 = i5 + 1;
                            size3 = i4;
                            arrayList9 = arrayList4;
                            arrayList10 = arrayList5;
                            i22 = i6;
                        }
                    } else {
                        i4 = size3;
                    }
                    arrayList4 = arrayList9;
                    arrayList5 = arrayList10;
                    i5 = i34;
                    i6 = i22;
                    i34 = i5 + 1;
                    size3 = i4;
                    arrayList9 = arrayList4;
                    arrayList10 = arrayList5;
                    i22 = i6;
                }
                bl1 c2 = c(arrayList10);
                if (c2 != null) {
                    int size6 = sparseArray.size();
                    for (int i53 = 0; i53 < size6; i53++) {
                        j32 j32Var3 = (j32) sparseArray.valueAt(i53);
                        xl6 xl6Var5 = j32Var3.d.a;
                        od1 od1Var7 = j32Var3.b.a;
                        String str4 = et6.a;
                        int i54 = od1Var7.a;
                        zl6[] zl6VarArr2 = xl6Var5.n;
                        zl6 zl6Var2 = zl6VarArr2 == null ? null : zl6VarArr2[i54];
                        bl1 a4 = c2.a(zl6Var2 != null ? zl6Var2.b : null);
                        s02 a5 = j32Var3.m.a();
                        a5.w = a4;
                        t02 t02Var2 = new t02(a5);
                        if (j32Var3.l != null) {
                            j32Var3.l = t02Var2;
                        } else {
                            j32Var3.a.format(t02Var2);
                        }
                    }
                }
                if (this.z != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i55 = 0; i55 < size7; i55++) {
                        j32 j32Var4 = (j32) sparseArray.valueAt(i55);
                        long j11 = this.z;
                        int i56 = j32Var4.f;
                        while (true) {
                            am6 am6Var3 = j32Var4.b;
                            if (i56 < am6Var3.e && am6Var3.i[i56] <= j11) {
                                if (am6Var3.j[i56]) {
                                    j32Var4.i = i56;
                                }
                                i56++;
                            }
                        }
                    }
                    this.z = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((ax3) arrayDeque.peek()).e.add(ax3Var);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final List getSniffFailureDetails() {
        return this.r;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            zs1Var = new ax1(zs1Var, this.a);
        }
        this.I = zs1Var;
        b();
        fm6[] fm6VarArr = new fm6[2];
        this.J = fm6VarArr;
        int i3 = 0;
        by4 by4Var = this.p;
        if (by4Var != null) {
            fm6VarArr[0] = by4Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            fm6VarArr[i] = this.I.track(100, 5);
            i4 = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
            i++;
        }
        fm6[] fm6VarArr2 = (fm6[]) et6.V(i, this.J);
        this.J = fm6VarArr2;
        for (fm6 fm6Var : fm6VarArr2) {
            fm6Var.format(Q);
        }
        List list = this.c;
        this.K = new fm6[list.size()];
        while (i3 < this.K.length) {
            fm6 track = this.I.track(i4, 3);
            track.format((t02) list.get(i3));
            this.K[i3] = track;
            i3++;
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x08f7, code lost:

        throw wr4.d("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x00e7, code lost:

        r2 = r3.a;
        r4 = r3.b;
        r7 = "video/hevc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x00f2, code lost:

        if (r50.s != 3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x00f6, code lost:

        if (r3.n != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x00f8, code lost:

        r6 = r3.d.d[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0107, code lost:

        r50.D = r6;
        r6 = r3.d.a.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0115, code lost:

        if (java.util.Objects.equals(r6.t, "video/avc") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0119, code lost:

        if ((r9 & 64) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x012b, code lost:

        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x012d, code lost:

        r50.G = !r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x0135, code lost:

        if (r3.f >= r3.i) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x0137, code lost:

        r51.k(r50.D);
        r1 = r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0140, code lost:

        if (r1 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0142, code lost:

        r2 = r4.n;
        r1 = r1.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0146, code lost:

        if (r1 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0148, code lost:

        r2.O(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x014b, code lost:

        r1 = r3.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x014f, code lost:

        if (r4.k == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0155, code lost:

        if (r4.l[r1] == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0157, code lost:

        r2.O(r2.H() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0164, code lost:

        if (r3.c() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0166, code lost:

        r50.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0169, code lost:

        r50.s = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x016c, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0175, code lost:

        if (r3.d.a.h != r38) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0177, code lost:

        r50.D -= 8;
        r51.k(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0182, code lost:

        r6 = "audio/ac4".equals(r3.d.a.g.t);
        r9 = r50.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0192, code lost:

        if (r6 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0194, code lost:

        r50.E = r3.d(r9, 7);
        b50.b(r13, r50.D);
        r2.sampleData(r13, 7);
        r9 = r50.E + 7;
        r50.E = r9;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x01b3, code lost:

        r50.D += r9;
        r50.s = 4;
        r50.F = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x01ab, code lost:

        r6 = 0;
        r9 = r3.d(r9, 0);
        r50.E = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0128, code lost:

        r6 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0122, code lost:

        if (java.util.Objects.equals(r6.t, "video/hevc") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0126, code lost:

        if ((r9 & org.telegram.tgnet.ConnectionsManager.RequestFlagNeedQuickAck) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0101, code lost:

        r6 = r4.h[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x01bd, code lost:

        r6 = r3.d;
        r9 = r6.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x01c3, code lost:

        if (r3.n != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x01c5, code lost:

        r11 = r6.f[r3.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x01d2, code lost:

        if (r10 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x01d4, code lost:

        r11 = r10.a(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x01d8, code lost:

        r4 = r9.k;
        r6 = r9.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x01dc, code lost:

        if (r4 == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x01de, code lost:

        r9 = r50.f;
        r13 = r9.a;
        r13[0] = 0;
        r13[1] = 0;
        r13[2] = 0;
        r14 = 4 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x01f0, code lost:

        r40 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x01f6, code lost:

        if (r50.E >= r50.D) goto L621;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x01f8, code lost:

        r4 = r50.F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x01fa, code lost:

        if (r4 != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x01ff, code lost:

        if (r50.K.length > 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0203, code lost:

        if (r50.G != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x021a, code lost:

        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x021b, code lost:

        r51.readFully(r13, r14, r4 + r4);
        r9.N(0);
        r17 = r9.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0228, code lost:

        if (r17 < 0) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x022a, code lost:

        r50.F = r17 - r4;
        r5 = r50.e;
        r52 = r14;
        r5.N(0);
        r2.sampleData(r5, 4);
        r50.E += 4;
        r50.D += r52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0248, code lost:

        if (r50.K.length <= 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x024a, code lost:

        if (r4 <= 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x024c, code lost:

        r5 = ok7.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0250, code lost:

        if (r5 == null) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0256, code lost:

        switch(r5.hashCode()) {
            case -1662541442: goto L124;
            case 1331836730: goto L121;
            case 1331856911: goto L118;
            default: goto L126;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0260, code lost:

        if (r5.equals("video/vvc") == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0262, code lost:

        r5 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0276, code lost:

        switch(r5) {
            case 0: goto L136;
            case 1: goto L133;
            case 2: goto L130;
            default: goto L139;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0284, code lost:

        if (((r13[r35] & 248) >> 3) != 23) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x02a0, code lost:

        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x02a3, code lost:

        r50.H = r5;
        r2.sampleData(r9, r4);
        r50.E += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x02ad, code lost:

        if (r4 <= 0) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x02b1, code lost:

        if (r50.G != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x02b7, code lost:

        if (ok7.d(r13, r4, r6) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x02b9, code lost:

        r50.G = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x02bc, code lost:

        r14 = r52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x02be, code lost:

        r5 = r40;
        r36 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x028f, code lost:

        if ((r13[4] & 31) != r36) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x029e, code lost:

        if (((r13[4] & 126) >> 1) != 39) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0269, code lost:

        if (r5.equals("video/avc") == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x026b, code lost:

        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x0271, code lost:

        if (r5.equals(r7) != false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x0275, code lost:

        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0273, code lost:

        r5 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x02a2, code lost:

        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x02cb, code lost:

        throw wr4.a("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0205, code lost:

        r4 = ok7.e(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x0215, code lost:

        if ((r4 + r4) > (r50.D - r50.E)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0217, code lost:

        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x02cc, code lost:

        r52 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x02d0, code lost:

        if (r50.H == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x02d2, code lost:

        r5 = r50.g;
        r5.K(r4);
        r17 = r7;
        r51.readFully(r5.a, 0, r50.F);
        r2.sampleData(r5, r50.F);
        r4 = r50.F;
        r4 = ok7.m(r5.c, r5.a);
        r5.N(0);
        r5.M(r4);
        r4 = r6.v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x02fb, code lost:

        if (r4 != (-1)) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x02ff, code lost:

        if (r15.a == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0301, code lost:

        r15.k(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x030c, code lost:

        r15.a(r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0317, code lost:

        if ((r3.a() & 4) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0319, code lost:

        r15.c(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x031d, code lost:

        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0327, code lost:

        r50.E += r4;
        r50.F -= r4;
        r14 = r52;
        r7 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0307, code lost:

        if (r15.a == r4) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0309, code lost:

        r15.k(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0320, code lost:

        r17 = r7;
        r4 = r2.sampleData((j81) r51, r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x036e, code lost:

        r1 = r3.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0374, code lost:

        if (r50.G != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x0376, code lost:

        r1 = r1 | org.telegram.tgnet.ConnectionsManager.FileTypeFile;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0379, code lost:

        r19 = r1;
        r1 = r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x037f, code lost:

        if (r1 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0381, code lost:

        r22 = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0388, code lost:

        r17 = r11;
        r2.sampleMetadata(r17, r19, r50.D, 0, r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0399, code lost:

        if (r40.isEmpty() != false) goto L624;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x039b, code lost:

        r1 = (h32) r40.removeFirst();
        r50.y -= r1.c;
        r4 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x03ac, code lost:

        if (r1.b == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x03ae, code lost:

        r4 = r4 + r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x03b0, code lost:

        if (r10 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x03b2, code lost:

        r4 = r10.a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x03b6, code lost:

        r20 = r4;
        r2 = r50.J;
        r4 = r2.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x03bc, code lost:

        if (r5 >= r4) goto L627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x03be, code lost:

        r2[r5].sampleMetadata(r20, 1, r1.c, r50.y, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x03d6, code lost:

        if (r3.c() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x03d8, code lost:

        r50.C = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x03db, code lost:

        r50.s = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x03df, code lost:

        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x0386, code lost:

        r22 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x0336, code lost:

        r40 = r5;
        r4 = r3.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x033a, code lost:

        if (r4 == null) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x0342, code lost:

        if (fj7.e(r6.t) == false) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0344, code lost:

        r5 = fj7.h(r51, r50.D, r3.m);
        r3.m = r5;
        r5 = r5.a();
        r5.w = r4.x;
        s47.q(r5, r2);
        r3.l = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x035c, code lost:

        r4 = r50.E;
        r5 = r50.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0360, code lost:

        if (r4 >= r5) goto L628;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0362, code lost:

        r50.E += r2.sampleData((j81) r51, r5 - r4, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x01cc, code lost:

        r11 = r4.i[r3.f];
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0b0c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0084  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        char c;
        boolean z;
        char c2;
        boolean z2;
        long j = 0L;
        int i;
        long j2 = 0L;
        long j3 = 0L;
        long C;
        long C2;
        String v = null;
        String v2 = null;
        long j4 = 0L;
        long j5 = 0L;
        long b0 = 0L;
        long C3 = 0L;
        int i2;
        long j6;
        long j7;
        long j8;
        long j9;
        while (true) {
            byte b = this.s;
            ArrayDeque arrayDeque = this.m;
            gf gfVar = this.o;
            dt0 dt0Var = this.q;
            int i3 = this.b;
            SparseArray sparseArray = this.d;
            sr4 sr4Var = this.i;
            boolean z3 = true;
            if (b != 0) {
                ArrayDeque arrayDeque2 = this.n;
                qg6 qg6Var = this.j;
                if (b == 1) {
                    int i4 = (int) (this.u - this.v);
                    sr4 sr4Var2 = this.w;
                    if (sr4Var2 != null) {
                        ys1Var.readFully(sr4Var2.a, 8, i4);
                        int i5 = this.t;
                        bx3 bx3Var = new bx3(sr4Var2, i5);
                        if (!arrayDeque.isEmpty()) {
                            ((ax3) arrayDeque.peek()).d.add(bx3Var);
                        } else if (i5 == 1936286840) {
                            Pair f = f(ys1Var.getPosition(), sr4Var2);
                            dt0Var.a((ct0) f.second);
                            LinkedHashMap linkedHashMap = dt0Var.a;
                            this.B = ((Long) f.first).longValue();
                            if (this.M) {
                                i2 = 1;
                            } else {
                                i2 = 1;
                                this.I.seekMap(linkedHashMap.size() == 1 ? (lm5) f.second : dt0Var.b());
                                this.L = true;
                            }
                            if ((i3 & FontInfo.NUMBER_OF_CHAR_CODES) != 0 && !this.M && linkedHashMap.size() > i2) {
                                this.N = ys1Var.getPosition();
                            }
                        } else if (i5 == 1701671783 && this.J.length != 0) {
                            sr4Var2.N(8);
                            int e = z30.e(sr4Var2.m());
                            if (e == 0) {
                                v = sr4Var2.v();
                                v.getClass();
                                v2 = sr4Var2.v();
                                v2.getClass();
                                long C4 = sr4Var2.C();
                                long C5 = sr4Var2.C();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long b02 = et6.b0(C5, 1000000L, C4, roundingMode);
                                long j10 = this.B;
                                long j11 = j10 != -9223372036854775807L ? j10 + b02 : -9223372036854775807L;
                                j4 = b02;
                                j5 = j11;
                                b0 = et6.b0(sr4Var2.C(), 1000L, C4, roundingMode);
                                C3 = sr4Var2.C();
                            } else if (e != 1) {
                                yz4.t(e, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long C6 = sr4Var2.C();
                                long G = sr4Var2.G();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                j5 = et6.b0(G, 1000000L, C6, roundingMode2);
                                long b03 = et6.b0(sr4Var2.C(), 1000L, C6, roundingMode2);
                                long C7 = sr4Var2.C();
                                v = sr4Var2.v();
                                v.getClass();
                                v2 = sr4Var2.v();
                                v2.getClass();
                                b0 = b03;
                                C3 = C7;
                                j4 = -9223372036854775807L;
                            }
                            String str = v;
                            String str2 = v2;
                            byte[] bArr = new byte[sr4Var2.a()];
                            sr4Var2.k(0, sr4Var2.a(), bArr);
                            sr4 sr4Var3 = new sr4(this.k.o(new jq1(str, str2, b0, C3, bArr)));
                            int a = sr4Var3.a();
                            for (fm6 fm6Var : this.J) {
                                sr4Var3.N(0);
                                fm6Var.sampleData(sr4Var3, a);
                            }
                            if (j5 == -9223372036854775807L) {
                                arrayDeque2.addLast(new h32(a, j4, true));
                                this.y += a;
                            } else if (arrayDeque2.isEmpty()) {
                                if (qg6Var != null) {
                                    if (qg6Var.f()) {
                                        j5 = qg6Var.a(j5);
                                    } else {
                                        arrayDeque2.addLast(new h32(a, j5, false));
                                        this.y += a;
                                    }
                                }
                                long j12 = j5;
                                for (fm6 fm6Var2 : this.J) {
                                    fm6Var2.sampleMetadata(j12, 1, a, 0, null);
                                }
                            } else {
                                arrayDeque2.addLast(new h32(a, j5, false));
                                this.y += a;
                            }
                        }
                    } else {
                        ys1Var.k(i4);
                    }
                    g(ys1Var.getPosition());
                } else if (b != 2) {
                    int i6 = 2;
                    if (b == 5) {
                        sr4Var.K(16);
                        if (ys1Var.c(sr4Var.a, 0, 16, true)) {
                            sr4Var.N(0);
                            int m = sr4Var.m();
                            int m2 = sr4Var.m();
                            if (m == 16 && m2 == 1835430511) {
                                sr4Var.O(4);
                                long C8 = sr4Var.C();
                                long length = ys1Var.getLength() - C8;
                                if (C8 <= 0 || C8 > 2147483647L || length < 0 || length < this.O) {
                                    d(new ks(this.A, this.O), zy4Var);
                                } else {
                                    zy4Var.a = length;
                                    this.s = (byte) 6;
                                }
                            } else {
                                d(new ks(this.A, this.O), zy4Var);
                            }
                        } else {
                            d(new ks(this.A, this.O), zy4Var);
                        }
                        byte b2 = this.s;
                        if (b2 == 6 || b2 == 0) {
                            return 1;
                        }
                    } else if (b != 6) {
                        j32 j32Var = this.C;
                        if (j32Var != null) {
                            c = 6;
                            z = true;
                            c2 = 5;
                            break;
                        }
                        int size = sparseArray.size();
                        c = 6;
                        c2 = 5;
                        int i7 = 0;
                        j32 j32Var2 = null;
                        long j13 = Long.MAX_VALUE;
                        while (i7 < size) {
                            j32 j32Var3 = (j32) sparseArray.valueAt(i7);
                            boolean z4 = z3;
                            boolean z5 = j32Var3.n;
                            am6 am6Var = j32Var3.b;
                            int i8 = size;
                            if (z5) {
                                z2 = z5;
                                if (j32Var3.h == am6Var.d) {
                                    i7++;
                                    size = i8;
                                    z3 = z4;
                                }
                                if (z2) {
                                }
                                if (j >= j13) {
                                }
                                i7++;
                                size = i8;
                                z3 = z4;
                            } else {
                                z2 = z5;
                                if (j32Var3.f == j32Var3.d.b) {
                                    i7++;
                                    size = i8;
                                    z3 = z4;
                                }
                                j = z2 ? j32Var3.d.c[j32Var3.f] : am6Var.f[j32Var3.h];
                                if (j >= j13) {
                                    j32Var2 = j32Var3;
                                    j13 = j;
                                }
                                i7++;
                                size = i8;
                                z3 = z4;
                            }
                        }
                        z = z3;
                        if (j32Var2 == null) {
                            int position = (int) (this.x - ys1Var.getPosition());
                            if (position < 0) {
                                throw wr4.a("Offset to end of mdat was negative.", null);
                            }
                            ys1Var.k(position);
                            b();
                        } else {
                            int position2 = (int) ((!j32Var2.n ? j32Var2.d.c[j32Var2.f] : j32Var2.b.f[j32Var2.h]) - ys1Var.getPosition());
                            if (position2 < 0) {
                                ak7.f("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position2 = 0;
                            }
                            ys1Var.k(position2);
                            this.C = j32Var2;
                            j32Var = j32Var2;
                        }
                    } else {
                        long length2 = ys1Var.getLength() - ys1Var.getPosition();
                        sr4Var.K(8);
                        if (ys1Var.f(sr4Var.a, 0, 8, true)) {
                            sr4Var.N(0);
                            int m3 = sr4Var.m();
                            if (sr4Var.m() != 1835430497) {
                                d(new ks(this.A, this.O), zy4Var);
                            } else {
                                int i9 = (int) length2;
                                sr4 sr4Var4 = new sr4(i9);
                                ys1Var.readFully(sr4Var4.a, 0, i9);
                                sr4Var4.N(m3 == 1 ? 16 : 8);
                                SparseArray sparseArray2 = new SparseArray();
                                SparseArray sparseArray3 = new SparseArray();
                                while (sr4Var4.a() >= 8) {
                                    int i10 = sr4Var4.b;
                                    long C9 = sr4Var4.C();
                                    int m4 = sr4Var4.m();
                                    int headerSize = C9 == 1 ? 16 : 8;
                                    if (C9 == 1) {
                                        if (sr4Var4.a() < 8) {
                                            break;
                                        }
                                        C9 = sr4Var4.u();
                                    } else if (C9 == 0) {
                                        C9 = sr4Var4.c - i10;
                                    }
                                    if (C9 < headerSize) {
                                        break;
                                    }
                                    long j14 = i10;
                                    if (C9 > sr4Var4.c - j14) {
                                        break;
                                    }
                                    if (m4 != 1952871009) {
                                        j2 = C9;
                                        j3 = j14;
                                    } else if (C9 < headerSize + 16) {
                                        sr4Var4.N((int) (j14 + C9));
                                    } else {
                                        int e2 = z30.e(sr4Var4.m());
                                        int m5 = sr4Var4.m();
                                        j32 j32Var4 = (j32) sparseArray.get(m5);
                                        if (j32Var4 == null) {
                                            sr4Var4.N((int) (j14 + C9));
                                        } else {
                                            long j15 = j32Var4.d.a.c;
                                            int m6 = sr4Var4.m();
                                            int i11 = (m6 >> 4) & 3;
                                            int i12 = (m6 >> 2) & 3;
                                            int i13 = m6 & 3;
                                            j2 = C9;
                                            long C10 = sr4Var4.C();
                                            int i14 = i11 + 1;
                                            int i15 = i12 + 1;
                                            j3 = j14;
                                            int i16 = i13 + 1;
                                            if (((e2 == 1 ? 16L : 8L) + i14 + i15 + i16) * C10 > sr4Var4.a()) {
                                                sr4Var4.N((int) (j3 + j2));
                                            } else {
                                                int i17 = (int) C10;
                                                long[] jArr = new long[i17];
                                                long[] jArr2 = new long[i17];
                                                int i18 = 0;
                                                while (i18 < i17) {
                                                    int i19 = i17;
                                                    if (e2 == 1) {
                                                        C = sr4Var4.G();
                                                        C2 = sr4Var4.G();
                                                    } else {
                                                        C = sr4Var4.C();
                                                        C2 = sr4Var4.C();
                                                    }
                                                    long j16 = C2;
                                                    long j17 = C;
                                                    sr4Var4.O(i14 + i15 + i16);
                                                    if (j15 != -9223372036854775807L) {
                                                        j17 = et6.b0(j17, 1000000L, j15, RoundingMode.DOWN);
                                                    }
                                                    jArr[i18] = j17;
                                                    jArr2[i18] = j16;
                                                    i18++;
                                                    i17 = i19;
                                                }
                                                sparseArray2.put(m5, jArr);
                                                sparseArray3.put(m5, jArr2);
                                            }
                                        }
                                    }
                                    sr4Var4.N((int) (j3 + j2));
                                }
                                if (sparseArray2.size() == 0) {
                                    d(new ks(this.A, this.O), zy4Var);
                                } else {
                                    int i20 = -1;
                                    int i21 = -1;
                                    int i22 = 0;
                                    while (i22 < sparseArray2.size()) {
                                        int keyAt = sparseArray2.keyAt(i22);
                                        j32 j32Var5 = (j32) sparseArray.get(keyAt);
                                        if (j32Var5 != null) {
                                            int i23 = j32Var5.d.a.b;
                                            if (i20 == -1 && i23 == i6) {
                                                i20 = keyAt;
                                            } else if (i21 == -1 && i23 == 1) {
                                                i21 = keyAt;
                                            }
                                        }
                                        i22++;
                                        i6 = 2;
                                    }
                                    if (i20 == -1) {
                                        if (i21 != -1) {
                                            i = i21;
                                            d(new i32(sparseArray2, sparseArray3, this.A, this.O, i), zy4Var);
                                        } else {
                                            i20 = sparseArray2.keyAt(0);
                                        }
                                    }
                                    i = i20;
                                    d(new i32(sparseArray2, sparseArray3, this.A, this.O, i), zy4Var);
                                }
                            }
                        } else {
                            d(new ks(this.A, this.O), zy4Var);
                        }
                        if (this.s == 0) {
                            return 1;
                        }
                    }
                } else {
                    int size2 = sparseArray.size();
                    j32 j32Var6 = null;
                    long j18 = Long.MAX_VALUE;
                    for (int i24 = 0; i24 < size2; i24++) {
                        am6 am6Var2 = ((j32) sparseArray.valueAt(i24)).b;
                        if (am6Var2.o) {
                            long j19 = am6Var2.c;
                            if (j19 < j18) {
                                j32Var6 = (j32) sparseArray.valueAt(i24);
                                j18 = j19;
                            }
                        }
                    }
                    if (j32Var6 == null) {
                        this.s = (byte) 3;
                    } else {
                        int position3 = (int) (j18 - ys1Var.getPosition());
                        if (position3 < 0) {
                            throw wr4.a("Offset to encryption data was negative.", null);
                        }
                        ys1Var.k(position3);
                        am6 am6Var3 = j32Var6.b;
                        sr4 sr4Var5 = am6Var3.n;
                        ys1Var.readFully(sr4Var5.a, 0, sr4Var5.c);
                        sr4Var5.N(0);
                        am6Var3.o = false;
                    }
                }
            } else {
                int i25 = this.v;
                sr4 sr4Var6 = this.l;
                if (i25 == 0) {
                    if (!ys1Var.c(sr4Var6.a, 0, 8, true)) {
                        long j20 = this.N;
                        if (j20 == -1) {
                            gfVar.c(0);
                            return -1;
                        }
                        zy4Var.a = j20;
                        this.N = -1L;
                        this.I.seekMap(dt0Var.b());
                        this.M = true;
                        return 1;
                    }
                    this.v = 8;
                    sr4Var6.N(0);
                    this.u = sr4Var6.C();
                    this.t = sr4Var6.m();
                }
                long j21 = this.u;
                if (j21 == 1) {
                    ys1Var.readFully(sr4Var6.a, 8, 8);
                    this.v += 8;
                    this.u = sr4Var6.G();
                } else if (j21 == 0) {
                    long length3 = ys1Var.getLength();
                    if (length3 == -1 && !arrayDeque.isEmpty()) {
                        length3 = ((ax3) arrayDeque.peek()).c;
                    }
                    if (length3 != -1) {
                        j6 = -1;
                        this.u = (length3 - ys1Var.getPosition()) + this.v;
                        j7 = this.u;
                        int i26 = this.v;
                        j8 = i26;
                        if (j7 < j8) {
                            j9 = j8;
                        } else {
                            if (this.t != 1718773093 || i26 != 8) {
                                break;
                            }
                            this.u = j8;
                            j7 = j8;
                            j9 = j7;
                        }
                        if (this.N == j6) {
                            if (this.t == 1936286840) {
                                sr4Var.K((int) j7);
                                System.arraycopy(sr4Var6.a, 0, sr4Var.a, 0, 8);
                                ys1Var.readFully(sr4Var.a, 8, (int) (this.u - this.v));
                                dt0Var.a((ct0) f(ys1Var.g(), sr4Var).second);
                            } else {
                                ys1Var.e((int) (j7 - j9), true);
                            }
                            b();
                        } else {
                            long position4 = ys1Var.getPosition() - this.v;
                            int i27 = this.t;
                            if ((i27 == 1836019558 || i27 == 1835295092) && !this.L) {
                                if (ys1Var.getLength() == j6 || this.O != j6 || (i3 & t90.AUDIO_CONTENT_BUFFER_SIZE) == 0) {
                                    this.I.seekMap(new ks(this.A, position4));
                                    this.L = true;
                                } else {
                                    this.O = position4;
                                    zy4Var.a = ys1Var.getLength() - 16;
                                    this.s = (byte) 5;
                                }
                            }
                            if (this.t == 1836019558) {
                                int size3 = sparseArray.size();
                                for (int i28 = 0; i28 < size3; i28++) {
                                    am6 am6Var4 = ((j32) sparseArray.valueAt(i28)).b;
                                    am6Var4.getClass();
                                    am6Var4.c = position4;
                                    am6Var4.b = position4;
                                }
                            }
                            int i29 = this.t;
                            if (i29 == 1835295092) {
                                this.C = null;
                                this.x = position4 + this.u;
                                this.s = (byte) 2;
                            } else if (i29 == 1836019574 || i29 == 1953653099 || i29 == 1835297121 || i29 == 1835626086 || i29 == 1937007212 || i29 == 1836019558 || i29 == 1953653094 || i29 == 1836475768 || i29 == 1701082227 || i29 == 1835365473) {
                                long position5 = ys1Var.getPosition();
                                long j22 = this.u;
                                long j23 = (position5 + j22) - 8;
                                if (j22 != this.v && this.t == 1835365473) {
                                    sr4Var.K(8);
                                    ys1Var.a(0, 8, sr4Var.a);
                                    z30.a(sr4Var);
                                    ys1Var.k(sr4Var.b);
                                    ys1Var.j();
                                }
                                arrayDeque.push(new ax3(this.t, j23));
                                if (this.u == this.v) {
                                    g(j23);
                                } else {
                                    b();
                                }
                            } else if (i29 == 1751411826 || i29 == 1835296868 || i29 == 1836476516 || i29 == 1936286840 || i29 == 1937011556 || i29 == 1937011827 || i29 == 1668576371 || i29 == 1937011555 || i29 == 1937011578 || i29 == 1937013298 || i29 == 1937007471 || i29 == 1668232756 || i29 == 1937011571 || i29 == 1952867444 || i29 == 1952868452 || i29 == 1953196132 || i29 == 1953654136 || i29 == 1953658222 || i29 == 1886614376 || i29 == 1935763834 || i29 == 1935763823 || i29 == 1936027235 || i29 == 1970628964 || i29 == 1935828848 || i29 == 1936158820 || i29 == 1701606260 || i29 == 1835362404 || i29 == 1701671783 || i29 == 1969517665 || i29 == 1801812339 || i29 == 1768715124) {
                                if (this.v != 8) {
                                    throw wr4.d("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.u > 2147483647L) {
                                    throw wr4.d("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                sr4 sr4Var7 = new sr4((int) this.u);
                                System.arraycopy(sr4Var6.a, 0, sr4Var7.a, 0, 8);
                                this.w = sr4Var7;
                                this.s = (byte) 1;
                            } else {
                                if (this.u > 2147483647L) {
                                    throw wr4.d("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.w = null;
                                this.s = (byte) 1;
                            }
                        }
                        if (this.s != 5) {
                            return 1;
                        }
                    }
                }
                j6 = -1;
                j7 = this.u;
                int i262 = this.v;
                j8 = i262;
                if (j7 < j8) {
                }
                if (this.N == j6) {
                }
                if (this.s != 5) {
                }
            }
        }

        return 0;
}

    @Override // xs1
    public final void seek(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((j32) sparseArray.valueAt(i)).e();
        }
        this.n.clear();
        this.y = 0;
        ((PriorityQueue) this.o.e).clear();
        this.z = j2;
        this.m.clear();
        this.O = -1L;
        b();
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        gb5 gb5Var;
        uw5 a = jm7.a(ys1Var, true);
        if (a != null) {
            gb5Var = sj2.u(a);
        } else {
            qj2 qj2Var = sj2.b;
            gb5Var = gb5.e;
        }
        this.r = gb5Var;
        return a == null;
    }

    @Override // xs1
    public final void release() {
    }
}
