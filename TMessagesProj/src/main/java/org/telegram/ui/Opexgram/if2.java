package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Objects;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class if2 extends j83 {
    public static final AtomicInteger Y = new AtomicInteger();
    public final boolean E;
    public final boolean F;
    public final qg6 G;
    public final hc1 H;
    public final List I;
    public final bl1 J;
    public final li2 K;
    public final sr4 L;
    public final boolean M;
    public final boolean N;
    public n50 O;
    public jg2 P;
    public int Q;
    public boolean R;
    public volatile boolean S;
    public boolean T;
    public gb5 U;
    public boolean V;
    public long W;
    public boolean X;
    public final int r;
    public final int s;
    public final Uri t;
    public final boolean v;
    public final int w;
    public final s81 x;
    public final y81 y;
    public final n50 z;

    public if2(hc1 hc1Var, s81 s81Var, y81 y81Var, t02 t02Var, boolean z, s81 s81Var2, y81 y81Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, qg6 qg6Var, bl1 bl1Var, n50 n50Var, li2 li2Var, sr4 sr4Var, boolean z6, boolean z7, ey4 ey4Var, String str) {
        super(s81Var, y81Var, t02Var, i, obj, j, j2, j3, str);
        this.M = z;
        this.w = i2;
        this.W = z3 ? j2 - j : -9223372036854775807L;
        this.s = i3;
        this.y = y81Var2;
        this.x = s81Var2;
        this.R = y81Var2 != null;
        this.N = z2;
        this.t = uri;
        this.E = z5;
        this.G = qg6Var;
        this.F = z4;
        this.H = hc1Var;
        this.I = list;
        this.J = bl1Var;
        this.z = n50Var;
        this.K = li2Var;
        this.L = sr4Var;
        this.X = z6;
        this.v = z7;
        qj2 qj2Var = sj2.b;
        this.U = gb5.e;
        this.r = Y.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (qv7.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public final void c(s81 s81Var, y81 y81Var, boolean z) {
        y81 b;
        boolean z2;
        int i = this.Q;
        if (z) {
            z2 = i != 0;
            b = y81Var;
        } else {
            b = y81Var.b(i);
            z2 = false;
        }
        try {
            bc1 g = g(s81Var, b);
            if (z2) {
                g.e(this.Q, false);
            }
            while (!this.S && ((xs1) this.O.b).read(g, n50.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & 16384) == 0) {
                            long j = y81Var.f;
                            if (j != -1 && g.d >= y81Var.e + j) {
                                throw wr4.a(null, e);
                            }
                            throw e;
                        }
                        ((xs1) this.O.b).seek(0L, 0L);
                    }
                } finally {
                    this.Q = (int) (g.d - y81Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            q38.a(s81Var);
            throw th;
        }
        q38.a(s81Var);
    }

    public final int e(int i) {
        wy8.p(!this.X);
        gb5 gb5Var = this.U;
        if (i >= gb5Var.d) {
            return 0;
        }
        return ((Integer) gb5Var.get(i)).intValue();
    }

    public final boolean f() {
        return this.W != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:109|(2:111|(2:113|(2:115|(2:117|(7:119|(2:121|(1:123)(1:150))(7:151|(1:153)(1:167)|154|155|(4:157|(1:159)|160|(1:162))(1:166)|(1:164)|165)|124|125|126|127|(2:142|143)(3:129|(2:139|140)|138))(5:168|(1:170)(1:176)|171|(1:173)|174))(1:177))(1:178))(1:179))(1:180)|175|124|125|126|127|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x033a, code lost:

        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0335, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0336, code lost:

        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0339, code lost:

        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x009a, code lost:

        if (((r05) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0340 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v4, types: [xs1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, xs1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bc1 g(s81 s81Var, y81 y81Var) {
        int i;
        bc1 bc1Var;
        long j;
        long j2;
        long j3;
        long j4;
        n50 n50Var;
        n50 n50Var2;
        int i2;
        int i3;
        t02 t02Var;
        int i4;
        ArrayList arrayList;
        int i5;
        xs1 b3Var;
        bc1 r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        boolean r30;
        xs1 ww3Var;
        su3 su3Var;
        long j5 = this.h;
        qg6 qg6Var = this.G;
        long open = s81Var.open(y81Var);
        try {
            qg6Var.h(j5, this.E);
            bc1 bc1Var2 = new bc1(s81Var, y81Var.e, open);
            int i9 = 0;
            if (this.O == null) {
                sr4 sr4Var = this.L;
                bc1Var2.f = 0;
                try {
                    sr4Var.K(10);
                    bc1Var2.f(sr4Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    bc1Var = null;
                    j = -9223372036854775807L;
                }
                if (sr4Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    bc1Var = null;
                    j = -9223372036854775807L;
                } else {
                    sr4Var.O(3);
                    int z2 = sr4Var.z();
                    int i10 = z2 + 10;
                    bc1Var = null;
                    byte[] bArr = sr4Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        sr4Var.K(i10);
                        System.arraycopy(bArr, 0, sr4Var.a, 0, 10);
                    }
                    bc1Var2.f(sr4Var.a, 10, z2, false);
                    tu3 c = this.K.c(z2, sr4Var.a);
                    if (c != null) {
                        su3[] su3VarArr = c.a;
                        int length = su3VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                su3Var = null;
                                break;
                            }
                            su3 su3Var2 = su3VarArr[i11];
                            if (r05.class.isAssignableFrom(su3Var2.getClass())) {
                                su3Var = (su3) r05.class.cast(su3Var2);
                            }
                            su3Var = null;
                            if (su3Var != null) {
                                break;
                            }
                            i11++;
                        }
                        r05 r05Var = (r05) su3Var;
                        if (r05Var != null) {
                            System.arraycopy(r05Var.c, 0, sr4Var.a, 0, 8);
                            sr4Var.N(0);
                            sr4Var.M(8);
                            j2 = sr4Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                bc1Var2.f = 0;
                n50 n50Var3 = this.z;
                if (n50Var3 != null) {
                    qg6 qg6Var2 = (qg6) n50Var3.d;
                    xs1 xs1Var = (xs1) n50Var3.b;
                    xs1 underlyingImplementation = xs1Var.getUnderlyingImplementation();
                    wy8.p(!((underlyingImplementation instanceof zn6) || (underlyingImplementation instanceof k32)));
                    boolean z3 = xs1Var.getUnderlyingImplementation() == xs1Var;
                    Class<?> cls = xs1Var.getClass();
                    if (!z3) {
                        le6.f(e19.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return bc1Var;
                    }
                    if (xs1Var instanceof r57) {
                        ww3Var = new r57(((t02) n50Var3.c).d, qg6Var2, (do9) n50Var3.e, n50Var3.a);
                    } else if (xs1Var instanceof f7) {
                        ww3Var = new f7(0);
                    } else if (xs1Var instanceof b3) {
                        ww3Var = new b3();
                    } else if (xs1Var instanceof d3) {
                        ww3Var = new d3();
                    } else {
                        if (!(xs1Var instanceof ww3)) {
                            le6.f("Unexpected extractor type for recreation: ".concat(xs1Var.getClass().getSimpleName()));
                            return bc1Var;
                        }
                        ww3Var = new ww3(0);
                    }
                    n50Var2 = new n50(ww3Var, (t02) n50Var3.c, qg6Var2, (do9) n50Var3.e, n50Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = y81Var.a;
                    Map responseHeaders = s81Var.getResponseHeaders();
                    hc1 hc1Var = this.H;
                    hc1Var.getClass();
                    t02 t02Var2 = this.d;
                    int a = kn8.a(t02Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a2 = kn8.a((list == null || list.isEmpty()) ? bc1Var : (String) list.get(0));
                    int b = kn8.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    hc1.c(a, arrayList2);
                    hc1.c(a2, arrayList2);
                    hc1.c(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        hc1.c(hc1.d[i12], arrayList2);
                        i12++;
                    }
                    bc1Var2.f = 0;
                    int i14 = 0;
                    bc1 bc1Var3 = bc1Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            bc1Var3.getClass();
                            n50Var = new n50(bc1Var3, t02Var2, qg6Var, (do9) hc1Var.c, hc1Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a2;
                            i3 = intValue;
                            t02Var = t02Var2;
                            i4 = a;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            b3Var = new b3();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a2;
                            i3 = intValue;
                            t02Var = t02Var2;
                            i4 = a;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            b3Var = new d3();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a2;
                            i3 = intValue;
                            t02Var = t02Var2;
                            i4 = a;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            b3Var = new f7(0);
                        } else if (intValue != 7) {
                            List list2 = this.I;
                            ua6 ua6Var = ua6.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a2;
                                    ua6 ua6Var2 = (do9) hc1Var.c;
                                    boolean z4 = hc1Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        s02 s02Var = new s02();
                                        s02Var.s = ev3.n("application/cea-608");
                                        list2 = Collections.singletonList(new t02(s02Var));
                                        i8 = 16;
                                    }
                                    String str = t02Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (ev3.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (ev3.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        ua6Var = ua6Var2;
                                    }
                                    arrayList = arrayList2;
                                    t02Var = t02Var2;
                                    i5 = i14;
                                    j4 = 0;
                                    i4 = a;
                                    i2 = i15;
                                    qg6 qg6Var3 = qg6Var;
                                    i3 = intValue;
                                    r5 = new zn6(2, r30 ^ 1, ua6Var, qg6Var3, new i8(i8, list2));
                                    qg6Var = qg6Var3;
                                } else if (intValue != 13) {
                                    i2 = a2;
                                    i3 = intValue;
                                    t02Var = t02Var2;
                                    i4 = a;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = bc1Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    t02Var = t02Var2;
                                    i4 = a;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new r57(t02Var2.d, qg6Var, (do9) hc1Var.c, hc1Var.a);
                                    i2 = a2;
                                }
                                r5.getClass();
                                z = r5.sniff(bc1Var2);
                                int i16 = 0;
                                bc1Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    n50Var = new n50(r5, t02Var, qg6Var, (do9) hc1Var.c, hc1Var.a);
                                    break;
                                }
                                int i17 = i16;
                                t02Var2 = t02Var;
                                if (bc1Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    bc1Var3 = r5;
                                }
                                a = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a2 = i2;
                                j5 = j3;
                            } else {
                                i2 = a2;
                                t02Var = t02Var2;
                                i4 = a;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                ua6 ua6Var3 = (do9) hc1Var.c;
                                boolean z6 = hc1Var.a;
                                byte b2 = hc1Var.b;
                                if (z6) {
                                    ua6Var = ua6Var3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int a3 = i7 | k32.a(b2);
                                if (list3 == null) {
                                    qj2 qj2Var = sj2.b;
                                    list3 = gb5.e;
                                }
                                i3 = intValue;
                                b3Var = new k32(ua6Var, a3, qg6Var, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a2;
                            i3 = intValue;
                            t02Var = t02Var2;
                            i4 = a;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            b3Var = new ww3(0, 0L);
                        }
                        r5 = b3Var;
                        r5.getClass();
                        z = r5.sniff(bc1Var2);
                        int i162 = 0;
                        bc1Var2.f = 0;
                        if (!z) {
                        }
                    }
                    n50Var2 = n50Var;
                }
                n50 n50Var4 = n50Var2;
                this.O = n50Var4;
                xs1 underlyingImplementation2 = ((xs1) n50Var4.b).getUnderlyingImplementation();
                if ((underlyingImplementation2 instanceof f7) || (underlyingImplementation2 instanceof b3) || (underlyingImplementation2 instanceof d3) || (underlyingImplementation2 instanceof ww3)) {
                    jg2 jg2Var = this.P;
                    long b3 = j2 != j ? qg6Var.b(j2) : j3;
                    if (jg2Var.i0 != b3) {
                        jg2Var.i0 = b3;
                        ig2[] ig2VarArr = jg2Var.H;
                        int length2 = ig2VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ig2 ig2Var = ig2VarArr[i18];
                            if (ig2Var.I != b3) {
                                ig2Var.I = b3;
                                ig2Var.C = true;
                            }
                        }
                    }
                } else {
                    jg2 jg2Var2 = this.P;
                    if (jg2Var2.i0 != j4) {
                        jg2Var2.i0 = j4;
                        ig2[] ig2VarArr2 = jg2Var2.H;
                        int length3 = ig2VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ig2 ig2Var2 = ig2VarArr2[i19];
                            if (ig2Var2.I != j4) {
                                ig2Var2.I = j4;
                                ig2Var2.C = true;
                            }
                        }
                    }
                }
                this.P.J.clear();
                ((xs1) this.O.b).init(this.P);
            } else {
                i = 0;
            }
            jg2 jg2Var3 = this.P;
            bl1 bl1Var = jg2Var3.j0;
            bl1 bl1Var2 = this.J;
            if (!Objects.equals(bl1Var, bl1Var2)) {
                jg2Var3.j0 = bl1Var2;
                int i20 = i;
                while (true) {
                    ig2[] ig2VarArr3 = jg2Var3.H;
                    if (i20 >= ig2VarArr3.length) {
                        break;
                    }
                    if (jg2Var3.a0[i20]) {
                        ig2 ig2Var3 = ig2VarArr3[i20];
                        ig2Var3.L = bl1Var2;
                        ig2Var3.C = true;
                    }
                    i20++;
                }
            }
            return bc1Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }

    @Override // qy2
    public final void j() {
        this.S = true;
    }

    @Override // qy2
    public final void load() {
        n50 n50Var;
        this.P.getClass();
        if (this.O == null && (n50Var = this.z) != null) {
            xs1 underlyingImplementation = ((xs1) n50Var.b).getUnderlyingImplementation();
            if ((underlyingImplementation instanceof zn6) || (underlyingImplementation instanceof k32)) {
                this.O = this.z;
                this.R = false;
            }
        }
        y81 y81Var = this.y;
        s81 s81Var = this.x;
        if (this.R) {
            s81Var.getClass();
            y81Var.getClass();
            c(s81Var, y81Var, this.N);
            this.Q = 0;
            this.R = false;
        }
        if (this.S) {
            return;
        }
        if (!this.F) {
            c(this.n, this.b, this.M);
        }
        this.T = !this.S;
    }
}
