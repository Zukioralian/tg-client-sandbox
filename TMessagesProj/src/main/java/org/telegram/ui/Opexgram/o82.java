package org.telegram.ui.Opexgram;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class o82 implements Handler.Callback {
    public static final Status w = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status x = new Status(4, "The user must be signed in to make this API call.");
    public static final Object y = new Object();
    public static o82 z;
    public int a;
    public boolean b;
    public xd6 c;
    public wt1 d;
    public final Context e;
    public final j82 f;
    public final by5 h;
    public final AtomicInteger l;
    public final AtomicInteger n;
    public final ConcurrentHashMap p;
    public final ri r;
    public final ri s;
    public final ya5 t;
    public volatile boolean v;

    public o82(Context context, Looper looper) {
        j82 j82Var = j82.e;
        this.a = 10000;
        this.b = false;
        this.l = new AtomicInteger(1);
        this.n = new AtomicInteger(0);
        this.p = new ConcurrentHashMap(5, 0.75f, 1);
        this.r = new ri(0);
        this.s = new ri(0);
        this.v = true;
        this.e = context;
        ya5 ya5Var = new ya5(looper, this);
        this.t = ya5Var;
        this.f = j82Var;
        this.h = new by5(j82Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = aj8.d;
        if (bool == null) {
            bool = Boolean.valueOf(sy8.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            aj8.d = bool;
        }
        if (bool.booleanValue()) {
            this.v = false;
        }
        ya5Var.sendMessage(ya5Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (y) {
            o82 o82Var = z;
            if (o82Var != null) {
                o82Var.n.incrementAndGet();
                ya5 ya5Var = o82Var.t;
                ya5Var.sendMessageAtFrontOfQueue(ya5Var.obtainMessage(10));
            }
        }
    }

    public static Status d(cf cfVar, sz0 sz0Var) {
        String str = cfVar.b.c;
        String valueOf = String.valueOf(sz0Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(new com.google.android.gms.common.ConnectionResult(sz0Var.b, sz0Var.c), sb.toString());
    }

    public static o82 e(Context context) {
        o82 o82Var;
        synchronized (y) {
            o82Var = z;
            if (o82Var == null) {
                Looper looper = gj9.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = j82.d;
                o82 o82Var2 = new o82(applicationContext, looper);
                z = o82Var2;
                o82Var = o82Var2;
            }
        }
        return o82Var;
    }

    public final hb7 b(i82 i82Var) {
        cf cfVar = i82Var.f;
        ConcurrentHashMap concurrentHashMap = this.p;
        hb7 hb7Var = (hb7) concurrentHashMap.get(cfVar);
        if (hb7Var == null) {
            hb7Var = new hb7(this, i82Var);
            concurrentHashMap.put(cfVar, hb7Var);
        }
        if (hb7Var.b.w()) {
            this.s.add(cfVar);
        }
        hb7Var.o();
        return hb7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, i82 i82Var) {
        nb7 nb7Var;
        o82 o82Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        cf cfVar = i82Var.f;
        if (f()) {
            wg5 wg5Var = (wg5) vg5.n().b;
            boolean z2 = true;
            if (wg5Var != null) {
                if (wg5Var.b) {
                    boolean z3 = wg5Var.c;
                    hb7 hb7Var = (hb7) this.p.get(cfVar);
                    if (hb7Var != null) {
                        f82 f82Var = hb7Var.b;
                        if (f82Var instanceof uu) {
                            f82 f82Var2 = f82Var;
                            if (f82Var2.B != null && !f82Var2.r()) {
                                uz0 a = nb7.a(hb7Var, f82Var2, i);
                                if (a != null) {
                                    hb7Var.n++;
                                    z2 = a.c;
                                }
                            }
                        }
                    }
                    z2 = z3;
                }
            }
            if (z2) {
                long currentTimeMillis = System.currentTimeMillis();
                j2 = SystemClock.elapsedRealtime();
                j = currentTimeMillis;
            } else {
                j = 0;
                j2 = 0;
            }
            o82Var = this;
            nb7Var = new nb7(o82Var, i, cfVar, j, j2);
            if (nb7Var == null) {
                Task task = taskCompletionSource.getTask();
                ya5 ya5Var = o82Var.t;
                Objects.requireNonNull(ya5Var);
                task.addOnCompleteListener(new vd2(ya5Var, (byte) 2), nb7Var);
                return;
            }
            return;
        }
        nb7Var = null;
        o82Var = this;
        if (nb7Var == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        wg5 wg5Var = (wg5) vg5.n().b;
        if (wg5Var != null && !wg5Var.b) {
            return false;
        }
        int i = this.h.i(203400000);
        return i == -1 || i == 0;
    }

    public final boolean g(sz0 sz0Var, int i) {
        PendingIntent pendingIntent;
        j82 j82Var = this.f;
        j82Var.getClass();
        Context context = this.e;
        if (!ol2.f(context)) {
            boolean b = sz0Var.b();
            int i2 = sz0Var.b;
            if (b) {
                pendingIntent = sz0Var.c;
            } else {
                pendingIntent = null;
                Intent a = j82Var.a(context, i2, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = 0;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                j82Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, qc7.a | 134217728));
                Integer num = sz0Var.e;
                za7 za7Var = new za7(num == null ? -1 : num.intValue(), context.getPackageName(), false, System.currentTimeMillis(), sz0Var.b);
                wt1 wt1Var = j82Var.c;
                if (wt1Var == null) {
                    wt1Var = new wt1(context, wt1.n, te.g, h82.c);
                    j82Var.c = wt1Var;
                }
                rd6 b2 = sd6.b();
                b2.c = new nt1[]{cn7.b};
                b2.b = false;
                b2.a = new a76((Object) za7Var, (byte) 4);
                wt1Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(sz0 sz0Var, int i) {
        if (g(sz0Var, i)) {
            return;
        }
        ya5 ya5Var = this.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(5, i, 0, sz0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        hb7 hb7Var;
        boolean z2;
        nt1[] f;
        ve veVar = wt1.o;
        int i = message.what;
        yd6 yd6Var = yd6.b;
        Context context = this.e;
        ya5 ya5Var = this.t;
        ConcurrentHashMap concurrentHashMap = this.p;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                ya5Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ya5Var.sendMessageDelayed(ya5Var.obtainMessage(12, (cf) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                be4.c();
                return false;
            case 3:
                for (Object __obj1 : concurrentHashMap.values()) {
                    hb7 hb7Var2 = (hb7) __obj1;
                    vy8.d(hb7Var2.o.t);
                    hb7Var2.m = null;
                    hb7Var2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                sb7 sb7Var = (sb7) message.obj;
                i82 i82Var = sb7Var.c;
                mc7 mc7Var = sb7Var.a;
                hb7 hb7Var3 = (hb7) concurrentHashMap.get(i82Var.f);
                if (hb7Var3 == null) {
                    hb7Var3 = b(i82Var);
                }
                if (!hb7Var3.b.w() || this.n.get() == sb7Var.b) {
                    hb7Var3.m(mc7Var);
                    return true;
                }
                mc7Var.a(w);
                hb7Var3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                sz0 sz0Var = (sz0) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        hb7Var = (hb7) it2.next();
                        if (hb7Var.i == i2) {
                            break;
                        }
                    } else {
                        hb7Var = null;
                        break;
                    }
                }
                if (hb7Var == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = sz0Var.b;
                if (i3 != 13) {
                    hb7Var.g(d(hb7Var.c, sz0Var));
                    return true;
                }
                this.f.getClass();
                int i4 = w82.e;
                String d = sz0.d(i3);
                String str = sz0Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                hb7Var.g(new Status(17, sb2.toString()));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ct.b((Application) context.getApplicationContext());
                    ct ctVar = ct.e;
                    ctVar.a(new fb7(this));
                    AtomicBoolean atomicBoolean = ctVar.a;
                    AtomicBoolean atomicBoolean2 = ctVar.b;
                    if (!atomicBoolean2.get()) {
                        if (bf.v()) {
                            z2 = true;
                            if (!z2) {
                                this.a = 300000;
                                return true;
                            }
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean.set(true);
                            }
                        }
                    }
                    z2 = atomicBoolean.get();
                    if (!z2) {
                    }
                }
                return true;
            case 7:
                b((i82) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    hb7 hb7Var4 = (hb7) concurrentHashMap.get(message.obj);
                    vy8.d(hb7Var4.o.t);
                    if (hb7Var4.k) {
                        hb7Var4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                ri riVar = this.s;
                riVar.getClass();
                ni niVar = new ni(riVar);
                while (niVar.hasNext()) {
                    hb7 hb7Var5 = (hb7) concurrentHashMap.remove((cf) niVar.next());
                    if (hb7Var5 != null) {
                        hb7Var5.n();
                    }
                }
                riVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    hb7 hb7Var6 = (hb7) concurrentHashMap.get(message.obj);
                    o82 o82Var = hb7Var6.o;
                    vy8.d(o82Var.t);
                    boolean z3 = hb7Var6.k;
                    if (z3) {
                        if (z3) {
                            o82 o82Var2 = hb7Var6.o;
                            cf cfVar = hb7Var6.c;
                            o82Var2.t.removeMessages(11, cfVar);
                            o82Var2.t.removeMessages(9, cfVar);
                            hb7Var6.k = false;
                        }
                        hb7Var6.g(o82Var.f.c(o82Var.e, k82.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
                        hb7Var6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    hb7 hb7Var7 = (hb7) concurrentHashMap.get(message.obj);
                    vy8.d(hb7Var7.o.t);
                    f82 f82Var = hb7Var7.b;
                    if (f82Var.q() && hb7Var7.f.isEmpty()) {
                        by5 by5Var = hb7Var7.d;
                        if (((Map) by5Var.b).isEmpty() && ((Map) by5Var.c).isEmpty()) {
                            f82Var.d("Timing out service connection.");
                            return true;
                        }
                        hb7Var7.h();
                    }
                    return true;
                }
                return true;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                message.obj.getClass();
                be4.c();
                return false;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ib7 ib7Var = (ib7) message.obj;
                if (concurrentHashMap.containsKey(ib7Var.a)) {
                    hb7 hb7Var8 = (hb7) concurrentHashMap.get(ib7Var.a);
                    if (hb7Var8.l.contains(ib7Var) && !hb7Var8.k) {
                        if (hb7Var8.b.q()) {
                            hb7Var8.d();
                            return true;
                        }
                        hb7Var8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                ib7 ib7Var2 = (ib7) message.obj;
                if (concurrentHashMap.containsKey(ib7Var2.a)) {
                    hb7 hb7Var9 = (hb7) concurrentHashMap.get(ib7Var2.a);
                    if (hb7Var9.l.remove(ib7Var2)) {
                        o82 o82Var3 = hb7Var9.o;
                        o82Var3.t.removeMessages(15, ib7Var2);
                        o82Var3.t.removeMessages(16, ib7Var2);
                        nt1 nt1Var = ib7Var2.b;
                        LinkedList<mc7> linkedList = hb7Var9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (mc7 mc7Var2 : linkedList) {
                            if ((mc7Var2 instanceof pb7) && (f = ((pb7) mc7Var2).f(hb7Var9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!rx8.a(f[i5], nt1Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(mc7Var2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            mc7 mc7Var3 = (mc7) arrayList.get(i6);
                            linkedList.remove(mc7Var3);
                            mc7Var3.b(new gs6(nt1Var));
                        }
                    }
                }
                return true;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                xd6 xd6Var = this.c;
                if (xd6Var != null) {
                    if (xd6Var.a > 0 || f()) {
                        wt1 wt1Var = this.d;
                        if (wt1Var == null) {
                            wt1Var = new wt1(context, veVar, yd6Var, h82.c);
                            this.d = wt1Var;
                        }
                        wt1Var.h(xd6Var);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ob7 ob7Var = (ob7) message.obj;
                long j = ob7Var.c;
                bv3 bv3Var = ob7Var.a;
                int i7 = ob7Var.b;
                if (j == 0) {
                    xd6 xd6Var2 = new xd6(i7, Arrays.asList(bv3Var));
                    wt1 wt1Var2 = this.d;
                    if (wt1Var2 == null) {
                        wt1Var2 = new wt1(context, veVar, yd6Var, h82.c);
                        this.d = wt1Var2;
                    }
                    wt1Var2.h(xd6Var2);
                    return true;
                }
                xd6 xd6Var3 = this.c;
                if (xd6Var3 != null) {
                    List list = xd6Var3.b;
                    if (xd6Var3.a != i7 || (list != null && list.size() >= ob7Var.d)) {
                        ya5Var.removeMessages(17);
                        xd6 xd6Var4 = this.c;
                        if (xd6Var4 != null) {
                            if (xd6Var4.a > 0 || f()) {
                                wt1 wt1Var3 = this.d;
                                if (wt1Var3 == null) {
                                    wt1Var3 = new wt1(context, veVar, yd6Var, h82.c);
                                    this.d = wt1Var3;
                                }
                                wt1Var3.h(xd6Var4);
                            }
                            this.c = null;
                        }
                    } else {
                        xd6 xd6Var5 = this.c;
                        if (xd6Var5.b == null) {
                            xd6Var5.b = new ArrayList();
                        }
                        xd6Var5.b.add(bv3Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(bv3Var);
                    this.c = new xd6(i7, arrayList2);
                    ya5Var.sendMessageDelayed(ya5Var.obtainMessage(17), j);
                    return true;
                }
                return true;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                this.b = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 20);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }
}
