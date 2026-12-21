package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.uf3;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public final class cn2 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public cn2(vb7 vb7Var) {
        this.a = (byte) 22;
        Objects.requireNonNull(vb7Var);
        this.b = vb7Var;
    }

    private final void a() {
        g07 g07Var = (g07) this.b;
        synchronized (g07Var.a) {
            if (g07Var.b()) {
                Log.e("WakeLock", String.valueOf(g07Var.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                g07Var.d();
                if (g07Var.b()) {
                    g07Var.c = 1;
                    g07Var.e();
                }
            }
        }
    }

    private final void b() {
        jj7 jj7Var = (jj7) this.b;
        synchronized (jj7.i) {
            if (jj7Var.d()) {
                jj7Var.f(15);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogInterface.OnDismissListener onDismissListener;
        Dialog dialog;
        Object obj;
        r5 r5Var;
        ow7 ow7Var;
        zs7 zs7Var;
        switch (this.a) {
            case 0:
                mn2 mn2Var = (mn2) this.b;
                if (mn2Var.mSelected == null || !mn2Var.scrollIfNecessary()) {
                    return;
                }
                RecyclerView.ViewHolder qVar = mn2Var.mSelected;
                if (qVar != null) {
                    mn2Var.moveIfNecessary(qVar);
                }
                mn2Var.mRecyclerView.removeCallbacks(mn2Var.mScrollRunnable);
                RecyclerView recyclerView = mn2Var.mRecyclerView;
                WeakHashMap weakHashMap = mw6.a;
                recyclerView.postOnAnimation(this);
                return;
            case 1:
                gx2 gx2Var = (gx2) this.b;
                pl1 pl1Var = gx2Var.c;
                ar arVar = gx2Var.a;
                if (gx2Var.v) {
                    if (gx2Var.s) {
                        gx2Var.s = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        arVar.d = currentAnimationTimeMillis;
                        arVar.f = -1L;
                        arVar.e = currentAnimationTimeMillis;
                        arVar.g = 0.5f;
                    }
                    if ((arVar.f > 0 && AnimationUtils.currentAnimationTimeMillis() > arVar.f + arVar.h) || !gx2Var.e()) {
                        gx2Var.v = false;
                        return;
                    }
                    if (gx2Var.t) {
                        gx2Var.t = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        pl1Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (arVar.e == 0) {
                        h12.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = arVar.a(currentAnimationTimeMillis2);
                    long j = currentAnimationTimeMillis2 - arVar.e;
                    arVar.e = currentAnimationTimeMillis2;
                    gx2Var.x.scrollListBy((int) (j * ((a * 4.0f) + ((-4.0f) * a * a)) * arVar.c));
                    WeakHashMap weakHashMap2 = mw6.a;
                    pl1Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                }
            case 3:
                sd1 sd1Var = (sd1) this.b;
                sd1Var.b.endViewTransition(sd1Var.c);
                sd1Var.d.d();
                return;
            case 4:
                x22.a(4, (ArrayList) this.b);
                return;
            case 5:
                eg1 eg1Var = (eg1) this.b;
                onDismissListener = eg1Var.mOnDismissListener;
                dialog = eg1Var.mDialog;
                onDismissListener.onDismiss(dialog);
                return;
            case 6:
                ie ieVar = (ie) this.b;
                ieVar.a(true);
                ieVar.invalidateSelf();
                return;
            case 7:
                pl1 pl1Var2 = (pl1) this.b;
                pl1Var2.s = null;
                pl1Var2.drawableStateChanged();
                return;
            case 8:
                dx1 dx1Var = (dx1) this.b;
                Context context = dx1Var.getContext();
                if (context == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                dx1Var.c.d(1);
                px pxVar = dx1Var.c;
                String string = context.getString(2131689605);
                ay3 ay3Var = pxVar.y;
                if (ay3Var == null) {
                    ay3Var = new ay3();
                    pxVar.y = ay3Var;
                }
                px.f(ay3Var, string);
                return;
            case 9:
                tz1 tz1Var = (tz1) this.b;
                if (tz1Var.t.computeScrollOffset()) {
                    tz1Var.a.l(r2.getCurrY());
                    tz1Var.postOnAnimation(this);
                    return;
                }
                return;
            case 10:
                ((m12) this.b).startPostponedEnterTransition();
                return;
            case 11:
                ((l22) this.b).x(true);
                return;
            case 12:
                synchronized (((by2) this.b).a) {
                    obj = ((by2) this.b).f;
                    ((by2) this.b).f = by2.k;
                }
                ((by2) this.b).h(obj);
                return;
            case 13:
                ((ry2) this.b).c();
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                uf3 uf3Var = (uf3) this.b;
                uf3Var.h(true);
                uf3Var.P.requestLayout();
                uf3Var.P.getViewTreeObserver().addOnGlobalLayoutListener(new qg(uf3Var, (byte) 3));
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                uf3 uf3Var2 = ((sf3) this.b).b;
                if (uf3Var2.X != null) {
                    uf3Var2.X = null;
                    if (uf3Var2.n0) {
                        uf3Var2.o(uf3Var2.o0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((vf1) this.b).c();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (r5Var = actionMenuView.F) == null) {
                    return;
                }
                r5Var.l();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                hx6 hx6Var = (hx6) this.b;
                hx6Var.setScrollState(0);
                hx6Var.populate();
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                va7 va7Var = (va7) this.b;
                k82 k82Var = va7Var.d;
                Context context2 = va7Var.c;
                k82Var.getClass();
                if (w82.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context2.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e2) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e2);
                    return;
                }
            case 20:
                ((hb7) this.b).a();
                return;
            case 21:
                f82 f82Var = ((hb7) ((vn5) this.b).b).b;
                f82Var.d(f82Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 22:
                ((vb7) this.b).k.b(new sz0(4, null, null));
                return;
            case 23:
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                bd7 bd7Var = (bd7) this.b;
                ReentrantLock reentrantLock = bd7Var.o;
                reentrantLock.lock();
                try {
                    bd7Var.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                a();
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                b();
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                hm7 hm7Var = (hm7) this.b;
                yv yvVar = hm7Var.d;
                yvVar.k(0);
                kw kwVar = et7.i;
                yvVar.j(24, kwVar);
                hm7Var.c(kwVar);
                return;
            default:
                ky7 ky7Var = (ky7) this.b;
                if (ky7Var == null || (ow7Var = ky7Var.l) == null) {
                    return;
                }
                this.b = null;
                if (ow7Var.isDone()) {
                    Object obj2 = ky7Var.a;
                    if (obj2 == null) {
                        if (ow7Var.isDone()) {
                            if (ot7.h.f(ky7Var, null, ky7.h(ow7Var))) {
                                ky7.j(ky7Var);
                                return;
                            }
                            return;
                        }
                        xs7 xs7Var = new xs7(ky7Var, ow7Var);
                        if (ot7.h.f(ky7Var, null, xs7Var)) {
                            try {
                                ow7Var.b(xs7Var, ou7.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    zs7Var = new zs7(th);
                                } catch (Error | Exception unused) {
                                    zs7Var = zs7.b;
                                }
                                ot7.h.f(ky7Var, xs7Var, zs7Var);
                                return;
                            }
                        }
                        obj2 = ky7Var.a;
                    }
                    if (obj2 instanceof ws7) {
                        ow7Var.cancel(((ws7) obj2).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = ky7Var.n;
                    ky7Var.n = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (ot7.h.f(ky7Var, null, new zs7(new xx7(str)))) {
                                ky7.j(ky7Var);
                            }
                            throw th2;
                        }
                    }
                    if (ot7.h.f(ky7Var, null, new zs7(new xx7(str + ": " + ow7Var.toString())))) {
                        ky7.j(ky7Var);
                    }
                    return;
                } finally {
                    ow7Var.cancel(true);
                }
        }
    }

    public /* synthetic */ cn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ cn2() {
        this.a = (byte) 29;
    }

    public cn2(uc7 uc7Var, i8 i8Var) {
        this.a = (byte) 23;
        this.b = i8Var;
    }
}
