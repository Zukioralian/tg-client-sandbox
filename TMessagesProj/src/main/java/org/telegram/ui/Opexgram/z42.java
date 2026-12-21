package org.telegram.ui.Opexgram;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import androidx.car.app.navigation.model.Maneuver;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public final class z42 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ z42(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        hh9 hh9Var = (hh9) this.b;
        synchronized (hh9Var) {
            if (iBinder == null) {
                hh9Var.b("Null service connection");
                return;
            }
            try {
                hh9Var.c = new fj9(iBinder);
                hh9Var.a = (byte) 2;
                ((ScheduledExecutorService) hh9Var.f.c).execute(new nw8(hh9Var, (byte) 1));
            } catch (RemoteException e) {
                hh9Var.b(e.getMessage());
            }
        }
    }

    private final void b() {
        al9 al9Var = (al9) this.c;
        hh9 hh9Var = (hh9) this.b;
        int i = al9Var.a;
        synchronized (hh9Var) {
            SparseArray sparseArray = hh9Var.e;
            al9 al9Var2 = (al9) sparseArray.get(i);
            if (al9Var2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                al9Var2.c(new wo("Timed out waiting for response", null));
                hh9Var.d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:

        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:

        ((java.lang.Runnable) r10.b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:

        r10.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:

        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:

        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:

        fr5.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:

        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((fr5) this.c).b) {
                    if (!z) {
                        fr5 fr5Var = (fr5) this.c;
                        if (fr5Var.c != 4) {
                            fr5Var.d++;
                            fr5Var.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((fr5) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((fr5) this.c).c = 1;
                    }
                }
                if (!z2) {
                    return;
                }
                this.b = null;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        gh2 gh2Var;
        gh2 ko9Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        hc0 hc0Var;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                y42 y42Var = (y42) this.c;
                hx2 hx2Var = (hx2) this.b;
                if (hx2Var instanceof q1) {
                    q1 q1Var = (q1) hx2Var;
                    if (q1Var instanceof l1) {
                        Object obj = q1Var.a;
                        if (obj instanceof g1) {
                            th = ((g1) obj).a;
                        }
                    }
                    if (th != null) {
                        y42Var.k(th);
                        return;
                    }
                }
                try {
                    y42Var.onSuccess(lo8.a(hx2Var));
                    return;
                } catch (ExecutionException e) {
                    y42Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    y42Var.k(th2);
                    return;
                }
            case 1:
                ArrayList arrayList = ((xd1) this.c).b;
                nx5 nx5Var = (nx5) this.b;
                if (arrayList.contains(nx5Var)) {
                    rq5.h(nx5Var.a, nx5Var.c.mView);
                    return;
                }
                return;
            case 2:
                ((b6) this.b).a = this.c;
                return;
            case 3:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = c6.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        c6.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 4:
                ((eh) ((j95) this.b).b).f((Typeface) this.c);
                return;
            case 5:
                ((wd1) this.b).d();
                if (l22.G(2)) {
                    Log.v("FragmentManager", "Transition for operation " + ((nx5) this.c) + "has completed");
                    return;
                }
                return;
            case 6:
                cv2 cv2Var = (cv2) this.c;
                w21 w21Var = cv2Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        c18.a(zo1.a, th4);
                    }
                    Runnable f = cv2Var.f();
                    if (f == null) {
                        return;
                    }
                    this.b = f;
                    i++;
                    if (i >= 16 && w21Var.d(cv2Var)) {
                        w21Var.c(cv2Var, this);
                        return;
                    }
                }
                break;
            case 7:
                ((j02) this.b).accept(this.c);
                return;
            case 8:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((fr5) this.c).b) {
                        ((fr5) this.c).c = 1;
                        throw e3;
                    }
                }
            case 9:
                zd5 zd5Var = (zd5) this.c;
                try {
                    ((zd5) this.b).get();
                    zd5Var.k(null);
                    return;
                } catch (Exception e4) {
                    zd5Var.l(e4);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                qi qiVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ki) qiVar.values()).iterator();
                while (it.hasNext()) {
                    ((hx2) it.next()).cancel(false);
                }
                qiVar.clear();
                shortcutInfoCompatSaverImpl.h((zd5) this.b);
                return;
            case 11:
                if (((zd5) this.b).a instanceof p2) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((zd5) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((zd5) this.b).l(e5);
                    return;
                }
            case 12:
                sz0 sz0Var = (sz0) this.b;
                jb7 jb7Var = (jb7) this.c;
                o82 o82Var = jb7Var.f;
                f82 f82Var = jb7Var.a;
                hb7 hb7Var = (hb7) o82Var.p.get(jb7Var.b);
                if (hb7Var != null) {
                    if (!sz0Var.c()) {
                        hb7Var.l(sz0Var, null);
                        return;
                    }
                    jb7Var.e = true;
                    if (f82Var.w()) {
                        if (!jb7Var.e || (gh2Var = jb7Var.c) == null) {
                            return;
                        }
                        f82Var.j(gh2Var, jb7Var.d);
                        return;
                    }
                    try {
                        f82Var.j(null, f82Var.w() ? f82Var.E : Collections.EMPTY_SET);
                        return;
                    } catch (SecurityException e6) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
                        f82Var.d("Failed to get service from broker.");
                        hb7Var.l(new sz0(10, null, null), null);
                        return;
                    }
                }
                return;
            case 13:
                vb7 vb7Var = (vb7) this.c;
                rc7 rc7Var = (rc7) this.b;
                sz0 sz0Var2 = rc7Var.b;
                if (sz0Var2.c()) {
                    cd7 cd7Var = rc7Var.c;
                    vy8.h(cd7Var);
                    sz0 sz0Var3 = cd7Var.c;
                    if (!sz0Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(sz0Var3)), new Exception());
                        vb7Var.k.b(sz0Var3);
                        vb7Var.j.c();
                        return;
                    }
                    jb7 jb7Var2 = vb7Var.k;
                    IBinder iBinder = cd7Var.b;
                    if (iBinder == null) {
                        ko9Var = null;
                    } else {
                        int i2 = z3.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        ko9Var = queryLocalInterface instanceof gh2 ? (gh2) queryLocalInterface : new ko9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                    }
                    Set set = vb7Var.f;
                    jb7Var2.getClass();
                    if (ko9Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        jb7Var2.b(new sz0(4, null, null));
                    } else {
                        jb7Var2.c = ko9Var;
                        jb7Var2.d = set;
                        if (jb7Var2.e) {
                            jb7Var2.a.j(ko9Var, set);
                        }
                    }
                } else {
                    vb7Var.k.b(sz0Var2);
                }
                vb7Var.j.c();
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                Future future = (Future) this.b;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.c;
                future.cancel(true);
                kq7.h("BillingClient", "Async task is taking too long, cancel it!");
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                yv yvVar = (yv) this.b;
                x55 x55Var = (x55) this.c;
                kw kwVar = et7.i;
                yvVar.x(24, 9, kwVar);
                eo7 eo7Var = qo7.b;
                x55Var.a(kwVar, br7.e);
                return;
            case 16:
                ((bm7) this.b).t((wg3) this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                mo7 mo7Var = ((fo7) this.b).c;
                re7 re7Var = (re7) this.c;
                y03 y03Var = mo7.H;
                String str = re7Var.a;
                if (ua0.d(str, mo7Var.v)) {
                    z = false;
                } else {
                    mo7Var.v = str;
                    z = true;
                }
                mo7.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(mo7Var.o));
                ur9 ur9Var = mo7Var.E;
                if (ur9Var != null && (z || mo7Var.o)) {
                    ur9Var.d();
                }
                mo7Var.o = false;
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                a();
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                b();
                return;
            case 20:
                ((ve7) this.c).c.onMessageReceived((bf8) this.b);
                return;
            case 21:
                zq9 zq9Var = (zq9) this.b;
                df7 df7Var = (df7) this.c;
                y03 y03Var2 = zq9.X;
                gi giVar = df7Var.d;
                qj7 qj7Var = df7Var.f;
                gi giVar2 = zq9Var.F;
                ur9 ur9Var2 = zq9Var.H;
                if (!ua0.d(giVar, giVar2)) {
                    zq9Var.F = giVar;
                    ur9Var2.c();
                }
                double d = df7Var.a;
                if (Double.isNaN(d) || Math.abs(d - zq9Var.P) <= 1.0E-7d) {
                    z2 = false;
                } else {
                    zq9Var.P = d;
                    z2 = true;
                }
                boolean z5 = df7Var.b;
                if (z5 != zq9Var.M) {
                    zq9Var.M = z5;
                    z2 = true;
                }
                Double.isNaN(df7Var.h);
                y03 y03Var3 = zq9.X;
                y03Var3.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(zq9Var.O));
                if (ur9Var2 != null && (z2 || zq9Var.O)) {
                    ur9Var2.f();
                }
                int i3 = df7Var.c;
                if (i3 != zq9Var.R) {
                    zq9Var.R = i3;
                    z3 = true;
                } else {
                    z3 = false;
                }
                y03Var3.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(zq9Var.O));
                if (ur9Var2 != null && (z3 || zq9Var.O)) {
                    ur9Var2.a();
                }
                int i4 = df7Var.e;
                if (i4 != zq9Var.S) {
                    zq9Var.S = i4;
                    z4 = true;
                } else {
                    z4 = false;
                }
                y03Var3.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(zq9Var.O));
                if (ur9Var2 != null && (z4 || zq9Var.O)) {
                    ur9Var2.e();
                }
                if (!ua0.d(zq9Var.Q, qj7Var)) {
                    zq9Var.Q = qj7Var;
                }
                zq9Var.O = false;
                return;
            case 22:
                ax1 ax1Var = (ax1) this.b;
                AtomicReference atomicReference = (AtomicReference) ax1Var.d;
                vy8.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    ax1Var.C();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        ax1Var.C();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            case 23:
                ((ve7) this.c).c.onConnectedNodes((ArrayList) this.b);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((ve7) this.c).c.onNotificationReceived((f69) this.b);
                return;
            default:
                gm7 gm7Var = (gm7) this.b;
                r37 r37Var = ((ve7) this.c).c;
                gm7Var.b(r37Var);
                hc0Var = r37Var.zzh;
                gm7Var.b(hc0Var);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pw3 pw3Var = new pw3(z42.class.getSimpleName(), (byte) 0);
                pr1 pr1Var = new pr1((byte) 20, false);
                ((pr1) pw3Var.d).c = pr1Var;
                pw3Var.d = pr1Var;
                pr1Var.b = (y42) obj;
                return pw3Var.toString();
            case 8:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((fr5) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z42(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public z42(fr5 fr5Var) {
        this.a = (byte) 8;
        this.c = fr5Var;
    }
}
