package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

public final class kc1 {
    public final eg2 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ lc1 d;

    public kc1(lc1 lc1Var, eg2 eg2Var, boolean z) {
        this.d = lc1Var;
        this.a = eg2Var;
        HashMap hashMap = new HashMap();
        java.util.Iterator it = eg2Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) eg2Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new jc1(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(Uri uri, long j, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        jc1Var.n = SystemClock.elapsedRealtime() + j;
        lc1 lc1Var = this.d;
        hf2 hf2Var = lc1Var.t;
        if ((!(hf2Var != null && hf2Var.k && str == null) && f(str, false)) || !((uri2 = lc1Var.z) == null || uri.equals(uri2))) {
            return true;
        }
        sj2 sj2Var = lc1Var.v;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < sj2Var.size(); i++) {
            Uri b = ((eg2) sj2Var.get(i)).b();
            kc1 kc1Var = (kc1) lc1Var.d.get(b);
            kc1Var.getClass();
            if (!kc1Var.c(b, elapsedRealtime)) {
                lc1Var.z = b;
                kc1Var.d(b, lc1Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final sf2 b(Uri uri) {
        HashMap hashMap = this.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        return jc1Var.e;
    }

    public final boolean c(Uri uri, long j) {
        HashMap hashMap = this.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        return j <= jc1Var.n;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        jc1Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        jc1Var.c(z ? jc1Var.a() : jc1Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        eg2 eg2Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                jc1 jc1Var = (jc1) it.next();
                if (!jc1Var.b.contains(eg2Var.d) && elapsedRealtime > jc1Var.n) {
                    str = (String) jc1Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (Object value : hashMap.values()) {
                jc1 jc1Var2 = (jc1) value;
                if (jc1Var2.b.contains(str)) {
                    jc1Var2.n = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = eg2Var.b();
        wy8.p(eg2Var.b.containsKey(str));
        eg2Var.d = str;
        Uri b2 = eg2Var.b();
        lc1 lc1Var = this.d;
        if (b.equals(lc1Var.z)) {
            lc1Var.i(b2, z);
        }
        jc1 jc1Var3 = (jc1) hashMap.get(b);
        jc1Var3.getClass();
        jc1 jc1Var4 = (jc1) hashMap.get(b2);
        jc1Var4.getClass();
        jc1Var4.s = jc1Var3.s;
        jc1Var3.s = false;
        return true;
    }
}
