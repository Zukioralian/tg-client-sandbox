package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;

public final class he3 {
    public static final he3 M = new he3(new fe3());
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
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
    public final CharSequence A;
    public final CharSequence B;
    public final CharSequence C;
    public final CharSequence D;
    public final Integer E;
    public final Integer F;
    public final CharSequence G;
    public final CharSequence H;
    public final CharSequence I;
    public final Integer J;
    public final Bundle K;
    public final sj2 L;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final f85 i;
    public final f85 j;
    public final byte[] k;
    public i50 l;
    public final Integer m;
    public final Uri n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Boolean r;
    public final Boolean s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    static {
        String str = et6.a;
        N = "0";
        O = "1";
        P = "2";
        Q = "3";
        R = "4";
        S = "5";
        T = "6";
        U = "8";
        V = "9";
        W = "a";
        X = "b";
        Y = "c";
        Z = "d";
        a0 = "e";
        b0 = "f";
        c0 = "g";
        d0 = "h";
        e0 = "i";
        f0 = "j";
        g0 = "k";
        h0 = "l";
        i0 = "m";
        j0 = "n";
        k0 = "o";
        l0 = "p";
        m0 = "q";
        n0 = "r";
        o0 = "s";
        p0 = "t";
        q0 = "u";
        r0 = "v";
        s0 = "w";
        t0 = "x";
        u0 = "y";
        v0 = "z";
        w0 = "rs";
    }

    public he3(fe3 fe3Var) {
        Boolean bool = fe3Var.r;
        Integer num = fe3Var.q;
        Integer num2 = fe3Var.I;
        int i = 1;
        int i2 = 0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                num = -1;
            } else if (num == null || num.intValue() == -1) {
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        case 16:
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        case 31:
                        case 32:
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                            break;
                        case 20:
                        case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                        case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                        case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                        case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                            i = 5;
                            break;
                        case Maneuver.TYPE_FORK_LEFT /* 25 */:
                            i = 6;
                            break;
                    }
                    i2 = i;
                }
                num = Integer.valueOf(i2);
            }
        } else if (num != null) {
            boolean z = num.intValue() != -1;
            bool = Boolean.valueOf(z);
            if (z && num2 == null) {
                switch (num.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                num2 = Integer.valueOf(i2);
            }
        }
        this.a = fe3Var.a;
        this.b = fe3Var.b;
        this.c = fe3Var.c;
        this.d = fe3Var.d;
        this.e = fe3Var.e;
        this.f = fe3Var.f;
        this.g = fe3Var.g;
        this.h = fe3Var.h;
        this.i = fe3Var.i;
        this.j = fe3Var.j;
        this.k = fe3Var.k;
        this.l = fe3Var.l;
        this.m = fe3Var.m;
        this.n = fe3Var.n;
        this.o = fe3Var.o;
        this.p = fe3Var.p;
        this.q = num;
        this.r = bool;
        this.s = fe3Var.s;
        Integer num3 = fe3Var.t;
        this.t = num3;
        this.u = num3;
        this.v = fe3Var.u;
        this.w = fe3Var.v;
        this.x = fe3Var.w;
        this.y = fe3Var.x;
        this.z = fe3Var.y;
        this.A = fe3Var.z;
        this.B = fe3Var.A;
        this.C = fe3Var.B;
        this.D = fe3Var.C;
        this.E = fe3Var.D;
        this.F = fe3Var.E;
        this.G = fe3Var.F;
        this.H = fe3Var.G;
        this.I = fe3Var.H;
        this.J = num2;
        this.L = fe3Var.K;
        this.K = fe3Var.J;
    }

    public static he3 b(int i, Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        fe3 fe3Var = new fe3();
        fe3Var.a = bundle.getCharSequence(N);
        fe3Var.b = bundle.getCharSequence(O);
        fe3Var.c = bundle.getCharSequence(P);
        fe3Var.d = bundle.getCharSequence(Q);
        fe3Var.e = bundle.getCharSequence(R);
        fe3Var.f = bundle.getCharSequence(S);
        fe3Var.g = bundle.getCharSequence(T);
        fe3Var.n = (Uri) bundle.getParcelable(X);
        fe3Var.z = bundle.getCharSequence(i0);
        fe3Var.A = bundle.getCharSequence(j0);
        fe3Var.B = bundle.getCharSequence(k0);
        fe3Var.C = bundle.getCharSequence(v0);
        fe3Var.F = bundle.getCharSequence(n0);
        fe3Var.G = bundle.getCharSequence(o0);
        fe3Var.H = bundle.getCharSequence(q0);
        fe3Var.J = et6.o(bundle.getBundle(w0));
        String str = W;
        if (bundle.containsKey(str)) {
            String str2 = p0;
            byte[] bArr = null;
            Integer valueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(i50.e);
                    if (binder != null) {
                        if (binder instanceof f50) {
                            int i2 = f50.b;
                            bArr = ((f50) binder).a.a;
                        } else if (Build.VERSION.SDK_INT < 27 || (bArr = g50.b(bundle4)) == null) {
                            bArr = h50.a(bundle4);
                        }
                    }
                    fe3Var.b(bArr, valueOf);
                }
            } else {
                fe3Var.b(bundle.getByteArray(str), valueOf);
            }
        }
        String str3 = U;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            fe3Var.i = f85.a(bundle3);
        }
        String str4 = V;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            fe3Var.j = f85.a(bundle2);
        }
        String str5 = t0;
        if (bundle.containsKey(str5)) {
            long j = bundle.getLong(str5);
            Long valueOf2 = Long.valueOf(j);
            wy8.g(j >= 0);
            fe3Var.h = valueOf2;
        }
        String str6 = Y;
        if (bundle.containsKey(str6)) {
            fe3Var.o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = Z;
        if (bundle.containsKey(str7)) {
            fe3Var.p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = a0;
        if (bundle.containsKey(str8)) {
            fe3Var.q = Integer.valueOf(bundle.getInt(str8));
        }
        String str9 = s0;
        if (bundle.containsKey(str9)) {
            fe3Var.r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = b0;
        if (bundle.containsKey(str10)) {
            fe3Var.s = Boolean.valueOf(bundle.getBoolean(str10));
        }
        String str11 = c0;
        if (bundle.containsKey(str11)) {
            fe3Var.t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = d0;
        if (bundle.containsKey(str12)) {
            fe3Var.u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = e0;
        if (bundle.containsKey(str13)) {
            fe3Var.v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = f0;
        if (bundle.containsKey(str14)) {
            fe3Var.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = g0;
        if (bundle.containsKey(str15)) {
            fe3Var.x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = h0;
        if (bundle.containsKey(str16)) {
            fe3Var.y = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = l0;
        if (bundle.containsKey(str17)) {
            fe3Var.D = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = m0;
        if (bundle.containsKey(str18)) {
            fe3Var.E = Integer.valueOf(bundle.getInt(str18));
        }
        String str19 = r0;
        if (bundle.containsKey(str19)) {
            fe3Var.I = Integer.valueOf(bundle.getInt(str19));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(u0);
        if (stringArrayList != null) {
            fe3Var.K = sj2.q(stringArrayList);
        }
        return new he3(fe3Var);
    }

    public final fe3 a() {
        fe3 fe3Var = new fe3();
        fe3Var.a = this.a;
        fe3Var.b = this.b;
        fe3Var.c = this.c;
        fe3Var.d = this.d;
        fe3Var.e = this.e;
        fe3Var.f = this.f;
        fe3Var.g = this.g;
        fe3Var.h = this.h;
        fe3Var.i = this.i;
        fe3Var.j = this.j;
        fe3Var.k = this.k;
        fe3Var.l = this.l;
        fe3Var.m = this.m;
        fe3Var.n = this.n;
        fe3Var.o = this.o;
        fe3Var.p = this.p;
        fe3Var.q = this.q;
        fe3Var.r = this.r;
        fe3Var.s = this.s;
        fe3Var.t = this.u;
        fe3Var.u = this.v;
        fe3Var.v = this.w;
        fe3Var.w = this.x;
        fe3Var.x = this.y;
        fe3Var.y = this.z;
        fe3Var.z = this.A;
        fe3Var.A = this.B;
        fe3Var.B = this.C;
        fe3Var.D = this.E;
        fe3Var.C = this.D;
        fe3Var.E = this.F;
        fe3Var.F = this.G;
        fe3Var.G = this.H;
        fe3Var.H = this.I;
        fe3Var.I = this.J;
        fe3Var.K = this.L;
        fe3Var.J = this.K;
        return fe3Var;
    }

    public final Bundle c(int i) {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(N, charSequence);
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            bundle.putCharSequence(O, charSequence2);
        }
        CharSequence charSequence3 = this.c;
        if (charSequence3 != null) {
            bundle.putCharSequence(P, charSequence3);
        }
        CharSequence charSequence4 = this.d;
        if (charSequence4 != null) {
            bundle.putCharSequence(Q, charSequence4);
        }
        CharSequence charSequence5 = this.e;
        if (charSequence5 != null) {
            bundle.putCharSequence(R, charSequence5);
        }
        CharSequence charSequence6 = this.f;
        if (charSequence6 != null) {
            bundle.putCharSequence(S, charSequence6);
        }
        CharSequence charSequence7 = this.g;
        if (charSequence7 != null) {
            bundle.putCharSequence(T, charSequence7);
        }
        Long l = this.h;
        if (l != null) {
            bundle.putLong(t0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            String str = W;
            if (i >= 9) {
                i50 i50Var = this.l;
                if (i50Var == null) {
                    i50Var = new i50(bArr);
                    this.l = i50Var;
                }
                byte[] bArr2 = i50Var.a;
                Bundle bundle2 = new Bundle();
                bundle2.putBinder(i50.e, i50Var.b);
                if (Build.VERSION.SDK_INT >= 27 && bArr2.length > 0) {
                    g50 g50Var = i50Var.c;
                    if (g50Var == null) {
                        g50Var = g50.a(bArr2);
                        i50Var.c = g50Var;
                    }
                    if (g50Var != null) {
                        bundle2.putParcelable(i50.f, g50Var.a);
                        bundle.putBundle(str, bundle2);
                    }
                }
                h50 h50Var = i50Var.d;
                if (h50Var == null) {
                    h50Var = new h50(bArr2);
                    i50Var.d = h50Var;
                }
                int i2 = h50.b;
                bundle2.putBinder(i50.g, h50Var.a);
                bundle.putBundle(str, bundle2);
            } else if (bArr.length <= 500000) {
                bundle.putByteArray(str, bArr);
            }
        }
        Uri uri = this.n;
        if (uri != null) {
            bundle.putParcelable(X, uri);
        }
        CharSequence charSequence8 = this.A;
        if (charSequence8 != null) {
            bundle.putCharSequence(i0, charSequence8);
        }
        CharSequence charSequence9 = this.B;
        if (charSequence9 != null) {
            bundle.putCharSequence(j0, charSequence9);
        }
        CharSequence charSequence10 = this.C;
        if (charSequence10 != null) {
            bundle.putCharSequence(k0, charSequence10);
        }
        CharSequence charSequence11 = this.G;
        if (charSequence11 != null) {
            bundle.putCharSequence(n0, charSequence11);
        }
        CharSequence charSequence12 = this.H;
        if (charSequence12 != null) {
            bundle.putCharSequence(o0, charSequence12);
        }
        CharSequence charSequence13 = this.I;
        if (charSequence13 != null) {
            bundle.putCharSequence(q0, charSequence13);
        }
        f85 f85Var = this.i;
        if (f85Var != null) {
            bundle.putBundle(U, f85Var.c());
        }
        f85 f85Var2 = this.j;
        if (f85Var2 != null) {
            bundle.putBundle(V, f85Var2.c());
        }
        Integer num = this.o;
        if (num != null) {
            bundle.putInt(Y, num.intValue());
        }
        Integer num2 = this.p;
        if (num2 != null) {
            bundle.putInt(Z, num2.intValue());
        }
        Integer num3 = this.q;
        if (num3 != null) {
            bundle.putInt(a0, num3.intValue());
        }
        Boolean bool = this.r;
        if (bool != null) {
            bundle.putBoolean(s0, bool.booleanValue());
        }
        Boolean bool2 = this.s;
        if (bool2 != null) {
            bundle.putBoolean(b0, bool2.booleanValue());
        }
        Integer num4 = this.u;
        if (num4 != null) {
            bundle.putInt(c0, num4.intValue());
        }
        Integer num5 = this.v;
        if (num5 != null) {
            bundle.putInt(d0, num5.intValue());
        }
        Integer num6 = this.w;
        if (num6 != null) {
            bundle.putInt(e0, num6.intValue());
        }
        Integer num7 = this.x;
        if (num7 != null) {
            bundle.putInt(f0, num7.intValue());
        }
        Integer num8 = this.y;
        if (num8 != null) {
            bundle.putInt(g0, num8.intValue());
        }
        Integer num9 = this.z;
        if (num9 != null) {
            bundle.putInt(h0, num9.intValue());
        }
        Integer num10 = this.E;
        if (num10 != null) {
            bundle.putInt(l0, num10.intValue());
        }
        CharSequence charSequence14 = this.D;
        if (charSequence14 != null) {
            bundle.putCharSequence(v0, charSequence14);
        }
        Integer num11 = this.F;
        if (num11 != null) {
            bundle.putInt(m0, num11.intValue());
        }
        Integer num12 = this.m;
        if (num12 != null) {
            bundle.putInt(p0, num12.intValue());
        }
        Integer num13 = this.J;
        if (num13 != null) {
            bundle.putInt(r0, num13.intValue());
        }
        sj2 sj2Var = this.L;
        if (!sj2Var.isEmpty()) {
            bundle.putStringArrayList(u0, new ArrayList<>(sj2Var));
        }
        Bundle bundle3 = this.K;
        if (bundle3 != null) {
            bundle.putBundle(w0, bundle3);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && he3.class == obj.getClass()) {
            he3 he3Var = (he3) obj;
            if (TextUtils.equals(this.a, he3Var.a) && TextUtils.equals(this.b, he3Var.b) && TextUtils.equals(this.c, he3Var.c) && TextUtils.equals(this.d, he3Var.d) && TextUtils.equals(this.e, he3Var.e) && TextUtils.equals(this.f, he3Var.f) && TextUtils.equals(this.g, he3Var.g) && Objects.equals(this.h, he3Var.h) && Objects.equals(this.i, he3Var.i) && Objects.equals(this.j, he3Var.j) && Arrays.equals(this.k, he3Var.k) && Objects.equals(this.m, he3Var.m) && Objects.equals(this.n, he3Var.n) && Objects.equals(this.o, he3Var.o) && Objects.equals(this.p, he3Var.p) && Objects.equals(this.q, he3Var.q) && Objects.equals(this.r, he3Var.r) && Objects.equals(this.s, he3Var.s) && Objects.equals(this.u, he3Var.u) && Objects.equals(this.v, he3Var.v) && Objects.equals(this.w, he3Var.w) && Objects.equals(this.x, he3Var.x) && Objects.equals(this.y, he3Var.y) && Objects.equals(this.z, he3Var.z) && TextUtils.equals(this.A, he3Var.A) && TextUtils.equals(this.B, he3Var.B) && TextUtils.equals(this.C, he3Var.C) && TextUtils.equals(this.D, he3Var.D) && Objects.equals(this.E, he3Var.E) && Objects.equals(this.F, he3Var.F) && TextUtils.equals(this.G, he3Var.G) && TextUtils.equals(this.H, he3Var.H) && TextUtils.equals(this.I, he3Var.I) && Objects.equals(this.J, he3Var.J) && Objects.equals(this.L, he3Var.L)) {
                if ((this.K == null) == (he3Var.K == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, Boolean.valueOf(this.K == null), this.L});
    }
}
