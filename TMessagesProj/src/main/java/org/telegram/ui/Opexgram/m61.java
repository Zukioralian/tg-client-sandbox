package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;
import java.util.ArrayList;

public final class m61 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;

    static {
        new m61("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = et6.a;
        s = "0";
        t = "h";
        u = "1";
        v = "2";
        w = "3";
        x = "i";
        y = "4";
        z = "5";
        A = "6";
        B = "7";
        C = "8";
        D = "9";
        E = "a";
        F = "b";
        G = "c";
        H = "d";
        I = "e";
        J = "f";
        K = "g";
        L = "j";
    }

    public m61(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6, int i7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            wy8.g(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
        this.r = i7;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(s, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = d71.a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (hi5 hi5Var : (hi5[]) spanned.getSpans(0, spanned.length(), hi5.class)) {
                    hi5Var.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(hi5.c, hi5Var.a);
                    bundle2.putInt(hi5.d, hi5Var.b);
                    arrayList.add(d71.a(spanned, hi5Var, 1, bundle2));
                }
                for (he6 he6Var : (he6[]) spanned.getSpans(0, spanned.length(), he6.class)) {
                    he6Var.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(he6.d, he6Var.a);
                    bundle3.putInt(he6.e, he6Var.b);
                    bundle3.putInt(he6.f, he6Var.c);
                    arrayList.add(d71.a(spanned, he6Var, 2, bundle3));
                }
                for (ng2 ng2Var : (ng2[]) spanned.getSpans(0, spanned.length(), ng2.class)) {
                    arrayList.add(d71.a(spanned, ng2Var, 3, null));
                }
                for (uz6 uz6Var : (uz6[]) spanned.getSpans(0, spanned.length(), uz6.class)) {
                    uz6Var.getClass();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString(uz6.b, uz6Var.a);
                    arrayList.add(d71.a(spanned, uz6Var, 4, bundle4));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(t, arrayList);
                }
            }
        }
        bundle.putSerializable(u, this.b);
        bundle.putSerializable(v, this.c);
        bundle.putFloat(y, this.e);
        bundle.putInt(z, this.f);
        bundle.putInt(A, this.g);
        bundle.putFloat(B, this.h);
        bundle.putInt(C, this.i);
        bundle.putInt(D, this.n);
        bundle.putFloat(E, this.o);
        bundle.putFloat(F, this.j);
        bundle.putFloat(G, this.k);
        bundle.putBoolean(I, this.l);
        bundle.putInt(H, this.m);
        bundle.putInt(J, this.p);
        bundle.putFloat(K, this.q);
        bundle.putInt(L, this.r);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m61.class != obj.getClass()) {
            return false;
        }
        m61 m61Var = (m61) obj;
        if (!TextUtils.equals(this.a, m61Var.a) || this.b != m61Var.b || this.c != m61Var.c) {
            return false;
        }
        Bitmap bitmap = m61Var.d;
        Bitmap bitmap2 = this.d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.e == m61Var.e && this.f == m61Var.f && this.g == m61Var.g && this.h == m61Var.h && this.i == m61Var.i && this.j == m61Var.j && this.k == m61Var.k && this.l == m61Var.l && this.m == m61Var.m && this.n == m61Var.n && this.o == m61Var.o && this.p == m61Var.p && this.q == m61Var.q && this.r == m61Var.r;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q), Integer.valueOf(this.r)});
    }
}
