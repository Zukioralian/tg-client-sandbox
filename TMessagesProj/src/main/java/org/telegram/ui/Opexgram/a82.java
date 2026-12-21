package org.telegram.ui.Opexgram;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;
import java.util.Objects;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

public final class a82 {
    public static final /* synthetic */ int F = 0;
    public zf3 A;
    public int B;
    public di C;
    public oi3 D;
    public final j53 E;
    public final vf1 c;
    public ch3 d;
    public ug3 e;
    public kl7 f;
    public ah3 g;
    public final Context h;
    public final j33 n;
    public final vg5 o;
    public final boolean p;
    public final boolean q;
    public ef3 r;
    public final gx4 s;
    public final fh3 t;
    public hh3 u;
    public ch3 v;
    public ch3 w;
    public ch3 x;
    public tg3 y;
    public zf3 z;
    public final x72 a = new x72(this);
    public final HashMap b = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    static {
        Log.isLoggable("GlobalMediaRouter", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a82(Context context) {
        boolean z;
        vg3 vg3Var;
        vf1 vf1Var;
        j33 j33Var = new j33();
        j33Var.c = 0;
        j33Var.d = 3;
        this.n = j33Var;
        this.o = new vg5((Object) this, (byte) 22);
        this.E = new j53((Object) this, (byte) 15);
        this.h = context;
        this.p = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = nl3.b;
            Intent intent = new Intent(context, (Class<?>) nl3.class);
            intent.setPackage(context.getPackageName());
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0) {
                z = true;
                this.q = z;
                int i3 = gc6.b;
                Intent intent2 = new Intent(context, (Class<?>) gc6.class);
                intent2.setPackage(context.getPackageName());
                context.getPackageManager().queryBroadcastReceivers(intent2, 0).size();
                this.r = (i >= 30 || !z) ? null : new ef3(context, new zd7(this));
                gx4 cx4Var = i < 24 ? new cx4(context, this) : new gx4(context, this);
                this.s = cx4Var;
                this.t = new fh3(new m72(this, (byte) 3));
                a(cx4Var, true);
                vg3Var = this.r;
                if (vg3Var != null) {
                    a(vg3Var, true);
                }
                vf1Var = new vf1(context, this);
                this.c = vf1Var;
                Handler handler = (Handler) vf1Var.d;
                if (vf1Var.a) {
                    vf1Var.a = true;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                    intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                    intentFilter.addDataScheme("package");
                    ((Context) vf1Var.b).registerReceiver((ad) vf1Var.g, intentFilter, null, handler);
                    handler.post((cn2) vf1Var.h);
                    return;
                }
                return;
            }
        }
        z = false;
        this.q = z;
        int i32 = gc6.b;
        Intent intent22 = new Intent(context, (Class<?>) gc6.class);
        intent22.setPackage(context.getPackageName());
        context.getPackageManager().queryBroadcastReceivers(intent22, 0).size();
        this.r = (i >= 30 || !z) ? null : new ef3(context, new zd7(this));
        if (i < 24) {
        }
        this.s = cx4Var;
        this.t = new fh3(new m72(this, (byte) 3));
        a(cx4Var, true);
        vg3Var = this.r;
        if (vg3Var != null) {
        }
        vf1Var = new vf1(context, this);
        this.c = vf1Var;
        Handler handler2 = (Handler) vf1Var.d;
        if (vf1Var.a) {
        }
    }

    public final void a(vg3 vg3Var, boolean z) {
        if (d(vg3Var) == null) {
            bh3 bh3Var = new bh3(vg3Var, z);
            this.l.add(bh3Var);
            this.a.b(513, bh3Var);
            m(bh3Var, (q02) vg3Var.l);
            eh3.b();
            vg3Var.f = this.o;
            vg3Var.h(this.z);
        }
    }

    public final String b(bh3 bh3Var, String str) {
        String flattenToShortString = ((ComponentName) bh3Var.d.b).flattenToShortString();
        boolean z = bh3Var.c;
        String l = z ? str : nv1.l(flattenToShortString, ":", str);
        HashMap hashMap = this.k;
        if (!z) {
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (((ch3) arrayList.get(i)).c.equals(l)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                Log.w("GlobalMediaRouter", w80.l("Either ", str, " isn't unique in ", flattenToShortString, " or we're trying to assign a unique ID for an already added route"));
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String str2 = l + "_" + i2;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((ch3) arrayList.get(i3)).c.equals(str2)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        hashMap.put(new hr4(flattenToShortString, str), str2);
                        return str2;
                    }
                    i2++;
                }
            }
        }
        hashMap.put(new hr4(flattenToShortString, str), l);
        return l;
    }

    public final ch3 c() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ch3 ch3Var = (ch3) obj;
            if (ch3Var != this.v && ch3Var.c() == this.s && ch3Var.m("android.media.intent.category.LIVE_AUDIO") && !ch3Var.m("android.media.intent.category.LIVE_VIDEO") && ch3Var.f()) {
                return ch3Var;
            }
        }
        return this.v;
    }

    public final bh3 d(vg3 vg3Var) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bh3 bh3Var = (bh3) obj;
            if (bh3Var.a == vg3Var) {
                return bh3Var;
            }
        }
        return null;
    }

    public final ch3 e() {
        ch3 ch3Var = this.d;
        if (ch3Var != null) {
            return ch3Var;
        }
        le6.f("There is no currently selected route.  The media router has not yet been fully initialized.");
        return null;
    }

    public final boolean f() {
        if (!this.q) {
            return false;
        }
        hh3 hh3Var = this.u;
        return hh3Var == null || hh3Var.b;
    }

    public final void g() {
        if (this.d.e()) {
            List<ch3> unmodifiableList = Collections.unmodifiableList(this.d.v);
            HashSet hashSet = new HashSet();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((ch3) it.next()).c);
            }
            HashMap hashMap = this.b;
            Iterator it2 = hashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    ug3 ug3Var = (ug3) entry.getValue();
                    ug3Var.h(0);
                    ug3Var.d();
                    it2.remove();
                }
            }
            for (ch3 ch3Var : unmodifiableList) {
                if (!hashMap.containsKey(ch3Var.c)) {
                    ug3 e = ch3Var.c().e(ch3Var.b, this.d.b);
                    e.e();
                    hashMap.put(ch3Var.c, e);
                }
            }
        }
    }

    public final void h(a82 a82Var, ch3 ch3Var, ug3 ug3Var, int i, ch3 ch3Var2, ArrayList arrayList) {
        kl7 kl7Var;
        ah3 ah3Var = this.g;
        if (ah3Var != null) {
            ah3Var.a();
            this.g = null;
        }
        ah3 ah3Var2 = new ah3(a82Var, ch3Var, ug3Var, i, ch3Var2, arrayList);
        this.g = ah3Var2;
        if (ah3Var2.b != 3 || (kl7Var = this.f) == null) {
            ah3Var2.b();
            return;
        }
        ch3 ch3Var3 = this.d;
        y03 y03Var = kl7.c;
        byte b = 2;
        ch3 ch3Var4 = ah3Var2.d;
        y03Var.b("Prepare transfer from Route(%s) to Route(%s)", ch3Var3, ch3Var4);
        a80 a80Var = new a80();
        a80Var.c = new zd5();
        c80 c80Var = new c80(a80Var);
        b80 b80Var = c80Var.b;
        a80Var.b = c80Var;
        a80Var.a = lk7.class;
        try {
            a80Var.a = Boolean.valueOf(kl7Var.b.post(new ka0(kl7Var, ch3Var3, ch3Var4, a80Var, (byte) 2)));
        } catch (Exception e) {
            b80Var.l(e);
        }
        ah3 ah3Var3 = this.g;
        a82 a82Var2 = (a82) ah3Var3.g.get();
        if (a82Var2 == null || a82Var2.g != ah3Var3) {
            Log.w("AxMediaRouter", "Router is released. Cancel transfer");
            ah3Var3.a();
        } else {
            if (ah3Var3.h != null) {
                le6.f("future is already set");
                return;
            }
            ah3Var3.h = c80Var;
            zg3 zg3Var = new zg3(ah3Var3, (byte) 0);
            x72 x72Var = a82Var2.a;
            Objects.requireNonNull(x72Var);
            b80Var.a(zg3Var, new zr0(x72Var, b));
        }
    }

    public final void i(ch3 ch3Var, int i) {
        if (!this.j.contains(ch3Var)) {
            Log.w("GlobalMediaRouter", "Ignoring attempt to select removed route: " + ch3Var);
        } else {
            if (!ch3Var.g) {
                Log.w("GlobalMediaRouter", "Ignoring attempt to select disabled route: " + ch3Var);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                vg3 c = ch3Var.c();
                ef3 ef3Var = this.r;
                if (c == ef3Var && this.d != ch3Var) {
                    ef3Var.s(ch3Var.b);
                    return;
                }
            }
            j(ch3Var, i);
        }
    }

    public final void j(ch3 ch3Var, int i) {
        q02 q02Var;
        if (this.d == ch3Var) {
            return;
        }
        if (this.x != null) {
            this.x = null;
            tg3 tg3Var = this.y;
            if (tg3Var != null) {
                tg3Var.h(3);
                this.y.d();
                this.y = null;
            }
        }
        if (f() && (q02Var = ch3Var.a.e) != null && q02Var.c) {
            tg3 c = ch3Var.c().c(ch3Var.b);
            if (c != null) {
                Executor g = fi.g(this.h);
                j53 j53Var = this.E;
                synchronized (c.a) {
                    if (g == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (j53Var == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    c.b = g;
                    c.c = j53Var;
                    ArrayList arrayList = c.e;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        xf3 xf3Var = c.d;
                        ArrayList arrayList2 = c.e;
                        c.d = null;
                        c.e = null;
                        c.b.execute(new rg3(c, j53Var, xf3Var, arrayList2, (byte) 0));
                    }
                }
                this.x = ch3Var;
                this.y = c;
                c.e();
                return;
            }
            Log.w("GlobalMediaRouter", "setSelectedRouteInternal: Failed to create dynamic group route controller. route=" + ch3Var);
        }
        ug3 d = ch3Var.c().d(ch3Var.b);
        if (d != null) {
            d.e();
        }
        if (this.d != null) {
            h(this, ch3Var, d, i, null, null);
            return;
        }
        this.d = ch3Var;
        this.e = d;
        Message obtainMessage = this.a.obtainMessage(262, new hr4(null, ch3Var));
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:

        if (r24.A.b() == r2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        zf3 zf3Var;
        int i;
        boolean z;
        int i2;
        w72 w72Var = new w72((byte) 21);
        fh3 fh3Var = this.t;
        long j = 0;
        fh3Var.b = 0L;
        int i3 = 0;
        fh3Var.a = false;
        fh3Var.c = SystemClock.elapsedRealtime();
        ((Handler) fh3Var.d).removeCallbacks((m72) fh3Var.e);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            size--;
            boolean z3 = this.p;
            if (size < 0) {
                long j2 = j;
                if (fh3Var.a) {
                    long j3 = fh3Var.b;
                    if (j3 > j2) {
                        ((Handler) fh3Var.d).postDelayed((m72) fh3Var.e, j3);
                    }
                }
                boolean z4 = fh3Var.a;
                this.B = i4;
                wg3 N = z2 ? w72Var.N() : wg3.c;
                wg3 N2 = w72Var.N();
                if (f()) {
                    zf3 zf3Var2 = this.A;
                    if (zf3Var2 != null) {
                        zf3Var2.a();
                        if (zf3Var2.b.equals(N2)) {
                        }
                    }
                    if (!N2.d() || z4) {
                        zf3Var = new zf3(N2, z4);
                        this.A = zf3Var;
                    } else if (this.A != null) {
                        this.A = null;
                        zf3Var = null;
                    }
                    this.r.h(zf3Var);
                }
                zf3 zf3Var3 = this.z;
                if (zf3Var3 != null) {
                    zf3Var3.a();
                    if (zf3Var3.b.equals(N) && this.z.b() == z4) {
                        return;
                    }
                }
                if (!N.d() || z4) {
                    this.z = new zf3(N, z4);
                } else if (this.z == null) {
                    return;
                } else {
                    this.z = null;
                }
                if (z2 && !z4 && z3) {
                    Log.i("GlobalMediaRouter", "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY.");
                }
                ArrayList arrayList2 = this.l;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    vg3 vg3Var = ((bh3) obj).a;
                    if (vg3Var != this.r) {
                        vg3Var.h(this.z);
                    }
                }
                return;
            }
            eh3 eh3Var = (eh3) ((WeakReference) arrayList.get(size)).get();
            if (eh3Var == null) {
                arrayList.remove(size);
            } else {
                ArrayList arrayList3 = eh3Var.b;
                int size3 = arrayList3.size();
                i4 += size3;
                int i6 = i3;
                while (i6 < size3) {
                    yg3 yg3Var = (yg3) arrayList3.get(i6);
                    wg3 wg3Var = yg3Var.c;
                    if (wg3Var == null) {
                        bq2.j("selector must not be null");
                        return;
                    }
                    w72Var.M(wg3Var.c());
                    long j4 = j;
                    int i7 = (yg3Var.d & 1) != 0 ? 1 : i3;
                    ArrayList arrayList4 = arrayList;
                    long j5 = yg3Var.e;
                    if (i7 == 0) {
                        fh3Var.getClass();
                        i = i7;
                    } else {
                        i = i7;
                        long j6 = fh3Var.c;
                        if (j6 - j5 < 30000) {
                            fh3Var.b = Math.max(fh3Var.b, (j5 + 30000) - j6);
                            z = true;
                            fh3Var.a = true;
                            if (i != 0) {
                                z2 = z;
                            }
                            i2 = yg3Var.d;
                            if ((i2 & 4) != 0 && !z3) {
                                z2 = z;
                            }
                            if ((i2 & 8) == 0) {
                                z2 = z;
                            }
                            i6++;
                            j = j4;
                            arrayList = arrayList4;
                            i3 = 0;
                        }
                    }
                    z = true;
                    if (i != 0) {
                    }
                    i2 = yg3Var.d;
                    if ((i2 & 4) != 0) {
                        z2 = z;
                    }
                    if ((i2 & 8) == 0) {
                    }
                    i6++;
                    j = j4;
                    arrayList = arrayList4;
                    i3 = 0;
                }
            }
            j = j;
            arrayList = arrayList;
            i3 = 0;
        }
    }

    public final void l() {
        ch3 ch3Var = this.d;
        if (ch3Var == null) {
            di diVar = this.C;
            if (diVar != null) {
                diVar.r();
                return;
            }
            return;
        }
        int i = ch3Var.p;
        j33 j33Var = this.n;
        j33Var.a = i;
        j33Var.b = ch3Var.q;
        j33Var.c = (!ch3Var.e() || eh3.g()) ? ch3Var.o : 0;
        j33Var.d = this.d.m;
        if (f() && this.d.c() == this.r) {
            j33Var.e = ef3.p(this.e);
        } else {
            j33Var.e = null;
        }
        ArrayList arrayList = this.m;
        if (arrayList.size() > 0) {
            ((z72) arrayList.get(0)).getClass();
            throw null;
        }
        di diVar2 = this.C;
        if (diVar2 != null) {
            ch3 ch3Var2 = this.d;
            ch3 ch3Var3 = this.v;
            if (ch3Var3 == null) {
                le6.f("There is no default route.  The media router has not yet been fully initialized.");
                return;
            }
            if (ch3Var2 == ch3Var3 || ch3Var2 == this.w) {
                diVar2.r();
                return;
            }
            int i2 = j33Var.c == 1 ? 2 : 0;
            int i3 = j33Var.b;
            int i4 = j33Var.a;
            String str = (String) j33Var.e;
            oi3 oi3Var = (oi3) diVar2.b;
            if (oi3Var != null) {
                eo1 eo1Var = (eo1) diVar2.c;
                if (eo1Var != null && i2 == 0 && i3 == 0) {
                    eo1Var.c = i4;
                    yz6.a(eo1Var.b(), i4);
                } else {
                    eo1 eo1Var2 = new eo1(diVar2, i2, i3, i4, str);
                    diVar2.c = eo1Var2;
                    oi3Var.a.a.setPlaybackToRemote(eo1Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:

        if (r21 == ((q02) r19.s.l)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0185 A[LOOP:5: B:76:0x0183->B:77:0x0185, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0 A[LOOP:6: B:80:0x019e->B:81:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(bh3 bh3Var, q02 q02Var) {
        boolean z;
        int i;
        int size;
        int size2;
        Iterator it;
        boolean z2;
        q02 q02Var2 = bh3Var.e;
        ArrayList arrayList = bh3Var.b;
        if (q02Var2 != q02Var) {
            bh3Var.e = q02Var;
            ArrayList arrayList2 = this.j;
            x72 x72Var = this.a;
            if (q02Var != null) {
                List list = q02Var.b;
                int size3 = list.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    xf3 xf3Var = (xf3) list.get(i2);
                    if (xf3Var != null && xf3Var.e()) {
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                int i3 = 0;
                boolean z3 = false;
                while (it2.hasNext()) {
                    xf3 xf3Var2 = (xf3) it2.next();
                    if (xf3Var2 == null || !xf3Var2.e()) {
                        it = it2;
                        z2 = z3;
                        Log.w("GlobalMediaRouter", "Ignoring invalid route descriptor: " + xf3Var2);
                    } else {
                        String d = xf3Var2.d();
                        int size4 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                i4 = -1;
                                break;
                            } else if (((ch3) arrayList.get(i4)).b.equals(d)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 < 0) {
                            it = it2;
                            z2 = z3;
                            ch3 ch3Var = new ch3(bh3Var, d, b(bh3Var, d), xf3Var2.a.getBoolean("isSystemRoute", false));
                            int i5 = i3 + 1;
                            arrayList.add(i3, ch3Var);
                            arrayList2.add(ch3Var);
                            if (xf3Var2.c().isEmpty()) {
                                ch3Var.i(xf3Var2);
                                x72Var.b(257, ch3Var);
                            } else {
                                arrayList3.add(new hr4(ch3Var, xf3Var2));
                            }
                            i3 = i5;
                        } else {
                            it = it2;
                            z2 = z3;
                            if (i4 < i3) {
                                Log.w("GlobalMediaRouter", "Ignoring route descriptor with duplicate id: " + xf3Var2);
                            } else {
                                ch3 ch3Var2 = (ch3) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (!xf3Var2.c().isEmpty()) {
                                    arrayList4.add(new hr4(ch3Var2, xf3Var2));
                                } else if (n(ch3Var2, xf3Var2) != 0 && ch3Var2 == this.d) {
                                    i3 = i6;
                                    z2 = true;
                                }
                                i3 = i6;
                            }
                        }
                    }
                    it2 = it;
                    z3 = z2;
                }
                boolean z4 = z3;
                int i7 = 0;
                int size5 = arrayList3.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj = arrayList3.get(i8);
                    i8++;
                    hr4 hr4Var = (hr4) obj;
                    ch3 ch3Var3 = (ch3) hr4Var.a;
                    ch3Var3.i((xf3) hr4Var.b);
                    x72Var.b(257, ch3Var3);
                }
                int size6 = arrayList4.size();
                boolean z5 = z4;
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    hr4 hr4Var2 = (hr4) obj2;
                    ch3 ch3Var4 = (ch3) hr4Var2.a;
                    if (n(ch3Var4, (xf3) hr4Var2.b) != 0 && ch3Var4 == this.d) {
                        z5 = true;
                    }
                }
                z = z5;
                i = i3;
                for (size = arrayList.size() - 1; size >= i; size--) {
                    ch3 ch3Var5 = (ch3) arrayList.get(size);
                    ch3Var5.i(null);
                    arrayList2.remove(ch3Var5);
                }
                o(z);
                for (size2 = arrayList.size() - 1; size2 >= i; size2--) {
                    x72Var.b(258, (ch3) arrayList.remove(size2));
                }
                x72Var.b(515, bh3Var);
            }
            z = false;
            Log.w("GlobalMediaRouter", "Ignoring invalid provider descriptor: " + q02Var);
            i = 0;
            while (size >= i) {
            }
            o(z);
            while (size2 >= i) {
            }
            x72Var.b(515, bh3Var);
        }
    }

    public final int n(ch3 ch3Var, xf3 xf3Var) {
        int i = ch3Var.i(xf3Var);
        if (i != 0) {
            int i2 = i & 1;
            x72 x72Var = this.a;
            if (i2 != 0) {
                x72Var.b(259, ch3Var);
            }
            if ((i & 2) != 0) {
                x72Var.b(260, ch3Var);
            }
            if ((i & 4) != 0) {
                x72Var.b(261, ch3Var);
            }
        }
        return i;
    }

    public final void o(boolean z) {
        ch3 ch3Var = this.v;
        if (ch3Var != null && !ch3Var.f()) {
            Log.i("GlobalMediaRouter", "Clearing the default route because it is no longer selectable: " + this.v);
            this.v = null;
        }
        ch3 ch3Var2 = this.v;
        gx4 gx4Var = this.s;
        ArrayList arrayList = this.j;
        if (ch3Var2 == null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                ch3 ch3Var3 = (ch3) obj;
                if (ch3Var3.c() == gx4Var && ch3Var3.b.equals("DEFAULT_ROUTE") && ch3Var3.f()) {
                    this.v = ch3Var3;
                    Log.i("GlobalMediaRouter", "Found default route: " + this.v);
                    break;
                }
            }
        }
        ch3 ch3Var4 = this.w;
        if (ch3Var4 != null && !ch3Var4.f()) {
            Log.i("GlobalMediaRouter", "Clearing the bluetooth route because it is no longer selectable: " + this.w);
            this.w = null;
        }
        if (this.w == null) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList.get(i2);
                i2++;
                ch3 ch3Var5 = (ch3) obj2;
                if (ch3Var5.c() == gx4Var && ch3Var5.m("android.media.intent.category.LIVE_AUDIO") && !ch3Var5.m("android.media.intent.category.LIVE_VIDEO") && ch3Var5.f()) {
                    this.w = ch3Var5;
                    Log.i("GlobalMediaRouter", "Found bluetooth route: " + this.w);
                    break;
                }
            }
        }
        ch3 ch3Var6 = this.d;
        if (ch3Var6 == null || !ch3Var6.g) {
            Log.i("GlobalMediaRouter", "Unselecting the current route because it is no longer selectable: " + this.d);
            j(c(), 0);
            return;
        }
        if (z) {
            g();
            l();
        }
    }
}
