package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class km6 {
    public static final km6 J = new km6(new jm6());
    public static final String K;
    public static final String L;
    public static final String M;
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
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final wj2 H;
    public final ek2 I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final gb5 m;
    public final gb5 n;
    public final gb5 o;
    public final int p;
    public final gb5 q;
    public final gb5 r;
    public final int s;
    public final int t;
    public final int u;
    public final gb5 v;
    public final im6 w;
    public final boolean x;
    public final gb5 y;
    public final gb5 z;

    static {
        String str = et6.a;
        K = "1";
        L = "2";
        M = "3";
        N = "4";
        O = "5";
        P = "6";
        Q = "7";
        R = "8";
        S = "9";
        T = "a";
        U = "b";
        V = "c";
        W = "d";
        X = "e";
        Y = "f";
        Z = "g";
        a0 = "h";
        b0 = "i";
        c0 = "j";
        d0 = "k";
        e0 = "l";
        f0 = "m";
        g0 = "n";
        h0 = "o";
        i0 = "p";
        j0 = "q";
        k0 = "r";
        l0 = "s";
        m0 = "t";
        n0 = "u";
        o0 = "v";
        p0 = "w";
        q0 = "x";
        r0 = "y";
        s0 = "z";
        t0 = "10";
        u0 = "11";
        v0 = "12";
    }

    public km6(jm6 jm6Var) {
        this.a = jm6Var.a;
        this.b = jm6Var.b;
        this.c = jm6Var.c;
        this.d = jm6Var.d;
        this.e = jm6Var.e;
        this.f = jm6Var.f;
        this.g = jm6Var.g;
        this.h = jm6Var.h;
        this.i = jm6Var.i;
        this.j = jm6Var.j;
        this.k = jm6Var.k;
        this.l = jm6Var.l;
        this.m = jm6Var.m;
        this.n = jm6Var.n;
        this.o = jm6Var.o;
        this.p = jm6Var.p;
        this.q = jm6Var.q;
        this.s = jm6Var.s;
        this.t = jm6Var.t;
        this.r = jm6Var.r;
        this.u = jm6Var.u;
        this.v = jm6Var.v;
        this.w = jm6Var.w;
        this.x = jm6Var.x;
        this.y = jm6Var.y;
        this.A = jm6Var.z;
        this.B = jm6Var.A;
        this.z = jm6Var.B;
        this.C = jm6Var.C;
        this.D = jm6Var.D;
        this.E = jm6Var.E;
        this.F = jm6Var.F;
        this.G = jm6Var.G;
        this.H = wj2.a(jm6Var.H);
        this.I = ek2.q(jm6Var.I);
    }

    public static km6 b(Bundle bundle) {
        im6 im6Var;
        jm6 jm6Var = new jm6();
        km6 km6Var = J;
        jm6Var.a = bundle.getInt(P, km6Var.a);
        jm6Var.b = bundle.getInt(Q, km6Var.b);
        jm6Var.c = bundle.getInt(R, km6Var.c);
        jm6Var.d = bundle.getInt(S, km6Var.d);
        jm6Var.e = bundle.getInt(T, km6Var.e);
        jm6Var.f = bundle.getInt(U, km6Var.f);
        jm6Var.g = bundle.getInt(V, km6Var.g);
        jm6Var.h = bundle.getInt(W, km6Var.h);
        jm6Var.i = bundle.getInt(X, km6Var.i);
        int i = bundle.getInt(Y, km6Var.j);
        jm6Var.j = i;
        jm6Var.k = jm6Var.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, km6Var.k);
        jm6Var.l = bundle.getBoolean(Z, km6Var.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        jm6Var.m = sj2.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        jm6Var.n = sj2.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        jm6Var.o = sj2.r(stringArray3);
        jm6Var.p = bundle.getInt(i0, km6Var.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        jm6Var.q = jm6.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        jm6Var.r = sj2.r(stringArray5);
        jm6Var.s = bundle.getInt(L, km6Var.s);
        jm6Var.t = bundle.getInt(b0, km6Var.t);
        jm6Var.u = bundle.getInt(c0, km6Var.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        jm6Var.v = sj2.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            uk2 uk2Var = new uk2();
            String str = im6.e;
            im6 im6Var2 = im6.d;
            uk2Var.a = bundle2.getInt(str, im6Var2.a);
            uk2Var.b = bundle2.getBoolean(im6.f, im6Var2.b);
            uk2Var.c = bundle2.getBoolean(im6.g, im6Var2.c);
            im6Var = new im6(uk2Var);
        } else {
            uk2 uk2Var2 = new uk2();
            im6 im6Var3 = im6.d;
            uk2Var2.a = bundle.getInt(k0, im6Var3.a);
            uk2Var2.b = bundle.getBoolean(l0, im6Var3.b);
            uk2Var2.c = bundle.getBoolean(m0, im6Var3.c);
            im6Var = new im6(uk2Var2);
        }
        jm6Var.w = im6Var;
        jm6Var.x = bundle.getBoolean(s0, km6Var.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        jm6Var.y = jm6.e(stringArray7);
        jm6Var.z = bundle.getInt(N, km6Var.A);
        jm6Var.A = jm6Var.y.isEmpty() && jm6Var.z == 0 && bundle.getBoolean(r0, km6Var.B);
        jm6Var.C = bundle.getInt(j0, km6Var.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        jm6Var.B = sj2.r(stringArray8);
        jm6Var.D = bundle.getBoolean(O, km6Var.D);
        jm6Var.E = bundle.getBoolean(o0, km6Var.E);
        jm6Var.F = bundle.getBoolean(e0, km6Var.F);
        jm6Var.G = bundle.getBoolean(f0, km6Var.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        gb5 a = parcelableArrayList == null ? gb5.e : b50.a(new m50((byte) 19), parcelableArrayList);
        jm6Var.H = new HashMap();
        for (int i2 = 0; i2 < a.d; i2++) {
            hm6 hm6Var = (hm6) a.get(i2);
            jm6Var.H.put(hm6Var.a, hm6Var);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        jm6Var.I = new HashSet();
        for (int i3 : intArray) {
            jm6Var.I.add(Integer.valueOf(i3));
        }
        return new km6(jm6Var);
    }

    public jm6 a() {
        jm6 jm6Var = new jm6();
        jm6Var.d(this);
        return jm6Var;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(P, this.a);
        bundle.putInt(Q, this.b);
        bundle.putInt(R, this.c);
        bundle.putInt(S, this.d);
        bundle.putInt(T, this.e);
        bundle.putInt(U, this.f);
        bundle.putInt(V, this.g);
        bundle.putInt(W, this.h);
        bundle.putInt(X, this.i);
        bundle.putInt(Y, this.j);
        bundle.putBoolean(q0, this.k);
        bundle.putBoolean(Z, this.l);
        bundle.putStringArray(a0, (String[]) this.m.toArray(new String[0]));
        bundle.putStringArray(p0, (String[]) this.o.toArray(new String[0]));
        bundle.putStringArray(t0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(i0, this.p);
        bundle.putStringArray(K, (String[]) this.q.toArray(new String[0]));
        bundle.putInt(L, this.s);
        bundle.putInt(b0, this.t);
        bundle.putInt(c0, this.u);
        bundle.putStringArray(u0, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(d0, (String[]) this.v.toArray(new String[0]));
        bundle.putBoolean(s0, this.x);
        bundle.putStringArray(M, (String[]) this.y.toArray(new String[0]));
        bundle.putInt(N, this.A);
        bundle.putBoolean(r0, this.B);
        bundle.putStringArray(v0, (String[]) this.z.toArray(new String[0]));
        bundle.putInt(j0, this.C);
        bundle.putBoolean(O, this.D);
        im6 im6Var = this.w;
        bundle.putInt(k0, im6Var.a);
        boolean z = im6Var.b;
        bundle.putBoolean(l0, z);
        boolean z2 = im6Var.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(im6.e, im6Var.a);
        bundle2.putBoolean(im6.f, z);
        bundle2.putBoolean(im6.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        mj2 values = this.H.values();
        ArrayList<Bundle> arrayList = new ArrayList<>(values.size());
        for (Object value : values) {
            hm6 hm6Var = (hm6) value;
            hm6Var.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(hm6.c, hm6Var.a.c());
            bundle3.putIntArray(hm6.d, wr8.e(hm6Var.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, wr8.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        km6 km6Var = (km6) obj;
        return this.a == km6Var.a && this.b == km6Var.b && this.c == km6Var.c && this.d == km6Var.d && this.e == km6Var.e && this.f == km6Var.f && this.g == km6Var.g && this.h == km6Var.h && this.l == km6Var.l && this.i == km6Var.i && this.j == km6Var.j && this.k == km6Var.k && this.m.equals(km6Var.m) && this.n.equals(km6Var.n) && this.o.equals(km6Var.o) && this.p == km6Var.p && this.q.equals(km6Var.q) && this.s == km6Var.s && this.t == km6Var.t && this.r.equals(km6Var.r) && this.u == km6Var.u && this.v.equals(km6Var.v) && this.w.equals(km6Var.w) && this.x == km6Var.x && this.z.equals(km6Var.z) && this.y.equals(km6Var.y) && this.A == km6Var.A && this.B == km6Var.B && this.C == km6Var.C && this.D == km6Var.D && this.E == km6Var.E && this.F == km6Var.F && this.G == km6Var.G && xu8.b(this.H, km6Var.H) && this.I.equals(km6Var.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
