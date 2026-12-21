package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

public final class a76 implements xl3, pb5, lb7, OnFailureListener, jx2, OnCompleteListener, pr5, oe7 {
    public final /* synthetic */ byte a;
    public final Object b;

    public a76(Context context) {
        boolean isEmpty;
        this.a = (byte) 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                e();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // xl3
    public final boolean a(zl3 zl3Var, MenuItem menuItem) {
        return false;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        byte b2 = 1;
        switch (b) {
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                nc7 nc7Var = (nc7) ((ab7) obj).k();
                Parcel c = nc7Var.c();
                rb7.b(c, (za7) obj3);
                try {
                    nc7Var.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 6:
                o88 o88Var = new o88((TaskCompletionSource) obj2, (byte) 0);
                mm9 mm9Var = (mm9) ((lh9) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mm9Var.b);
                int i = aq7.a;
                obtain.writeStrongBinder(o88Var);
                obtain.writeInt(1);
                ((o55) obj3).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    mm9Var.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 11:
                mw8 mw8Var = new mw8((TaskCompletionSource) obj2, b2);
                j88 j88Var = (j88) ((r99) obj).k();
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i2 = lq7.a;
                obtain3.writeStrongBinder(mw8Var);
                obtain3.writeInt(1);
                ((ok2) obj3).writeToParcel(obtain3, 0);
                j88Var.a(obtain3, 1);
                return;
            default:
                cm2 cm2Var = new cm2((TaskCompletionSource) obj2, (byte) 1);
                jh2 jh2Var = (jh2) ((oi2) obj).k();
                df dfVar = new df(new wx0(-1, -1, 0, true), false);
                dfVar.c = false;
                Parcel obtain4 = Parcel.obtain();
                obtain4.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i3 = dq7.a;
                obtain4.writeStrongBinder(cm2Var);
                dq7.b(obtain4, (GetCredentialRequest) obj3);
                dq7.b(obtain4, dfVar);
                ((hh2) jh2Var).a(obtain4, 1);
                return;
        }
    }

    @Override // jx2
    public final void b(Object obj) {
        ix2 ix2Var;
        switch (this.a) {
            case 8:
                ((vz2) obj).onLocationResult((LocationResult) this.b);
                return;
            default:
                zk zkVar = ((tv7) this.b).b;
                synchronized (zkVar) {
                    zkVar.b = false;
                    ix2Var = ((kx2) zkVar.c).b;
                }
                if (ix2Var != null) {
                    ((wt1) zkVar.d).c(ix2Var, 2441);
                    return;
                }
                return;
        }
    }

    @Override // oe7
    public final void c(Bitmap bitmap) {
        y03 y03Var = lq9.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int c = (int) x93.c(f, 9.0f, 16.0f, 0.5f);
            float f2 = (c - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, c, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((lq9) this.b).e(bitmap2, 0);
    }

    @Override // lb7
    public final void d(sz0 sz0Var) {
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            bd7Var.m = sz0Var;
            bd7Var.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final synchronized void e() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    public final boolean f() {
        mb7 mb7Var = ((ya7) this.b).d;
        return mb7Var != null && mb7Var.g();
    }

    @Override // xl3
    public final void i(zl3 zl3Var) {
        Toolbar toolbar = (Toolbar) this.b;
        r5 r5Var = toolbar.a.F;
        if (r5Var == null || !r5Var.k()) {
            Iterator it = toolbar.S.b.iterator();
            while (it.hasNext()) {
                ((f22) ((um3) it.next())).a.s(zl3Var);
            }
        }
    }

    @Override // lb7
    public final void m(int i) {
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            if (bd7Var.n) {
                bd7Var.n = false;
                bd7Var.b.m(i);
                bd7Var.m = null;
                bd7Var.l = null;
            } else {
                bd7Var.n = true;
                bd7Var.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((CountDownLatch) obj).countDown();
                break;
            default:
                sa0.h((sa0) ((if7) obj).c, "launchApplication", task);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        kn7 kn7Var = (kn7) this.b;
        kn7Var.getClass();
        y03 y03Var = kn7.i;
        Log.w(y03Var.a, y03Var.d("Fail to store SessionState", new Object[0]), exc);
        kn7Var.b(100);
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionEnded(jr5 jr5Var, int i) {
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19.a(x19Var, i);
    }

    @Override // pr5
    public final /* synthetic */ void onSessionEnding(jr5 jr5Var) {
        ((x19) this.b).h = (sa0) jr5Var;
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionResumeFailed(jr5 jr5Var, int i) {
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19.a(x19Var, i);
    }

    @Override // pr5
    public final void onSessionResumed(jr5 jr5Var, boolean z) {
        x19.j.b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z));
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19Var.c();
        vy8.h(x19Var.g);
        sd9 b = x19Var.c.b(x19Var.g);
        gd9 m = hd9.m(b.d());
        m.c();
        hd9.p((hd9) m.b, z);
        b.c();
        ud9.p((ud9) b.b, (hd9) m.a());
        x19Var.a.a((ud9) b.a(), 227);
        x19.b(x19Var);
        x19Var.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1  */
    @Override // pr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSessionResuming(jr5 jr5Var, String str) {
        g69 g69Var;
        y03 y03Var = x19.j;
        boolean z = false;
        y03Var.b("onSessionResuming with sessionId = %s", str);
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        SharedPreferences sharedPreferences = x19Var.f;
        boolean g = x19Var.g(str);
        dg7 dg7Var = x19Var.b;
        if (g) {
            y03Var.b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            vy8.h(x19Var.g);
        } else {
            if (sharedPreferences == null) {
                y03 y03Var2 = g69.k;
            } else {
                g69Var = new g69(dg7Var);
                g69Var.i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    g69Var.b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        g69Var.c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            g69Var.d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                g69Var.e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    g69Var.f = sharedPreferences.getString("receiver_session_id", "");
                                    g69Var.g = sharedPreferences.getInt("device_capabilities", 0);
                                    g69Var.h = sharedPreferences.getString("device_model_name", "");
                                    g69Var.j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    x19Var.g = g69Var;
                                    if (x19Var.g(str)) {
                                        y03Var.b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        g69 g69Var2 = new g69(dg7Var);
                                        g69.l++;
                                        x19Var.g = g69Var2;
                                        sa0 sa0Var = x19Var.h;
                                        if (sa0Var != null && sa0Var.g.f) {
                                            z = true;
                                        }
                                        g69Var2.i = z;
                                        y03 y03Var3 = pa0.l;
                                        vy8.e("Must be called from the main thread.");
                                        pa0 pa0Var = pa0.n;
                                        vy8.h(pa0Var);
                                        vy8.e("Must be called from the main thread.");
                                        g69Var2.b = pa0Var.e.a;
                                        g69 g69Var3 = x19Var.g;
                                        vy8.h(g69Var3);
                                        g69Var3.f = str;
                                    } else {
                                        y03Var.b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        vy8.h(x19Var.g);
                                        g69.l = x19Var.g.d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            g69Var = null;
            x19Var.g = g69Var;
            if (x19Var.g(str)) {
            }
        }
        vy8.h(x19Var.g);
        sd9 b = x19Var.c.b(x19Var.g);
        gd9 m = hd9.m(b.d());
        m.c();
        hd9.r((hd9) m.b, 10);
        b.e((hd9) m.a());
        gd9 m2 = hd9.m(b.d());
        m2.c();
        hd9.p((hd9) m2.b, true);
        b.c();
        ud9.p((ud9) b.b, (hd9) m2.a());
        x19Var.a.a((ud9) b.a(), 226);
    }

    @Override // pr5
    public final /* bridge */ /* synthetic */ void onSessionStartFailed(jr5 jr5Var, int i) {
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19.a(x19Var, i);
    }

    @Override // pr5
    public final void onSessionStarted(jr5 jr5Var, String str) {
        x19.j.b("onSessionStarted with sessionId = %s", str);
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19Var.c();
        g69 g69Var = x19Var.g;
        g69Var.f = str;
        x19Var.a.a((ud9) x19Var.c.b(g69Var).a(), 222);
        x19.b(x19Var);
        x19Var.e();
    }

    @Override // pr5
    public final void onSessionStarting(jr5 jr5Var) {
        y03 y03Var = x19.j;
        y03Var.b("onSessionStarting", new Object[0]);
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        if (x19Var.g != null) {
            Log.w(y03Var.a, y03Var.d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        x19Var.d();
        x99 x99Var = x19Var.c;
        g69 g69Var = x19Var.g;
        sd9 b = x99Var.b(g69Var);
        if (g69Var.j == 1) {
            gd9 m = hd9.m(b.d());
            m.c();
            hd9.r((hd9) m.b, 17);
            b.e((hd9) m.a());
        }
        x19Var.a.a((ud9) b.a(), 221);
    }

    @Override // pr5
    public final void onSessionSuspended(jr5 jr5Var, int i) {
        x19.j.b("onSessionSuspended with reason = %d", Integer.valueOf(i));
        x19 x19Var = (x19) this.b;
        x19Var.h = (sa0) jr5Var;
        x19Var.c();
        vy8.h(x19Var.g);
        x19Var.a.a(x19Var.c.a(x19Var.g, i), 225);
        x19.b(x19Var);
        x19Var.e.removeCallbacks(x19Var.d);
    }

    @Override // lb7
    public final void r(Bundle bundle) {
        bd7 bd7Var = (bd7) this.b;
        ReentrantLock reentrantLock = bd7Var.o;
        reentrantLock.lock();
        try {
            bd7Var.m = sz0.f;
            bd7Var.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ a76(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ a76(wt1 wt1Var, o55 o55Var) {
        this.a = (byte) 6;
        this.b = o55Var;
    }
}
