package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class lc1 implements ny2 {
    public static final wa1 I = new wa1((byte) 12);
    public sf2 E;
    public Uri F;
    public boolean G;
    public final vg5 a;
    public final ag2 b;
    public final kf9 c;
    public gg f;
    public di h;
    public Handler l;
    public tf2 n;
    public gb1 p;
    public wf2 r;
    public wr4 s;
    public hf2 t;
    public sj2 v;
    public sj2 w;
    public sj2 x;
    public sj2 y;
    public Uri z;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long H = -9223372036854775807L;

    public lc1(vg5 vg5Var, kf9 kf9Var, ag2 ag2Var) {
        this.a = vg5Var;
        this.b = ag2Var;
        this.c = kf9Var;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            eg2 eg2Var = (eg2) list.get(i);
            kc1 kc1Var = new kc1(this, eg2Var, z);
            Iterator it = ek2.q(eg2Var.b.values()).iterator();
            while (it.hasNext()) {
                this.d.put((Uri) it.next(), kc1Var);
            }
        }
    }

    public final sf2 b(Uri uri, boolean z) {
        HashMap hashMap = this.d;
        kc1 kc1Var = (kc1) hashMap.get(uri);
        if (kc1Var == null) {
            return null;
        }
        sf2 b = kc1Var.b(uri);
        if (b != null && z) {
            i(uri, false);
            kc1 kc1Var2 = (kc1) hashMap.get(uri);
            kc1Var2.getClass();
            HashMap hashMap2 = kc1Var2.b;
            wy8.p(hashMap2.containsKey(uri));
            jc1 jc1Var = (jc1) hashMap2.get(uri);
            jc1Var.getClass();
            if (!jc1Var.s) {
                wy8.p(hashMap2.containsKey(uri));
                jc1 jc1Var2 = (jc1) hashMap2.get(uri);
                jc1Var2.getClass();
                jc1Var2.s = true;
                sf2 b2 = kc1Var2.b(uri);
                if (b2 != null && !b2.o) {
                    kc1Var2.e(uri, true);
                }
            }
        }
        return b;
    }

    public final sj2 c(int i) {
        if (i == 0) {
            return this.v;
        }
        if (i == 1) {
            return this.w;
        }
        if (i == 2) {
            return this.x;
        }
        if (i != 3) {
            return null;
        }
        return this.y;
    }

    public final Uri d(Uri uri) {
        of2 of2Var;
        sf2 sf2Var = this.E;
        if (sf2Var == null || !sf2Var.v.e || (of2Var = (of2) sf2Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(of2Var.b));
        int i = of2Var.c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    public final boolean e(eg2 eg2Var, long j) {
        kc1 kc1Var = (kc1) this.d.get(eg2Var.b());
        if (kc1Var == null) {
            return false;
        }
        Iterator it = kc1Var.b.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= j <= ((jc1) it.next()).n;
        }
        return z;
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        yr4 yr4Var = (yr4) qy2Var;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.c.getClass();
        this.f.l(my2Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final boolean g(Uri uri, long j) {
        kc1 kc1Var = (kc1) this.d.get(uri);
        if (kc1Var != null) {
            return kc1Var.c(uri, j);
        }
        return false;
    }

    public final boolean h(Uri uri) {
        byte b;
        kc1 kc1Var = (kc1) this.d.get(uri);
        if (kc1Var == null) {
            return false;
        }
        HashMap hashMap = kc1Var.b;
        wy8.p(hashMap.containsKey(uri));
        jc1 jc1Var = (jc1) hashMap.get(uri);
        jc1Var.getClass();
        if (jc1Var.e == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, et6.i0(jc1Var.e.u));
        sf2 sf2Var = jc1Var.e;
        return sf2Var.o || (b = sf2Var.d) == 2 || b == 1 || jc1Var.f + max > elapsedRealtime;
    }

    public final void i(Uri uri, boolean z) {
        if (uri.equals(this.z)) {
            return;
        }
        HashMap hashMap = this.d;
        kc1 kc1Var = (kc1) hashMap.get(uri);
        boolean z2 = false;
        if (kc1Var != null ? kc1Var.c : false) {
            sf2 sf2Var = this.E;
            if (sf2Var == null || !sf2Var.o) {
                kc1 kc1Var2 = (kc1) hashMap.get(uri);
                kc1Var2.getClass();
                sf2 b = kc1Var2.b(uri);
                if (b != null && b.o) {
                    z2 = true;
                }
                if (!z2 && z) {
                    kc1Var2.d(uri, d(uri));
                    this.F = uri;
                    return;
                }
                this.z = uri;
                if (!z2) {
                    kc1Var2.d(uri, d(uri));
                } else {
                    this.E = b;
                    this.n.v(b);
                }
            }
        }
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        wf2 wf2Var;
        yr4 yr4Var = (yr4) qy2Var;
        xf2 xf2Var = (xf2) yr4Var.f;
        boolean z = xf2Var instanceof sf2;
        if (z) {
            String str = xf2Var.a;
            wf2 wf2Var2 = wf2.o;
            Uri parse = Uri.parse(str);
            s02 s02Var = new s02();
            s02Var.a = "0";
            s02Var.r = ev3.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new vf2(parse, new t02(s02Var), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            wf2Var = new wf2("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            wf2Var = (wf2) xf2Var;
        }
        this.r = wf2Var;
        cg2 cg2Var = new cg2(wf2Var);
        try { if (false) OpexgramThrow.declare(wr4.class);
            cg2Var.c();
            this.v = cg2Var.f;
            this.w = cg2Var.b(1);
            this.x = cg2Var.b(2);
            this.y = cg2Var.b(3);
            pr1 pr1Var = this.r.n;
            if (pr1Var != null) {
                vg5 vg5Var = this.a;
                w72 w72Var = new w72((Object) this, (byte) 11);
                gb1 gb1Var = this.p;
                gb1Var.getClass();
                hf2 hf2Var = new hf2(vg5Var, this, w72Var, gb1Var);
                this.t = hf2Var;
                Uri uri = (Uri) pr1Var.b;
                String str2 = (String) pr1Var.c;
                gg ggVar = this.f;
                if (str2 != null) {
                    wy8.p(hf2Var.h.contains(str2));
                    hf2Var.l = str2;
                }
                hf2Var.k = true;
                hf2Var.c(-9223372036854775807L);
                e66 e66Var = hf2Var.a;
                j53 j53Var = new j53((Object) hf2Var, (byte) 16);
                e66Var.d = uri;
                e66Var.e = j53Var;
                e66Var.f = ggVar;
                e66Var.h = new cc6(new Handler(et6.z(), null));
                e66Var.i = new di("SteeringManifestTracker");
                e66Var.j = true;
                e66Var.b();
            }
            this.z = ((eg2) this.v.get(0)).b();
            this.e.add(new ic1(this));
            a(this.v, true);
            a(this.w, false);
            a(this.x, false);
            a(this.y, false);
            ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
            y56 y56Var = yr4Var.d;
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
            my2 my2Var = new my2(ly2Var);
            kc1 kc1Var = (kc1) this.d.get(this.z);
            kc1Var.getClass();
            if (z) {
                Uri uri2 = yr4Var.d.c;
                HashMap hashMap = kc1Var.b;
                wy8.p(hashMap.containsKey(uri2));
                jc1 jc1Var = (jc1) hashMap.get(uri2);
                jc1Var.getClass();
                jc1Var.d((sf2) xf2Var, my2Var);
            } else {
                kc1Var.e(this.z, false);
            }
            this.c.getClass();
            this.f.m(my2Var, 4);
        } catch (wr4 e) {
            this.s = e;
        }
    }

    public final void k(Uri uri) {
        try {
        kc1 kc1Var = (kc1) this.d.get(uri);
        if (kc1Var != null) {
            HashMap hashMap = kc1Var.b;
            wy8.p(hashMap.containsKey(uri));
            jc1 jc1Var = (jc1) hashMap.get(uri);
            jc1Var.getClass();
            jc1Var.c.b();
            IOException iOException = jc1Var.r;
            if (iOException != null) {
                throw iOException;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        yr4 yr4Var = (yr4) qy2Var;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        if (i != 0) {
            y56 y56Var = yr4Var.d;
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
        }
        this.f.s(new my2(ly2Var), yr4Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        long min;
        yr4 yr4Var = (yr4) qy2Var;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        byte b = yr4Var.c;
        this.c.getClass();
        Throwable th = iOException;
        while (true) {
            if (th == null) {
                min = Math.min((i - 1) * 1000, 5000);
                break;
            }
            if ((th instanceof wr4) || (th instanceof FileNotFoundException) || (th instanceof ah2) || (th instanceof sy2) || ((th instanceof v81) && ((v81) th).a == 2008)) {
                break;
            }
            th = th.getCause();
        }
        min = -9223372036854775807L;
        boolean z = min == -9223372036854775807L;
        this.f.q(my2Var, b, iOException, z);
        return z ? di.p : new oy2(0, min);
    }
}
