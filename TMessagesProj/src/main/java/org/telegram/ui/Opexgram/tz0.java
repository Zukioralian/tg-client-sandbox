package org.telegram.ui.Opexgram;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

public final class tz0 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public final rk3 a;
    public final mr5 b;
    public final vx4 c;
    public final vx4 d;
    public final Bundle e;
    public final Bundle f;
    public final gy4 g;
    public final sj2 h;
    public final sj2 i;
    public final MediaSession.Token j;
    public final gb5 k;

    static {
        String str = et6.a;
        l = "0";
        m = "1";
        n = "2";
        o = "9";
        p = "e";
        q = "d";
        r = "3";
        s = "4";
        t = "5";
        u = "6";
        v = "b";
        w = "7";
        x = "8";
        y = "c";
    }

    public tz0(rk3 rk3Var, sj2 sj2Var, sj2 sj2Var2, gb5 gb5Var, mr5 mr5Var, vx4 vx4Var, vx4 vx4Var2, Bundle bundle, Bundle bundle2, gy4 gy4Var, MediaSession.Token token) {
        this.a = rk3Var;
        this.h = sj2Var;
        this.i = sj2Var2;
        this.k = gb5Var;
        this.b = mr5Var;
        this.c = vx4Var;
        this.d = vx4Var2;
        this.e = bundle;
        this.f = bundle2;
        this.g = gy4Var;
        this.j = token;
    }

    public final Bundle a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, 1011001300);
        bundle.putBinder(m, this.a);
        bundle.putParcelable(n, null);
        sj2 sj2Var = this.h;
        boolean isEmpty = sj2Var.isEmpty();
        String str = o;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(sj2Var.size());
            int size = sj2Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = sj2Var.get(i2);
                i2++;
                arrayList.add(((gw0) obj).j(i));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        sj2 sj2Var2 = this.i;
        if (!sj2Var2.isEmpty()) {
            if (i >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(sj2Var2.size());
                int size2 = sj2Var2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = sj2Var2.get(i3);
                    i3++;
                    arrayList2.add(((gw0) obj2).j(i));
                }
                bundle.putParcelableArrayList(p, arrayList2);
            } else {
                gb5 f = gw0.f(sj2Var2);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(f.d);
                qj2 listIterator = f.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((gw0) listIterator.next()).j(i));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        gb5 gb5Var = this.k;
        if (!gb5Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(gb5Var.d);
            qj2 listIterator2 = gb5Var.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((gw0) listIterator2.next()).j(i));
            }
            bundle.putParcelableArrayList(q, arrayList4);
        }
        mr5 mr5Var = this.b;
        mr5Var.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        tr6 it = mr5Var.a.iterator();
        while (it.hasNext()) {
            arrayList5.add(((lr5) it.next()).a());
        }
        bundle2.putParcelableArrayList(mr5.c, arrayList5);
        bundle.putBundle(r, bundle2);
        String str2 = s;
        vx4 vx4Var = this.c;
        bundle.putBundle(str2, vx4Var.b());
        String str3 = t;
        vx4 vx4Var2 = this.d;
        bundle.putBundle(str3, vx4Var2.b());
        bundle.putBundle(u, this.e);
        bundle.putBundle(v, this.f);
        bundle.putBundle(w, this.g.e(uv8.a(vx4Var, vx4Var2), false, false).f(i));
        bundle.putInt(x, 10);
        MediaSession.Token token = this.j;
        if (token != null) {
            bundle.putParcelable(y, token);
        }
        return bundle;
    }
}
