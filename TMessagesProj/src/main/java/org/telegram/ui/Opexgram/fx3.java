package org.telegram.ui.Opexgram;

import java.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class fx3 implements xs1 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public zs1 F;
    public ex3[] G;
    public long[][] H;
    public int I;
    public final ua6 a;
    public final int b;
    public final boolean c;
    public final sr4 d;
    public final sr4 e;
    public final sr4 f;
    public final sr4 g;
    public final ArrayDeque h;
    public final rm5 i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public gb5 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public sr4 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public fx3(ua6 ua6Var, int i) {
        this.a = ua6Var;
        this.b = i;
        this.c = (i & FontInfo.NUMBER_OF_CHAR_CODES) != 0;
        qj2 qj2Var = sj2.b;
        this.m = gb5.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new rm5();
        this.j = new ArrayList();
        this.g = new sr4(16);
        this.h = new ArrayDeque();
        this.d = new sr4(ok7.a);
        this.e = new sr4(6);
        this.f = new sr4();
        this.s = -1;
        this.F = zs1.o;
        this.G = new ex3[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:

        if (((g83) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:

        if (((g83) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:

        if (((g83) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j) {
        int i;
        ArrayList arrayList;
        tu3 tu3Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        tu3 tu3Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        tu3 tu3Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        ex3 ex3Var;
        long j2;
        int i4 = 0;
        tu3 tu3Var4 = null;
        t02 t02Var;
        int i5 = 0;
        int i6;
        ex3 ex3Var2;
        int size;
        int i7;
        int i8 = 0;
        int i9 = 0;
        int i10;
        int i11;
        ArrayList arrayList5;
        su3 su3Var;
        su3 su3Var2;
        su3 su3Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((ax3) arrayDeque2.peek()).c != j) {
                break;
            }
            ax3 ax3Var = (ax3) arrayDeque2.pop();
            if (ax3Var.b == 1836019574) {
                ax3 d = ax3Var.d(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (d != null) {
                    tu3Var = z30.f(d);
                    if (this.A) {
                        tu3Var.getClass();
                        su3[] su3VarArr = tu3Var.a;
                        int length = su3VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                su3Var2 = null;
                                break;
                            }
                            su3 su3Var4 = su3VarArr[i13];
                            if (g83.class.isAssignableFrom(su3Var4.getClass())) {
                                su3Var2 = (su3) g83.class.cast(su3Var4);
                            }
                            su3Var2 = null;
                            if (su3Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        g83 g83Var = (g83) su3Var2;
                        if (g83Var != null && g83Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = su3VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                su3Var3 = null;
                                break;
                            }
                            su3 su3Var5 = su3VarArr[i14];
                            if (g83.class.isAssignableFrom(su3Var5.getClass())) {
                                su3Var3 = (su3) g83.class.cast(su3Var5);
                            }
                            su3Var3 = null;
                            if (su3Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        g83 g83Var2 = (g83) su3Var3;
                        g83Var2.getClass();
                        ArrayList d2 = g83Var2.d();
                        arrayList6 = new ArrayList(d2.size());
                        int i15 = 0;
                        while (i15 < d2.size()) {
                            int intValue = ((Integer) d2.get(i15)).intValue();
                            i15 = nv1.d(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (tu3Var != null && (i12 & 64) != 0) {
                            su3[] su3VarArr2 = tu3Var.a;
                            int length3 = su3VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    su3Var = null;
                                    break;
                                }
                                su3 su3Var6 = su3VarArr2[i16];
                                if (g83.class.isAssignableFrom(su3Var6.getClass())) {
                                    su3Var = (su3) g83.class.cast(su3Var6);
                                }
                                su3Var = null;
                                if (su3Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            g83 g83Var3 = (g83) su3Var;
                            if (g83Var3 != null) {
                                long G = new sr4(g83Var3.b).G();
                                if (G > 0) {
                                    this.z = G;
                                    this.y = true;
                                    arrayDeque = arrayDeque2;
                                    arrayList2 = arrayList7;
                                    z = z3;
                                    arrayDeque.clear();
                                    this.B = true;
                                    if (!this.y && !z) {
                                        this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = arrayList6;
                } else {
                    i = 0;
                    arrayList = arrayList6;
                    tu3Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1;
                r52 r52Var = new r52();
                bx3 e = ax3Var.e(1969517665);
                if (e != null) {
                    tu3Var2 = z30.k(e, (i12 & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0);
                    r52Var.b(tu3Var2);
                } else {
                    tu3Var2 = null;
                }
                bx3 e2 = ax3Var.e(1836476516);
                e2.getClass();
                su3[] su3VarArr3 = new su3[1];
                su3VarArr3[i] = z30.g(e2.c);
                tu3 tu3Var5 = new tu3(su3VarArr3);
                if ((i12 & 1) != 0) {
                    i2 = i12;
                    z2 = true;
                } else {
                    i2 = i12;
                    z2 = false;
                }
                int i17 = i2;
                ArrayList arrayList9 = arrayList7;
                z = z3;
                arrayDeque = arrayDeque2;
                ArrayList j4 = z30.j(ax3Var, r52Var, -9223372036854775807L, null, z2, z4, new g32(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size();
                    Locale locale = Locale.US;
                    wy8.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    gm6 gm6Var = (gm6) obj;
                    int i19 = gm6Var.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(gm6Var.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    gm6 gm6Var2 = (gm6) obj2;
                    if (arrayList10.contains(Integer.valueOf(gm6Var2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(gm6Var2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = hw8.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    gm6 gm6Var3 = (gm6) j4.get(i22);
                    tu3 tu3Var6 = tu3Var2;
                    int i24 = gm6Var3.b;
                    long[] jArr2 = gm6Var3.f;
                    ArrayList arrayList11 = j4;
                    xl6 xl6Var = gm6Var3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        tu3Var3 = tu3Var5;
                    } else {
                        str = a;
                        boolean z6 = xl6Var.m;
                        t02 t02Var2 = xl6Var.g;
                        tu3Var3 = tu3Var5;
                        int i25 = xl6Var.l;
                        arrayList3 = arrayList8;
                        int i26 = xl6Var.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            fm6 track = this.F.track(i23, i26);
                            ex3 ex3Var3 = new ex3(xl6Var, gm6Var3, track);
                            r52 r52Var2 = r52Var;
                            long j6 = xl6Var.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = gm6Var3.i;
                            }
                            track.durationUs(j6);
                            long max = Math.max(j5, j6);
                            String str2 = t02Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = gm6Var3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            s02 a2 = t02Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = t02Var2.f;
                                if ((i17 & 8) != 0) {
                                    i30 |= i21 == -1 ? 1 : 2;
                                }
                                int i31 = i30;
                                if (this.A) {
                                    i11 = i31 | 32768;
                                    arrayList4 = arrayList;
                                    a2.h = ((Integer) arrayList.get(i22)).intValue();
                                } else {
                                    arrayList4 = arrayList;
                                    i11 = i31;
                                }
                                a2.f = i11;
                            } else {
                                arrayList4 = arrayList;
                            }
                            int[] iArr = gm6Var3.h;
                            boolean z7 = gm6Var3.j;
                            if (!ev3.m(t02Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                ex3Var = ex3Var3;
                            } else {
                                int min = Math.min(z7 ? gm6Var3.b : iArr.length, 20);
                                wy8.p(j6 != -9223372036854775807L);
                                i3 = i22;
                                ex3Var = ex3Var3;
                                long min2 = Math.min(j6, 10000000L);
                                int i32 = i;
                                int i33 = i32;
                                int i34 = -1;
                                while (i32 < min) {
                                    int i35 = z7 ? i32 : iArr[i32];
                                    long j7 = jArr2[i35];
                                    if (j7 > min2) {
                                        break;
                                    }
                                    if (j7 >= 0) {
                                        i10 = min;
                                        int i36 = gm6Var3.d[i35];
                                        if (i36 > i33) {
                                            i33 = i36;
                                            i34 = i35;
                                        }
                                    } else {
                                        i10 = min;
                                    }
                                    i32++;
                                    min = i10;
                                }
                                if (i34 != -1) {
                                    j2 = jArr2[i34];
                                    if (j2 == -9223372036854775807L) {
                                        zf6 zf6Var = new zf6(j2);
                                        i4 = 1;
                                        su3[] su3VarArr4 = new su3[1];
                                        su3VarArr4[i] = zf6Var;
                                        tu3Var4 = new tu3(su3VarArr4);
                                    } else {
                                        i4 = 1;
                                        tu3Var4 = null;
                                    }
                                    r52Var = r52Var2;
                                    if (i26 == i4 && (i8 = r52Var.a) != -1 && (i9 = r52Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    tu3 tu3Var7 = t02Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    tu3[] tu3VarArr = new tu3[4];
                                    tu3VarArr[i] = !arrayList13.isEmpty() ? null : new tu3(arrayList13);
                                    tu3VarArr[1] = tu3Var6;
                                    tu3VarArr[2] = tu3Var3;
                                    tu3VarArr[3] = tu3Var4;
                                    dw8.f(i26, tu3Var, a2, tu3Var7, tu3VarArr);
                                    a2.r = ev3.n(str);
                                    t02Var = new t02(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || fj7.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((gm6) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        ex3Var2 = ex3Var;
                                        ex3Var2.h = t02Var;
                                    } else {
                                        ex3Var2 = ex3Var;
                                        ex3Var2.c.format(t02Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(ex3Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    tu3Var2 = tu3Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    tu3Var5 = tu3Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            r52Var = r52Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            tu3 tu3Var72 = t02Var2.m;
                            ArrayList arrayList132 = this.j;
                            tu3[] tu3VarArr2 = new tu3[4];
                            tu3VarArr2[i] = !arrayList132.isEmpty() ? null : new tu3(arrayList132);
                            tu3VarArr2[1] = tu3Var6;
                            tu3VarArr2[2] = tu3Var3;
                            tu3VarArr2[3] = tu3Var4;
                            dw8.f(i26, tu3Var, a2, tu3Var72, tu3VarArr2);
                            a2.r = ev3.n(str);
                            t02Var = new t02(a2);
                            if (Objects.equals(str2, "audio/mpeg")) {
                            }
                            if (!z) {
                                size = arrayList12.size();
                                i7 = i;
                                while (i7 < size) {
                                }
                            }
                            arrayList2 = arrayList12;
                            i6 = i;
                            if (i5 == 0) {
                            }
                            ex3Var2 = ex3Var;
                            ex3Var2.h = t02Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(ex3Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            tu3Var2 = tu3Var6;
                            a = str;
                            j4 = arrayList11;
                            tu3Var5 = tu3Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    tu3Var2 = tu3Var6;
                    a = str;
                    j4 = arrayList11;
                    tu3Var5 = tu3Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                ex3[] ex3VarArr = (ex3[]) arrayList8.toArray(new ex3[i]);
                this.G = ex3VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[ex3VarArr.length][];
                    int[] iArr2 = new int[ex3VarArr.length];
                    long[] jArr3 = new long[ex3VarArr.length];
                    boolean[] zArr = new boolean[ex3VarArr.length];
                    for (int i38 = 0; i38 < ex3VarArr.length; i38++) {
                        jArr[i38] = new long[ex3VarArr[i38].b.b];
                        jArr3[i38] = ex3VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < ex3VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < ex3VarArr.length; i41++) {
                            if (!zArr[i41]) {
                                long j9 = jArr3[i41];
                                if (j9 <= j8) {
                                    i40 = i41;
                                    j8 = j9;
                                }
                            }
                        }
                        int i42 = iArr2[i40];
                        long[] jArr4 = jArr[i40];
                        jArr4[i42] = j3;
                        gm6 gm6Var4 = ex3VarArr[i40].b;
                        ex3[] ex3VarArr2 = ex3VarArr;
                        j3 += gm6Var4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = gm6Var4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        ex3VarArr = ex3VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.endTracks();
                this.F.seekMap(new dx3(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((ax3) arrayDeque2.peek()).e.add(ax3Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // xs1
    public final List getSniffFailureDetails() {
        return this.m;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        if ((this.b & 16) == 0) {
            zs1Var = new ax1(zs1Var, this.a);
        }
        this.F = zs1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:

        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:

        if ((r1 instanceof vd0) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:

        throw wr4.d("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x04ac, code lost:

        if ((r14 & 32) != 0) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x04bd, code lost:

        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x04bb, code lost:

        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x04b9, code lost:

        if ((r14 & org.telegram.tgnet.ConnectionsManager.RequestFlagNeedQuickAck) != 0) goto L225;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06df  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        long j;
        boolean equals = false;
        char c;
        int i;
        int i2;
        int i3;
        long j2;
        long j3;
        long position;
        long j4;
        sr4 sr4Var;
        char c2;
        char c3;
        ex3[] ex3VarArr;
        int i4;
        boolean z;
        su3 su3Var;
        boolean z2;
        boolean z3 = false;
        ax3 ax3Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                sr4 sr4Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ys1Var.getPosition() + j5;
                        sr4 sr4Var3 = this.r;
                        if (sr4Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                zy4Var.a = ys1Var.getPosition() + j5;
                                z2 = true;
                                a(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    zy4Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                ys1Var.k((int) j5);
                            }
                        } else {
                            ys1Var.readFully(sr4Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                sr4Var3.N(8);
                                int i7 = sr4Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    sr4Var3.O(4);
                                    while (true) {
                                        if (sr4Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = sr4Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((ax3) arrayDeque.peek()).d.add(new bx3(sr4Var3, this.o));
                            }
                        }
                        z2 = false;
                        a(position2);
                        i3 = 1;
                        if (this.y) {
                        }
                        if (z3) {
                            break;
                        }
                        continue;
                    } else {
                        if (b == 2) {
                            long position3 = ys1Var.getPosition();
                            int i8 = this.s;
                            if (i8 == -1) {
                                long j6 = Long.MAX_VALUE;
                                boolean z5 = true;
                                boolean z6 = true;
                                int i9 = 0;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                long j7 = Long.MAX_VALUE;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                long j10 = Long.MAX_VALUE;
                                while (true) {
                                    ex3[] ex3VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= ex3VarArr2.length) {
                                        break;
                                    }
                                    ex3 ex3Var = ex3VarArr2[i9];
                                    int i13 = ex3Var.g;
                                    gm6 gm6Var = ex3Var.b;
                                    boolean z7 = z5;
                                    if (i13 == gm6Var.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = gm6Var.f[i13];
                                        if (ex3Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (ex3Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = gm6Var.c[i13];
                                        long[][] jArr = this.H;
                                        jArr.getClass();
                                        long j13 = jArr[i9][i13];
                                        long j14 = j12 - j;
                                        boolean z8 = j14 < 0 || j14 >= 262144;
                                        if ((z8 || !z6) && (z8 != z6 || j14 >= j10)) {
                                            i12 = i15;
                                        } else {
                                            z6 = z8;
                                            j10 = j14;
                                            j8 = j13;
                                            i12 = i9;
                                        }
                                        if (j13 < j9) {
                                            z5 = z8;
                                            i11 = i9;
                                            j9 = j13;
                                        } else {
                                            z5 = z7;
                                            i11 = i14;
                                        }
                                    }
                                    i9++;
                                    position3 = j;
                                }
                                i8 = (j6 == Long.MAX_VALUE || i10 == -1 || j7 > j6) ? (j9 == Long.MAX_VALUE || !z5 || j8 < j9 + 524288) ? i12 : i11 : i10;
                                this.s = i8;
                                if (i8 == -1) {
                                    return -1;
                                }
                            } else {
                                j = position3;
                            }
                            ex3 ex3Var2 = this.G[i8];
                            fm6 fm6Var = ex3Var2.c;
                            gm6 gm6Var2 = ex3Var2.b;
                            xl6 xl6Var = ex3Var2.a;
                            int i16 = ex3Var2.g;
                            long[] jArr2 = gm6Var2.c;
                            int[] iArr = gm6Var2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            wn6 wn6Var = ex3Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                zy4Var.a = j15;
                                return 1;
                            }
                            boolean z9 = xl6Var.h;
                            int i18 = xl6Var.k;
                            t02 t02Var = xl6Var.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ys1Var.k((int) j16);
                            String str = t02Var.t;
                            String str2 = t02Var.t;
                            boolean equals2 = Objects.equals(str, "video/avc");
                            int i19 = this.b;
                            if (!equals2) {
                                if (!Objects.equals(str, "video/hevc")) {
                                    equals = Objects.equals(str, "video/apv");
                                }
                            }
                            if (equals) {
                                c = 1;
                            } else {
                                c = 1;
                                this.w = true;
                            }
                            if (i18 == 0) {
                                t02 t02Var2 = ex3Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        b50.b(sr4Var2, i17);
                                        fm6Var.sampleData(sr4Var2, 7);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (t02Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            sr4Var2.K(4);
                                            ys1Var.a(0, 4, sr4Var2.a);
                                            ys1Var.j();
                                            jx3 jx3Var = new jx3();
                                            if (jx3Var.a(sr4Var2.m()) && !Objects.equals(t02Var2.t, jx3Var.b)) {
                                                s02 a = t02Var2.a();
                                                String str3 = jx3Var.b;
                                                str3.getClass();
                                                a.s = ev3.n(str3);
                                                t02Var2 = new t02(a);
                                            }
                                            fm6Var.format(t02Var2);
                                            ex3Var2.h = null;
                                        } else if (fj7.e(str2)) {
                                            fm6Var.format(fj7.h(ys1Var, i17, t02Var2));
                                            ex3Var2.h = null;
                                        }
                                    }
                                    if (wn6Var != null) {
                                        wn6Var.c(ys1Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int sampleData = fm6Var.sampleData((j81) ys1Var, i17 - i20, false);
                                    this.t += sampleData;
                                    this.u += sampleData;
                                    this.v -= sampleData;
                                }
                            } else {
                                sr4 sr4Var4 = this.e;
                                byte[] bArr = sr4Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || ok7.e(t02Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = ok7.e(t02Var);
                                            i = i18 + i2;
                                        }
                                        ys1Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        sr4Var4.N(0);
                                        int m = sr4Var4.m();
                                        if (m < 0) {
                                            throw wr4.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        sr4 sr4Var5 = this.d;
                                        sr4Var5.N(0);
                                        fm6Var.sampleData(sr4Var5, 4);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            fm6Var.sampleData(sr4Var4, i2);
                                            this.u += i2;
                                            if (ok7.d(bArr, i2, t02Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int sampleData2 = fm6Var.sampleData((j81) ys1Var, i22, false);
                                        this.t += sampleData2;
                                        this.u += sampleData2;
                                        this.v -= sampleData2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = gm6Var2.f[i16];
                            int i24 = gm6Var2.g[i16];
                            if (!this.w) {
                                i24 |= ConnectionsManager.FileTypeFile;
                            }
                            int i25 = i24;
                            if (wn6Var != null) {
                                wn6Var.b(fm6Var, j17, i25, i23, 0, null);
                                if (i16 + 1 == gm6Var2.b) {
                                    wn6Var.a(fm6Var, null);
                                }
                            } else {
                                fm6Var.sampleMetadata(j17, i25, i23, 0, null);
                            }
                            ex3Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                le6.d();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            gm6 gm6Var3 = (gm6) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = gm6Var3.b;
                            long[] jArr3 = gm6Var3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = gm6Var3.c[i27];
                                if (ys1Var.getPosition() != j18) {
                                    zy4Var.a = j18;
                                    return 1;
                                }
                                int i29 = gm6Var3.d[this.D];
                                sr4Var2.K(i29);
                                ys1Var.readFully(sr4Var2.a, 0, i29);
                                String y = sr4Var2.y(Math.min(sr4Var2.H(), sr4Var2.a()), StandardCharsets.UTF_8);
                                long i0 = et6.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new xd0(i0, i30 < gm6Var3.b ? et6.i0(jArr3[i30]) : et6.i0(gm6Var3.i), false, new cr2(null, y)));
                                this.D++;
                                return 0;
                            }
                            ex3[] ex3VarArr3 = this.G;
                            int length = ex3VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                ex3 ex3Var3 = ex3VarArr3[i31];
                                if (ex3Var3.a.l == gm6Var3.a.a) {
                                    t02 t02Var3 = ex3Var3.h;
                                    t02Var3.getClass();
                                    tu3 tu3Var = t02Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (tu3Var != null) {
                                        z = z4;
                                        pj2 p = sj2.p();
                                        su3[] su3VarArr = tu3Var.a;
                                        int length2 = su3VarArr.length;
                                        while (i5 < length2) {
                                            su3 su3Var2 = su3VarArr[i5];
                                            ex3[] ex3VarArr4 = ex3VarArr3;
                                            int i32 = length;
                                            if (su3.class.isAssignableFrom(su3Var2.getClass())) {
                                                su3Var = (su3) su3.class.cast(su3Var2);
                                            }
                                            su3Var = null;
                                            if (su3Var != null) {
                                                p.c(su3Var);
                                            }
                                            i5++;
                                            ex3VarArr3 = ex3VarArr4;
                                            length = i32;
                                        }
                                        ex3VarArr = ex3VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        ex3VarArr = ex3VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    s02 a2 = t02Var3.a();
                                    a2.l = new tu3(arrayList3);
                                    t02 t02Var4 = new t02(a2);
                                    String str4 = t02Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || fj7.e(str4)) {
                                        ex3Var3.h = t02Var4;
                                    } else {
                                        ex3Var3.c.format(t02Var4);
                                        ex3Var3.h = null;
                                    }
                                } else {
                                    ex3VarArr = ex3VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                ex3VarArr3 = ex3VarArr;
                                length = i4;
                                z4 = z;
                                i5 = 0;
                            }
                            this.C++;
                            this.D = 0;
                            arrayList2.clear();
                            if (this.C == arrayList.size()) {
                                this.n = (byte) 2;
                            }
                            return 0;
                        }
                        rm5 rm5Var = this.i;
                        ArrayList arrayList4 = rm5Var.a;
                        byte b2 = rm5Var.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ys1Var.getLength();
                                    int i33 = rm5Var.c - 20;
                                    sr4 sr4Var6 = new sr4(i33);
                                    ys1Var.readFully(sr4Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        sr4Var6.O(2);
                                        short q = sr4Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            sr4Var = sr4Var6;
                                            arrayList4.add(new qm5((length3 - rm5Var.c) - sr4Var6.o(), sr4Var.o()));
                                        } else {
                                            sr4Var6.O(8);
                                            sr4Var = sr4Var6;
                                        }
                                        i34++;
                                        sr4Var6 = sr4Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        zy4Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        rm5Var.b = (byte) 3;
                                        j4 = ((qm5) arrayList4.get(0)).a;
                                        zy4Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        le6.d();
                                        return 0;
                                    }
                                    long position4 = ys1Var.getPosition();
                                    int length4 = (int) ((ys1Var.getLength() - ys1Var.getPosition()) - rm5Var.c);
                                    sr4 sr4Var7 = new sr4(length4);
                                    ys1Var.readFully(sr4Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        qm5 qm5Var = (qm5) arrayList4.get(i35);
                                        sr4Var7.N((int) (qm5Var.a - position4));
                                        sr4Var7.O(i6);
                                        int o = sr4Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = sr4Var7.y(o, charset);
                                        switch (y2.hashCode()) {
                                            case -1711564334:
                                                if (y2.equals("SlowMotion_Data")) {
                                                    c2 = 0;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1332107749:
                                                if (y2.equals("Super_SlowMotion_Edit_Data")) {
                                                    c2 = 1;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1251387154:
                                                if (y2.equals("Super_SlowMotion_Data")) {
                                                    c2 = 2;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -830665521:
                                                if (y2.equals("Super_SlowMotion_Deflickering_On")) {
                                                    c2 = 3;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1760745220:
                                                if (y2.equals("Super_SlowMotion_BGM")) {
                                                    c2 = 4;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            default:
                                                c2 = 65535;
                                                break;
                                        }
                                        switch (c2) {
                                            case 0:
                                                c3 = 2192;
                                                break;
                                            case 1:
                                                c3 = 2819;
                                                break;
                                            case 2:
                                                c3 = 2816;
                                                break;
                                            case 3:
                                                c3 = 2820;
                                                break;
                                            case 4:
                                                c3 = 2817;
                                                break;
                                            default:
                                                throw wr4.a("Invalid SEF name", null);
                                        }
                                        int i36 = qm5Var.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List f = rm5.e.f(sr4Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < f.size(); i37++) {
                                                List f2 = rm5.d.f((CharSequence) f.get(i37));
                                                if (f2.size() != 3) {
                                                    throw wr4.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new kw5(Long.parseLong((String) f2.get(0)), Long.parseLong((String) f2.get(1)), 1 << (Integer.parseInt((String) f2.get(2)) - 1)));
                                                } catch (NumberFormatException e) {
                                                    throw wr4.a(null, e);
                                                }
                                            }
                                            this.j.add(new lw5(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            le6.d();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    zy4Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                sr4 sr4Var8 = new sr4(8);
                                ys1Var.readFully(sr4Var8.a, 0, 8);
                                rm5Var.c = sr4Var8.o() + 8;
                                if (sr4Var8.m() != 1397048916) {
                                    zy4Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ys1Var.getPosition() - (rm5Var.c - 12);
                                    zy4Var.a = position;
                                    rm5Var.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ys1Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            zy4Var.a = j19;
                            i3 = 1;
                            rm5Var.b = (byte) 1;
                            j2 = j19;
                            j3 = 0;
                        }
                        if (j2 == j3) {
                            this.n = (byte) 0;
                            this.q = 0;
                            return i3;
                        }
                    }
                } else {
                    int i38 = this.q;
                    sr4 sr4Var9 = this.g;
                    if (i38 == 0) {
                        if (!ys1Var.c(sr4Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        sr4Var9.N(0);
                        this.p = sr4Var9.C();
                        this.o = sr4Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ys1Var.readFully(sr4Var9.a, 8, 8);
                        this.q += 8;
                        this.p = sr4Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ys1Var.getLength();
                        if (length6 == -1 && (ax3Var = (ax3) arrayDeque.peek()) != null) {
                            length6 = ax3Var.c;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - ys1Var.getPosition()) + this.q;
                        }
                    }
                    long j21 = this.p;
                    int i39 = this.q;
                    long j22 = i39;
                    if (j21 < j22) {
                        if (this.o != 1718773093 || i39 != 8) {
                            break;
                        }
                        this.p = j22;
                    }
                    int i40 = this.o;
                    if (i40 == 1836019574 || i40 == 1953653099 || i40 == 1835297121 || i40 == 1835626086 || i40 == 1937007212 || i40 == 1701082227 || i40 == 1835365473 || i40 == 1635284069 || i40 == 1953654118) {
                        long position5 = ys1Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            sr4Var2.K(8);
                            ys1Var.a(0, 8, sr4Var2.a);
                            z30.a(sr4Var2);
                            ys1Var.k(sr4Var2.b);
                            ys1Var.j();
                        }
                        arrayDeque.push(new ax3(this.o, j25));
                        if (this.p == this.q) {
                            a(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        wy8.p(i39 == 8);
                        wy8.p(this.p <= 2147483647L);
                        sr4 sr4Var10 = new sr4((int) this.p);
                        System.arraycopy(sr4Var9.a, 0, sr4Var10.a, 0, 8);
                        this.r = sr4Var10;
                        this.n = (byte) 1;
                    } else {
                        this.r = null;
                        this.n = (byte) 1;
                    }
                }
            }
        }
        return -1;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            } else {
                rm5 rm5Var = this.i;
                rm5Var.a.clear();
                rm5Var.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (ex3 ex3Var : this.G) {
            gm6 gm6Var = ex3Var.b;
            int a = gm6Var.a(j2);
            if (a == -1) {
                a = gm6Var.b(j2);
            }
            ex3Var.g = a;
            wn6 wn6Var = ex3Var.d;
            if (wn6Var != null) {
                wn6Var.b = false;
                wn6Var.c = 0;
            }
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        gb5 gb5Var;
        uw5 a = jm7.a(ys1Var, false);
        if (a != null) {
            gb5Var = sj2.u(a);
        } else {
            qj2 qj2Var = sj2.b;
            gb5Var = gb5.e;
        }
        this.m = gb5Var;
        return a == null;
    }

    @Override // xs1
    public final void release() {
    }
}
