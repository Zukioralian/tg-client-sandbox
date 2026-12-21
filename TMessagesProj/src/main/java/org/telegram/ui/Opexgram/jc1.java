package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.tgnet.ConnectionsManager;

public final class jc1 implements ny2 {
    public final Uri a;
    public final HashSet b;
    public final di c;
    public final s81 d;
    public sf2 e;
    public long f;
    public long h;
    public long l;
    public long n;
    public boolean p;
    public IOException r;
    public boolean s;
    public final /* synthetic */ lc1 t;

    public jc1(lc1 lc1Var, Uri uri, String str) {
        this.t = lc1Var;
        this.a = uri;
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        hashSet.add(str);
        this.c = new di("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.d = ((q81) lc1Var.a.b).createDataSource();
    }

    public final Uri a() {
        sf2 sf2Var = this.e;
        Uri uri = this.a;
        if (sf2Var != null) {
            rf2 rf2Var = sf2Var.v;
            if (rf2Var.a != -9223372036854775807L || rf2Var.e) {
                Uri.Builder buildUpon = uri.buildUpon();
                sf2 sf2Var2 = this.e;
                if (sf2Var2.v.e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(sf2Var2.k + sf2Var2.r.size()));
                    sf2 sf2Var3 = this.e;
                    if (sf2Var3.n != -9223372036854775807L) {
                        sj2 sj2Var = sf2Var3.s;
                        int size = sj2Var.size();
                        if (!sj2Var.isEmpty() && ((nf2) is8.b(sj2Var)).t) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                rf2 rf2Var2 = this.e.v;
                if (rf2Var2.a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", rf2Var2.b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void b(Uri uri) {
        lc1 lc1Var = this.t;
        xr4 h = lc1Var.b.h(lc1Var.r, this.e);
        Map map = Collections.EMPTY_MAP;
        wy8.l(uri, "The uri must be set.");
        ir5 ir5Var = new ir5(this.d, new y81(uri, 1, null, map, 0L, -1L, null, 1), h);
        hf2 hf2Var = lc1Var.t;
        String str = null;
        if (hf2Var != null && hf2Var.k) {
            kc1 kc1Var = (kc1) lc1Var.d.get(this.a);
            HashSet hashSet = this.b;
            if (kc1Var != null) {
                String str2 = kc1Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                }
            }
            str = (String) is8.a(hashSet, null);
        }
        ir5Var.b = str;
        yr4 yr4Var = new yr4(ir5Var);
        this.c.W(yr4Var, this, lc1Var.c.m(yr4Var.c));
    }

    public final void c(Uri uri) {
        this.n = 0L;
        if (this.p) {
            return;
        }
        di diVar = this.c;
        if (diVar.L() || diVar.H()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.l;
        if (elapsedRealtime >= j) {
            b(uri);
        } else {
            this.p = true;
            this.t.l.postDelayed(new i51(this, uri, (byte) 9), j - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0123  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.net.Uri, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(sf2 sf2Var, my2 my2Var) {
        boolean z;
        boolean z2;
        long j;
        sj2 sj2Var;
        long j2;
        long j3;
        int i;
        sf2 sf2Var2;
        Object r1 = null;
        iv0 iv0Var;
        boolean z3;
        rf2 rf2Var;
        int size;
        int size2;
        int size3;
        boolean z4 = sf2Var.o;
        sj2 sj2Var2 = sf2Var.r;
        long j4 = sf2Var.k;
        sf2 sf2Var3 = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f = elapsedRealtime;
        lc1 lc1Var = this.t;
        CopyOnWriteArrayList copyOnWriteArrayList = lc1Var.e;
        if (sf2Var3 != null) {
            long j5 = sf2Var3.k;
            if (j4 <= j5 && (j4 < j5 || ((size = sj2Var2.size() - sf2Var3.r.size()) == 0 ? !((size2 = sf2Var.s.size()) > (size3 = sf2Var3.s.size()) || (size2 == size3 && z4 && !sf2Var3.o)) : size <= 0))) {
                z = false;
                sj2 sj2Var3 = sf2Var.r;
                long j6 = 0;
                if (!z) {
                    z2 = true;
                    if (sf2Var.p) {
                        j = sf2Var.h;
                        sj2Var = sj2Var2;
                    } else {
                        sf2 sf2Var4 = lc1Var.E;
                        j = sf2Var4 != null ? sf2Var4.h : 0L;
                        sj2Var = sj2Var2;
                        if (sf2Var3 != null) {
                            long j7 = sf2Var3.h;
                            long j8 = sf2Var3.k;
                            sj2 sj2Var4 = sf2Var3.r;
                            int size4 = sj2Var4.size();
                            j2 = j4;
                            int i2 = (int) (j2 - j8);
                            pf2 pf2Var = i2 < sj2Var4.size() ? (pf2) sj2Var4.get(i2) : null;
                            if (pf2Var != null) {
                                j3 = pf2Var.e;
                            } else {
                                if (size4 == j2 - j8) {
                                    j3 = sf2Var3.u;
                                }
                                long j9 = j;
                                if (sf2Var.i) {
                                    i = sf2Var.j;
                                } else {
                                    sf2 sf2Var5 = lc1Var.E;
                                    i = sf2Var5 != null ? sf2Var5.j : 0;
                                    if (sf2Var3 != null) {
                                        int i3 = (int) (j2 - sf2Var3.k);
                                        sj2 sj2Var5 = sf2Var3.r;
                                        pf2 pf2Var2 = i3 < sj2Var5.size() ? (pf2) sj2Var5.get(i3) : null;
                                        if (pf2Var2 != null) {
                                            i = (sf2Var3.j + pf2Var2.d) - ((pf2) sj2Var3.get(0)).d;
                                        }
                                    }
                                }
                                r1 = null;
                                sf2Var2 = new sf2(sf2Var.d, sf2Var.a, sf2Var.b, sf2Var.e, sf2Var.g, j9, true, i, sf2Var.k, sf2Var.l, sf2Var.m, sf2Var.n, sf2Var.c, sf2Var.o, sf2Var.p, sf2Var.q, sj2Var3, sf2Var.s, sf2Var.v, sf2Var.t, sf2Var.w, sf2Var.x);
                            }
                            j = j7 + j3;
                            long j92 = j;
                            if (sf2Var.i) {
                            }
                            r1 = null;
                            sf2Var2 = new sf2(sf2Var.d, sf2Var.a, sf2Var.b, sf2Var.e, sf2Var.g, j92, true, i, sf2Var.k, sf2Var.l, sf2Var.m, sf2Var.n, sf2Var.c, sf2Var.o, sf2Var.p, sf2Var.q, sj2Var3, sf2Var.s, sf2Var.v, sf2Var.t, sf2Var.w, sf2Var.x);
                        }
                    }
                    j2 = j4;
                    long j922 = j;
                    if (sf2Var.i) {
                    }
                    r1 = null;
                    sf2Var2 = new sf2(sf2Var.d, sf2Var.a, sf2Var.b, sf2Var.e, sf2Var.g, j922, true, i, sf2Var.k, sf2Var.l, sf2Var.m, sf2Var.n, sf2Var.c, sf2Var.o, sf2Var.p, sf2Var.q, sj2Var3, sf2Var.s, sf2Var.v, sf2Var.t, sf2Var.w, sf2Var.x);
                } else if (!z4) {
                    z2 = true;
                    sj2Var = sj2Var2;
                    j2 = j4;
                    sf2Var2 = sf2Var3;
                    r1 = null;
                } else if (sf2Var3.o) {
                    sj2Var = sj2Var2;
                    j2 = j4;
                    sf2Var2 = sf2Var3;
                    r1 = null;
                    z2 = true;
                } else {
                    z2 = true;
                    sj2Var = sj2Var2;
                    sf2Var2 = new sf2(sf2Var3.d, sf2Var3.a, sf2Var3.b, sf2Var3.e, sf2Var3.g, sf2Var3.h, sf2Var3.i, sf2Var3.j, sf2Var3.k, sf2Var3.l, sf2Var3.m, sf2Var3.n, sf2Var3.c, true, sf2Var3.p, sf2Var3.q, sf2Var3.r, sf2Var3.s, sf2Var3.v, sf2Var3.t, sf2Var3.w, sf2Var3.x);
                    r1 = null;
                    j2 = j4;
                }
                this.e = sf2Var2;
                Uri uri = this.a;
                if (sf2Var2 == sf2Var3) {
                    this.r = r1;
                    this.h = elapsedRealtime;
                    if (uri.equals(lc1Var.F)) {
                        lc1Var.z = uri;
                        lc1Var.F = r1;
                    }
                    if (uri.equals(lc1Var.z)) {
                        if (lc1Var.E == null) {
                            lc1Var.G = !sf2Var2.o;
                            lc1Var.H = sf2Var2.h;
                        }
                        lc1Var.E = sf2Var2;
                        lc1Var.n.v(sf2Var2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((bg2) it.next()).a();
                    }
                } else if (!sf2Var2.o) {
                    long size5 = j2 + sj2Var.size();
                    sf2 sf2Var6 = this.e;
                    if (size5 < sf2Var6.k) {
                        iv0Var = new iv0();
                        z3 = z2;
                    } else {
                        iv0Var = ((double) (elapsedRealtime - this.h)) > ((double) et6.i0(sf2Var6.m)) * 3.5d ? new iv0() : r1;
                        z3 = false;
                    }
                    if (iv0Var != null) {
                        this.r = iv0Var;
                        i8 i8Var = new i8(iv0Var, z2 ? 1 : 0, (byte) 7);
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            ((bg2) it2.next()).b(uri, i8Var, z3);
                        }
                    }
                }
                sf2 sf2Var7 = this.e;
                rf2Var = sf2Var7.v;
                long j10 = sf2Var7.m;
                if (!rf2Var.e) {
                    if (sf2Var7 == sf2Var3) {
                        long j11 = sf2Var7.n;
                        if (j11 != -9223372036854775807L) {
                            j6 = j11 / 2;
                        } else {
                            j10 /= 2;
                        }
                    }
                    this.l = (et6.i0(j6) + elapsedRealtime) - my2Var.f;
                    if (this.e.o) {
                        return;
                    }
                    if (uri.equals(lc1Var.z) || this.s) {
                        c(a());
                        return;
                    }
                    return;
                }
                if (sf2Var7 == sf2Var3) {
                    j10 /= 2;
                }
                j6 = j10;
                this.l = (et6.i0(j6) + elapsedRealtime) - my2Var.f;
                if (this.e.o) {
                }
            }
        }
        z = true;
        sj2 sj2Var32 = sf2Var.r;
        long j62 = 0;
        if (!z) {
        }
        this.e = sf2Var2;
        Uri uri2 = this.a;
        if (sf2Var2 == sf2Var3) {
        }
        sf2 sf2Var72 = this.e;
        rf2Var = sf2Var72.v;
        long j102 = sf2Var72.m;
        if (!rf2Var.e) {
        }
        j62 = j102;
        this.l = (et6.i0(j62) + elapsedRealtime) - my2Var.f;
        if (this.e.o) {
        }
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
        lc1 lc1Var = this.t;
        lc1Var.c.getClass();
        lc1Var.f.l(my2Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        yr4 yr4Var = (yr4) qy2Var;
        xf2 xf2Var = (xf2) yr4Var.f;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        if (xf2Var instanceof sf2) {
            d((sf2) xf2Var, my2Var);
            this.t.f.m(my2Var, 4);
        } else {
            wr4 b = wr4.b("Loaded playlist has unexpected type.", null);
            this.r = b;
            this.t.f.q(my2Var, 4, b, true);
        }
        this.t.c.getClass();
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
        this.t.f.s(new my2(ly2Var), yr4Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        yr4 yr4Var = (yr4) qy2Var;
        oy2 oy2Var = di.n;
        long j3 = yr4Var.a;
        byte b = yr4Var.c;
        ly2 ly2Var = new ly2(j3, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        boolean z = y56Var.c.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof yf2;
        Uri uri = this.a;
        lc1 lc1Var = this.t;
        if (z || z2) {
            int i2 = iOException instanceof dh2 ? ((dh2) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (z2 || i2 == 400 || i2 == 503) {
                this.l = SystemClock.elapsedRealtime();
                c(uri);
                gg ggVar = lc1Var.f;
                String str = et6.a;
                ggVar.q(my2Var, b, iOException, true);
                return oy2Var;
            }
        }
        i8 i8Var = new i8(iOException, i, (byte) 7);
        Iterator it = lc1Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((bg2) it.next()).b(uri, i8Var, false);
        }
        kf9 kf9Var = lc1Var.c;
        if (z3) {
            kf9Var.getClass();
            long n = kf9.n(i8Var);
            oy2Var = n != -9223372036854775807L ? new oy2(0, n) : di.p;
        }
        boolean a = oy2Var.a();
        lc1Var.f.q(my2Var, b, iOException, !a);
        if (!a) {
            kf9Var.getClass();
        }
        return oy2Var;
    }
}
