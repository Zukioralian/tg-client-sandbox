package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class hf2 {
    public final e66 a;
    public final w72 b;
    public final gb1 c;
    public final sj2 d;
    public final sj2 e;
    public final sj2 f;
    public final sj2 g;
    public final HashSet h;
    public final HashSet i;
    public final cc6 j;
    public boolean k;
    public String l;
    public sj2 m;

    public hf2(vg5 vg5Var, lc1 lc1Var, w72 w72Var, gb1 gb1Var) {
        this.a = new e66(new rr1(vg5Var, (byte) 26));
        this.b = w72Var;
        this.c = gb1Var;
        sj2 c = lc1Var.c(0);
        c.getClass();
        this.d = c;
        sj2 c2 = lc1Var.c(1);
        c2.getClass();
        this.e = c2;
        sj2 c3 = lc1Var.c(2);
        c3.getClass();
        this.f = c3;
        sj2 c4 = lc1Var.c(3);
        c4.getClass();
        this.g = c4;
        wy8.p(!c.isEmpty());
        eg2 eg2Var = (eg2) c.get(0);
        eg2Var.getClass();
        this.h = new HashSet(eg2Var.a());
        this.i = new HashSet();
        this.j = new cc6(new Handler(et6.z(), null));
        this.l = ((eg2) c.get(0)).d;
    }

    public static Uri.Builder b(Uri uri, b66 b66Var) {
        Uri.Builder clearQuery = uri.buildUpon().clearQuery();
        String str = b66Var.a;
        if (str != null) {
            clearQuery.authority(str);
        }
        TreeMap treeMap = new TreeMap();
        for (String str2 : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str2);
            queryParameter.getClass();
            treeMap.put(str2, queryParameter);
        }
        treeMap.putAll(b66Var.b);
        for (Object value : treeMap.entrySet()) {
            Map.Entry entry = (Map.Entry) value;
            clearQuery.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return clearQuery;
    }

    public static void d(a66 a66Var, List list, pj2 pj2Var, pj2 pj2Var2) {
        Uri build;
        b66 b66Var = a66Var.c;
        wj2 wj2Var = b66Var.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eg2 eg2Var = (eg2) it.next();
            Uri uri = (Uri) eg2Var.b.get(a66Var.a);
            String str = eg2Var.a.b;
            uri.getClass();
            if (wj2Var.containsKey(str)) {
                build = (Uri) wj2Var.get(str);
                build.getClass();
            } else {
                build = b(uri, b66Var).build();
            }
            if (build != null) {
                pj2Var.c(build);
                pj2Var2.c(uri);
            }
        }
    }

    public final boolean a(long j) {
        if (!this.k || this.m == null) {
            return false;
        }
        String str = this.l;
        e(j);
        if (this.l.equals(str)) {
            return false;
        }
        this.i.add(str);
        this.j.a.postDelayed(new py1(this, str, (byte) 15), j);
        return true;
    }

    public final void c(long j) {
        String str = this.l;
        lc1 lc1Var = (lc1) this.b.b;
        boolean z = j == -9223372036854775807L && lc1Var.E == null;
        for (Object value : lc1Var.d.values()) {
            kc1 kc1Var = (kc1) value;
            Uri b = j != -9223372036854775807L ? kc1Var.a.b() : null;
            if (b == null) {
                kc1Var.f(str, z);
            } else {
                kc1Var.a(b, j, str);
            }
        }
    }

    public final void e(long j) {
        String str = this.l;
        qj2 listIterator = this.m.listIterator(0);
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str2 = (String) listIterator.next();
            if (j == -9223372036854775807L || !str2.equals(str)) {
                if (this.h.contains(str2) && !this.i.contains(str2)) {
                    this.l = str2;
                    break;
                }
            }
        }
        if (this.l.equals(str)) {
            return;
        }
        c(j);
    }

    public final void f() {
        e66 e66Var = this.a;
        di diVar = e66Var.i;
        if (diVar != null) {
            diVar.Q(null);
            e66Var.i = null;
        }
        cc6 cc6Var = e66Var.h;
        if (cc6Var != null) {
            cc6Var.f();
            e66Var.h = null;
        }
        e66Var.e = null;
        e66Var.g = null;
        e66Var.f = null;
        e66Var.j = false;
        this.j.f();
        this.k = false;
    }
}
