package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class t02 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String K0;
    public static final String L0;
    public static final String M0;
    public static final String N0;
    public static final String O0;
    public static final t02 Z = new t02(new s02());
    public static final String a0 = "0";
    public static final String b0 = "1";
    public static final String c0 = "2";
    public static final String d0 = "3";
    public static final String e0 = "4";
    public static final String f0 = "5";
    public static final String g0 = "6";
    public static final String h0 = "7";
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final float F;
    public final int G;
    public final boolean H;
    public final float I;
    public final byte[] J;
    public final int K;
    public final xv0 L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public int Y;
    public final String a;
    public final String b;
    public final sj2 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final tu3 m;
    public final String n;
    public boolean o;
    public long p;
    public int q;
    public String r;
    public final String s;
    public final String t;
    public final int u;
    public final int v;
    public final List w;
    public final bl1 x;
    public final long y;
    public final boolean z;

    static {
        String str = et6.a;
        i0 = "9";
        j0 = "a";
        k0 = "b";
        l0 = "c";
        m0 = "d";
        n0 = "e";
        o0 = "f";
        p0 = "g";
        q0 = "h";
        r0 = "i";
        s0 = "j";
        t0 = "k";
        u0 = "l";
        v0 = "m";
        w0 = "n";
        x0 = "o";
        y0 = "p";
        z0 = "q";
        A0 = "r";
        B0 = "s";
        C0 = "t";
        D0 = "u";
        E0 = "v";
        F0 = "w";
        G0 = "x";
        H0 = "y";
        I0 = "z";
        J0 = "10";
        K0 = "11";
        L0 = "12";
        M0 = "13";
        N0 = "14";
        O0 = "15";
    }

    public t02(s02 s02Var) {
        boolean z;
        String str;
        this.a = s02Var.a;
        String U = et6.U(s02Var.d);
        this.d = U;
        if (s02Var.c.isEmpty() && s02Var.b != null) {
            this.c = sj2.u(new cr2(U, s02Var.b));
            this.b = s02Var.b;
        } else if (s02Var.c.isEmpty() || s02Var.b != null) {
            if (!s02Var.c.isEmpty() || s02Var.b != null) {
                for (int i = 0; i < s02Var.c.size(); i++) {
                    if (!((cr2) s02Var.c.get(i)).b.equals(s02Var.b)) {
                    }
                }
                z = false;
                wy8.p(z);
                this.c = s02Var.c;
                this.b = s02Var.b;
            }
            z = true;
            wy8.p(z);
            this.c = s02Var.c;
            this.b = s02Var.b;
        } else {
            sj2 sj2Var = s02Var.c;
            this.c = sj2Var;
            int size = sj2Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((cr2) sj2Var.get(0)).b;
                    break;
                }
                Object obj = sj2Var.get(i2);
                i2++;
                cr2 cr2Var = (cr2) obj;
                if (TextUtils.equals(cr2Var.a, U)) {
                    str = cr2Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = s02Var.e;
        wy8.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", s02Var.h == 0 || (s02Var.f & 32768) != 0);
        this.f = s02Var.f;
        this.g = s02Var.g;
        this.h = s02Var.h;
        int i3 = s02Var.i;
        this.i = i3;
        int i4 = s02Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = s02Var.k;
        this.m = s02Var.l;
        this.n = s02Var.m;
        this.o = s02Var.n;
        this.p = s02Var.o;
        this.q = s02Var.q;
        this.r = s02Var.p;
        this.s = s02Var.r;
        this.t = s02Var.s;
        this.u = s02Var.t;
        this.v = s02Var.u;
        List list = s02Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        bl1 bl1Var = s02Var.w;
        this.x = bl1Var;
        this.y = s02Var.x;
        this.z = s02Var.y;
        this.A = s02Var.z;
        this.B = s02Var.A;
        this.C = s02Var.B;
        this.D = s02Var.C;
        this.E = s02Var.D;
        this.F = s02Var.E;
        int i5 = s02Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = s02Var.G;
        float f = s02Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = s02Var.I;
        this.K = s02Var.J;
        this.L = s02Var.K;
        this.M = s02Var.L;
        int i6 = s02Var.M;
        this.N = i6;
        int i7 = s02Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                le6.f(e19.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = s02Var.O;
        this.Q = s02Var.P;
        int i8 = s02Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = s02Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = s02Var.S;
        this.U = s02Var.T;
        this.V = s02Var.U;
        this.W = s02Var.V;
        int i10 = s02Var.W;
        if (i10 != 0 || bl1Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String c(t02 t02Var) {
        float f;
        int i;
        String str;
        String str2;
        float f2;
        if (t02Var == null) {
            return "null";
        }
        int i2 = t02Var.e;
        sj2 sj2Var = t02Var.c;
        String str3 = t02Var.d;
        int i3 = t02Var.P;
        int i4 = t02Var.O;
        int i5 = t02Var.N;
        int i6 = t02Var.M;
        int i7 = t02Var.G;
        float f3 = t02Var.F;
        int i8 = t02Var.C;
        xv0 xv0Var = t02Var.L;
        float f4 = t02Var.I;
        int i9 = t02Var.E;
        int i10 = t02Var.D;
        int i11 = t02Var.B;
        int i12 = t02Var.A;
        bl1 bl1Var = t02Var.x;
        String str4 = t02Var.l;
        float f5 = t02Var.g;
        int i13 = t02Var.k;
        String str5 = t02Var.n;
        String str6 = t02Var.s;
        int i14 = t02Var.f;
        gp2 gp2Var = new gp2(String.valueOf(','), (byte) 0);
        StringBuilder n = nv1.n("id=");
        n.append(t02Var.a);
        n.append(", mimeType=");
        n.append(t02Var.t);
        if (str6 != null) {
            n.append(", container=");
            n.append(str6);
        }
        if (str5 != null) {
            n.append(", primaryGroupId=");
            n.append(str5);
        }
        if (i13 != -1) {
            n.append(", bitrate=");
            n.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            n.append(", selectionPriority=");
            n.append(f5);
        }
        if (str4 != null) {
            n.append(", codecs=");
            n.append(str4);
        }
        if (bl1Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < bl1Var.d) {
                UUID uuid = bl1Var.a[i15].b;
                if (uuid.equals(u60.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(u60.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(u60.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(u60.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(u60.b)) {
                    linkedHashSet.add("universal");
                } else {
                    f2 = f6;
                    linkedHashSet.add("unknown (" + uuid + ")");
                    i15++;
                    f6 = f2;
                }
                f2 = f6;
                i15++;
                f6 = f2;
            }
            f = f6;
            n.append(", drm=[");
            gp2Var.c(n, linkedHashSet.iterator());
            n.append(']');
        } else {
            f = -1.0f;
        }
        if (i12 != -1 && i11 != -1) {
            n.append(", res=");
            n.append(i12);
            n.append("x");
            n.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            n.append(", decRes=");
            n.append(i10);
            n.append("x");
            n.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            n.append(", par=");
            Object[] objArr = {Float.valueOf(f4)};
            String str7 = et6.a;
            n.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (xv0Var != null) {
            int i16 = xv0Var.f;
            int i17 = xv0Var.e;
            if ((i17 != -1 && i16 != -1) || xv0Var.d()) {
                n.append(", color=");
                if (xv0Var.d()) {
                    String b = xv0.b(xv0Var.a);
                    String a = xv0.a(xv0Var.b);
                    String c = xv0.c(xv0Var.c);
                    String str8 = et6.a;
                    Locale locale = Locale.US;
                    str2 = w80.l(b, "/", a, "/", c);
                } else {
                    str2 = "NA/NA/NA";
                }
                n.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : nv1.i(i17, i16, "/")));
            }
        }
        if (i8 != -1) {
            n.append(", pixelFormat=");
            n.append(i8);
        }
        if (f3 != f) {
            n.append(", fps=");
            n.append(f3);
        }
        if (i7 != 0) {
            n.append(", rotation=");
            n.append(i7);
        }
        if (t02Var.H) {
            n.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            n.append(", maxSubLayers=");
            n.append(i6);
        }
        if (i5 != -1) {
            n.append(", channels=");
            n.append(i5);
        }
        if (i4 != -1) {
            n.append(", channel_mask=");
            n.append(i4);
        }
        if (i3 != -1) {
            n.append(", sample_rate=");
            n.append(i3);
        }
        if (str3 != null) {
            n.append(", language=");
            n.append(str3);
        }
        if (!sj2Var.isEmpty()) {
            n.append(", labels=[");
            gp2Var.c(n, ut8.b(sj2Var, new m50((byte) 7)).iterator());
            n.append("]");
        }
        if (i2 != 0) {
            n.append(", selectionFlags=[");
            String str9 = et6.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            gp2Var.c(n, arrayList.iterator());
            n.append("]");
        }
        if (i14 != 0) {
            n.append(", roleFlags=[");
            String str10 = et6.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & FontInfo.NUMBER_OF_CHAR_CODES) != 0) {
                arrayList2.add("sign");
            }
            if ((i & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & ConnectionsManager.RequestFlagListenAfterCancel) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            gp2Var.c(n, arrayList2.iterator());
            n.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            n.append(", auxiliaryTrackType=");
            int i18 = t02Var.h;
            String str11 = et6.a;
            if (i18 == 0) {
                str = "undefined";
            } else if (i18 == 1) {
                str = "original";
            } else if (i18 == 2) {
                str = "depth-linear";
            } else if (i18 == 3) {
                str = "depth-inverse";
            } else {
                if (i18 != 4) {
                    le6.f("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            n.append(str);
        }
        return n.toString();
    }

    public final s02 a() {
        s02 s02Var = new s02();
        s02Var.a = this.a;
        s02Var.b = this.b;
        s02Var.c = this.c;
        s02Var.d = this.d;
        s02Var.e = this.e;
        s02Var.f = this.f;
        s02Var.g = this.g;
        s02Var.i = this.i;
        s02Var.j = this.j;
        s02Var.k = this.l;
        s02Var.l = this.m;
        s02Var.m = this.n;
        s02Var.r = this.s;
        s02Var.s = this.t;
        s02Var.t = this.u;
        s02Var.u = this.v;
        s02Var.v = this.w;
        s02Var.w = this.x;
        s02Var.x = this.y;
        s02Var.y = this.z;
        s02Var.z = this.A;
        s02Var.A = this.B;
        s02Var.B = this.C;
        s02Var.C = this.D;
        s02Var.D = this.E;
        s02Var.E = this.F;
        s02Var.F = this.G;
        s02Var.G = this.H;
        s02Var.H = this.I;
        s02Var.I = this.J;
        s02Var.J = this.K;
        s02Var.K = this.L;
        s02Var.L = this.M;
        s02Var.M = this.N;
        s02Var.N = this.O;
        s02Var.O = this.P;
        s02Var.P = this.Q;
        s02Var.Q = this.R;
        s02Var.R = this.S;
        s02Var.S = this.T;
        s02Var.T = this.U;
        s02Var.U = this.V;
        s02Var.V = this.W;
        s02Var.W = this.X;
        s02Var.n = this.o;
        s02Var.o = this.p;
        s02Var.q = this.q;
        s02Var.p = this.r;
        return s02Var;
    }

    public final boolean b(t02 t02Var) {
        List list = this.w;
        if (list.size() != t02Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) t02Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final t02 d(t02 t02Var) {
        String str;
        sj2 sj2Var;
        String str2;
        int i;
        float f;
        if (this == t02Var) {
            return this;
        }
        int h = ev3.h(this.t);
        String str3 = t02Var.a;
        float f2 = t02Var.g;
        int i2 = t02Var.V;
        int i3 = t02Var.W;
        String str4 = t02Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        sj2 sj2Var2 = (!t02Var.c.isEmpty() ? t02Var : this).c;
        if ((h != 3 && h != 1) || (str = t02Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = t02Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = t02Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = et6.w(h, t02Var.l);
            if (et6.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = t02Var.n;
        }
        tu3 tu3Var = t02Var.m;
        tu3 tu3Var2 = this.m;
        if (tu3Var2 != null) {
            tu3Var = tu3Var2.b(tu3Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            sj2Var = sj2Var2;
            if (h == 2) {
                f3 = t02Var.F;
            }
        } else {
            sj2Var = sj2Var2;
        }
        int i6 = this.e | t02Var.e;
        int i7 = this.f | t02Var.f;
        bl1 bl1Var = t02Var.x;
        ArrayList arrayList = new ArrayList();
        if (bl1Var != null) {
            String str7 = bl1Var.c;
            al1[] al1VarArr = bl1Var.a;
            int length = al1VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                al1 al1Var = al1VarArr[i9];
                int i10 = length;
                if (al1Var.e != null) {
                    arrayList.add(al1Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        bl1 bl1Var2 = this.x;
        if (bl1Var2 != null) {
            if (str2 == null) {
                str2 = bl1Var2.c;
            }
            int size = arrayList.size();
            al1[] al1VarArr2 = bl1Var2.a;
            String str8 = str2;
            int length2 = al1VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                al1 al1Var2 = al1VarArr2[i12];
                int i13 = length2;
                if (al1Var2.e != null) {
                    UUID uuid = al1Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(al1Var2);
                            break;
                        }
                        i = size;
                        if (!((al1) arrayList.get(i14)).b.equals(uuid)) {
                            i14++;
                            size = i;
                        }
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        bl1 bl1Var3 = arrayList.isEmpty() ? null : new bl1(str2, arrayList);
        s02 a = a();
        a.a = str3;
        a.b = str4;
        a.c = sj2.q(sj2Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = tu3Var;
        a.m = str6;
        a.w = bl1Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new t02(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || t02.class != obj.getClass()) {
            return false;
        }
        t02 t02Var = (t02) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = t02Var.Y) == 0 || i2 == i) && this.e == t02Var.e && this.f == t02Var.f && this.h == t02Var.h && this.i == t02Var.i && this.j == t02Var.j && this.u == t02Var.u && this.y == t02Var.y && this.A == t02Var.A && this.B == t02Var.B && this.C == t02Var.C && this.D == t02Var.D && this.E == t02Var.E && this.G == t02Var.G && this.H == t02Var.H && this.K == t02Var.K && this.M == t02Var.M && this.N == t02Var.N && this.O == t02Var.O && this.P == t02Var.P && this.Q == t02Var.Q && this.R == t02Var.R && this.S == t02Var.S && this.T == t02Var.T && this.V == t02Var.V && this.W == t02Var.W && this.X == t02Var.X && Float.compare(this.F, t02Var.F) == 0 && Float.compare(this.g, t02Var.g) == 0 && Float.compare(this.I, t02Var.I) == 0 && Objects.equals(this.a, t02Var.a) && Objects.equals(this.b, t02Var.b) && this.c.equals(t02Var.c) && Objects.equals(this.l, t02Var.l) && Objects.equals(this.n, t02Var.n) && Objects.equals(this.s, t02Var.s) && Objects.equals(this.t, t02Var.t) && Objects.equals(this.d, t02Var.d) && Arrays.equals(this.J, t02Var.J) && Objects.equals(this.m, t02Var.m) && Objects.equals(this.L, t02Var.L) && Objects.equals(this.x, t02Var.x) && b(t02Var);
    }

    public final int hashCode() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int floatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int hashCode3 = (floatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        tu3 tu3Var = this.m;
        int hashCode4 = (hashCode3 + (tu3Var == null ? 0 : tu3Var.hashCode())) * 961;
        String str5 = this.n;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.t;
        int floatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.I) + ((((((Float.floatToIntBits(this.F) + ((((((((((((((((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.u) * 31) + ((int) this.y)) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31)) * 31) + this.G) * 31) + (this.H ? 1 : 0)) * 31)) * 31) + this.K) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.Q) * 31) + this.R) * 31) + this.S) * 31) + this.T) * 31) + this.V) * 31) + this.W) * 31) + this.X;
        this.Y = floatToIntBits2;
        return floatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.A);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.F);
        sb.append(", ");
        sb.append(this.L);
        sb.append("], [");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(", ");
        return rq5.p(this.P, "])", sb);
    }
}
