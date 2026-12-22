package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class bm6 {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final t02[] d;
    public int e;

    static {
        String str = et6.a;
        f = "0";
        g = "1";
    }

    public bm6(String str, t02... t02VarArr) {
        wy8.g(t02VarArr.length > 0);
        this.b = str;
        this.d = t02VarArr;
        this.a = t02VarArr.length;
        String str2 = t02VarArr[0].t;
        this.c = TextUtils.isEmpty(str2) ? ev3.h(t02VarArr[0].s) : ev3.h(str2);
        String str3 = t02VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = t02VarArr[0].f | 16384;
        for (int i2 = 1; i2 < t02VarArr.length; i2++) {
            String str4 = t02VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", t02VarArr[0].d, t02VarArr[i2].d, i2);
                return;
            } else {
                if (i != (t02VarArr[i2].f | 16384)) {
                    b("role flags", Integer.toBinaryString(t02VarArr[0].f), Integer.toBinaryString(t02VarArr[i2].f), i2);
                    return;
                }
            }
        }
    }

    public static void b(String str, String str2, String str3, int i) {
        StringBuilder s = new StringBuilder("Different ");
        s.append(str);
        s.append(" combined in one TrackGroup: '");
        s.append(str2);
        s.append("' (track 0) and '");
        s.append(str3);
        s.append("' (track ");
        s.append(i);
        s.append(")");
        ak7.d("TrackGroup", "", new IllegalStateException(s.toString()));
    }

    public final int a(t02 t02Var) {
        int i = 0;
        while (true) {
            t02[] t02VarArr = this.d;
            if (i >= t02VarArr.length) {
                return -1;
            }
            if (t02Var == t02VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        t02[] t02VarArr = this.d;
        ArrayList<Parcelable> arrayList = new ArrayList<>(t02VarArr.length);
        int length = t02VarArr.length;
        int i = 0;
        while (i < length) {
            t02 t02Var = t02VarArr[i];
            List list = t02Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(t02.a0, t02Var.a);
            bundle2.putString(t02.b0, t02Var.b);
            String str = t02.F0;
            sj2 sj2Var = t02Var.c;
            ArrayList<Parcelable> arrayList2 = new ArrayList<>(sj2Var.size());
            int size = sj2Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = sj2Var.get(i2);
                i2++;
                cr2 cr2Var = (cr2) obj;
                cr2Var.getClass();
                Bundle bundle3 = new Bundle();
                t02[] t02VarArr2 = t02VarArr;
                String str2 = cr2Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(cr2.c, str2);
                }
                bundle3.putString(cr2.d, cr2Var.b);
                arrayList2.add(bundle3);
                t02VarArr = t02VarArr2;
                length = i3;
            }
            t02[] t02VarArr3 = t02VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(t02.c0, t02Var.d);
            bundle2.putInt(t02.d0, t02Var.e);
            bundle2.putInt(t02.e0, t02Var.f);
            bundle2.putFloat(t02.O0, t02Var.g);
            int i5 = t02Var.h;
            if (i5 != t02.Z.h) {
                bundle2.putInt(t02.G0, i5);
            }
            bundle2.putInt(t02.f0, t02Var.i);
            bundle2.putInt(t02.g0, t02Var.j);
            bundle2.putString(t02.h0, t02Var.l);
            String str3 = t02Var.n;
            if (str3 != null) {
                bundle2.putString(t02.K0, str3);
            }
            bundle2.putString(t02.i0, t02Var.s);
            bundle2.putString(t02.j0, t02Var.t);
            bundle2.putInt(t02.k0, t02Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(t02.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(t02.m0, t02Var.x);
            bundle2.putLong(t02.n0, t02Var.y);
            bundle2.putInt(t02.o0, t02Var.A);
            bundle2.putInt(t02.p0, t02Var.B);
            bundle2.putInt(t02.N0, t02Var.C);
            bundle2.putInt(t02.I0, t02Var.D);
            bundle2.putInt(t02.J0, t02Var.E);
            bundle2.putFloat(t02.q0, t02Var.F);
            bundle2.putInt(t02.r0, t02Var.G);
            bundle2.putBoolean(t02.M0, t02Var.H);
            bundle2.putFloat(t02.s0, t02Var.I);
            bundle2.putByteArray(t02.t0, t02Var.J);
            bundle2.putInt(t02.u0, t02Var.K);
            xv0 xv0Var = t02Var.L;
            if (xv0Var != null) {
                String str4 = t02.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(xv0.i, xv0Var.a);
                bundle4.putInt(xv0.j, xv0Var.b);
                bundle4.putInt(xv0.k, xv0Var.c);
                bundle4.putByteArray(xv0.l, xv0Var.d);
                bundle4.putInt(xv0.m, xv0Var.e);
                bundle4.putInt(xv0.n, xv0Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(t02.H0, t02Var.M);
            bundle2.putInt(t02.w0, t02Var.N);
            bundle2.putInt(t02.L0, t02Var.O);
            bundle2.putInt(t02.x0, t02Var.P);
            bundle2.putInt(t02.y0, t02Var.Q);
            bundle2.putInt(t02.z0, t02Var.R);
            bundle2.putInt(t02.A0, t02Var.S);
            bundle2.putInt(t02.B0, t02Var.T);
            bundle2.putInt(t02.D0, t02Var.V);
            bundle2.putInt(t02.E0, t02Var.W);
            bundle2.putInt(t02.C0, t02Var.X);
            arrayList.add(bundle2);
            i++;
            t02VarArr = t02VarArr3;
            length = i4;
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bm6.class == obj.getClass()) {
            bm6 bm6Var = (bm6) obj;
            if (this.b.equals(bm6Var.b) && Arrays.equals(this.d, bm6Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.d) + xu0.n(527, 31, this.b);
        this.e = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
