package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Field;
import java.util.HashSet;

public final class sa0 extends jr5 {
    public static final y03 m = new y03("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final vh7 e;
    public final ra0 f;
    public final bm7 g;
    public final lq9 h;
    public mo7 i;
    public sb5 j;
    public CastDevice k;
    public j95 l;

    public sa0(Context context, String str, String str2, ra0 ra0Var, bm7 bm7Var, lq9 lq9Var) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ra0Var;
        this.g = bm7Var;
        this.h = lq9Var;
        xh2 f = f();
        if7 if7Var = new if7(this);
        y03 y03Var = hg7.a;
        vh7 vh7Var = null;
        if (f != null) {
            try {
                vh7Var = hg7.b(context).x(ra0Var, f, if7Var);
            } catch (RemoteException | ew3 e) {
                hg7.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", dh7.class.getSimpleName());
            }
        }
        this.e = vh7Var;
    }

    public static void g(sa0 sa0Var, int i) {
        lq9 lq9Var = sa0Var.h;
        if (lq9Var.q) {
            lq9Var.q = false;
            sb5 sb5Var = lq9Var.n;
            if (sb5Var != null) {
                yk9 yk9Var = lq9Var.m;
                vy8.e("Must be called from the main thread.");
                if (yk9Var != null) {
                    sb5Var.i.remove(yk9Var);
                }
            }
            lq9Var.c.r(null);
            wv0 wv0Var = lq9Var.h;
            if (wv0Var != null) {
                wv0Var.q();
                wv0Var.e = null;
            }
            wv0 wv0Var2 = lq9Var.i;
            if (wv0Var2 != null) {
                wv0Var2.q();
                wv0Var2.e = null;
            }
            oi3 oi3Var = lq9Var.p;
            if (oi3Var != null) {
                oi3Var.c(null, null);
                lq9Var.p.d(new MediaMetadataCompat(new Bundle()));
                lq9Var.j(0, null);
            }
            oi3 oi3Var2 = lq9Var.p;
            if (oi3Var2 != null) {
                oi3Var2.b(false);
                bi3 bi3Var = lq9Var.p.a;
                MediaSession mediaSession = bi3Var.a;
                bi3Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
                    }
                }
                mediaSession.setCallback(null);
                bi3Var.b.a.set(null);
                mediaSession.release();
                lq9Var.p = null;
            }
            lq9Var.n = null;
            lq9Var.o = null;
            lq9Var.h();
            if (i == 0) {
                lq9Var.i();
            }
        }
        mo7 mo7Var = sa0Var.i;
        if (mo7Var != null) {
            rd6 b = sd6.b();
            b.a = do9.d;
            b.d = (char) 8403;
            mo7Var.e(1, b.a());
            mo7Var.h();
            ix2 ix2Var = vg5.i(mo7Var.g, mo7Var.l, "castDeviceControllerListenerKey").b;
            vy8.i(ix2Var, "Key must not be null");
            mo7Var.c(ix2Var, 8415);
            sa0Var.i = null;
        }
        sa0Var.k = null;
        sb5 sb5Var2 = sa0Var.j;
        if (sb5Var2 != null) {
            sb5Var2.v(null);
            sa0Var.j = null;
        }
    }

    public static void h(sa0 sa0Var, String str, Task task) {
        y03 y03Var = m;
        vh7 vh7Var = sa0Var.e;
        if (vh7Var == null) {
            return;
        }
        byte b = 0;
        try {
            if (!task.isSuccessful()) {
                Exception exception = task.getException();
                if (!(exception instanceof we)) {
                    jh7 jh7Var = (jh7) vh7Var;
                    Parcel p = jh7Var.p();
                    p.writeInt(2476);
                    jh7Var.t(p, 5);
                    return;
                }
                int statusCode = ((we) exception).getStatusCode();
                jh7 jh7Var2 = (jh7) vh7Var;
                Parcel p2 = jh7Var2.p();
                p2.writeInt(statusCode);
                jh7Var2.t(p2, 5);
                return;
            }
            ej9 ej9Var = (ej9) task.getResult();
            Status status = ej9Var.a;
            if (!status.b()) {
                y03Var.b("%s() -> failure result", str);
                int i = status.a;
                jh7 jh7Var3 = (jh7) vh7Var;
                Parcel p3 = jh7Var3.p();
                p3.writeInt(i);
                jh7Var3.t(p3, 5);
                return;
            }
            y03Var.b("%s() -> success result", str);
            sb5 sb5Var = new sb5(new ni7());
            sa0Var.j = sb5Var;
            sb5Var.v(sa0Var.i);
            sa0Var.j.p(new yk9(sa0Var, b));
            sa0Var.j.u();
            lq9 lq9Var = sa0Var.h;
            sb5 sb5Var2 = sa0Var.j;
            vy8.e("Must be called from the main thread.");
            lq9Var.a(sb5Var2, sa0Var.k);
            gi giVar = ej9Var.b;
            vy8.h(giVar);
            String str2 = ej9Var.c;
            String str3 = ej9Var.d;
            vy8.h(str3);
            boolean z = ej9Var.e;
            jh7 jh7Var4 = (jh7) vh7Var;
            Parcel p4 = jh7Var4.p();
            wp7.c(p4, giVar);
            p4.writeString(str2);
            p4.writeString(str3);
            p4.writeInt(z ? 1 : 0);
            jh7Var4.t(p4, 4);
        } catch (RemoteException e) {
            y03Var.a(e, "Unable to call %s on %s.", "methods", vh7.class.getSimpleName());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Bundle bundle) {
        boolean z;
        vj7 vj7Var = this.a;
        y03 y03Var = jr5.b;
        CastDevice b = CastDevice.b(bundle);
        this.k = b;
        if (b != null) {
            mo7 mo7Var = this.i;
            if (mo7Var != null) {
                rd6 b2 = sd6.b();
                b2.a = do9.d;
                b2.d = (char) 8403;
                mo7Var.e(1, b2.a());
                mo7Var.h();
                ix2 ix2Var = vg5.i(mo7Var.g, mo7Var.l, "castDeviceControllerListenerKey").b;
                vy8.i(ix2Var, "Key must not be null");
                mo7Var.c(ix2Var, 8415);
                this.i = null;
            }
            m.b("Acquiring a connection to Google Play Services for %s", this.k);
            CastDevice castDevice = this.k;
            vy8.h(castDevice);
            Bundle bundle2 = new Bundle();
            ra0 ra0Var = this.f;
            qa0 qa0Var = ra0Var == null ? null : ra0Var.f;
            c34 c34Var = qa0Var != null ? qa0Var.d : null;
            boolean z2 = qa0Var != null && qa0Var.e;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED", c34Var != null);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED", z2);
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED", this.g.f);
            di diVar = new di(castDevice, new ur9(this));
            diVar.d = bundle2;
            na0 na0Var = new na0(diVar);
            Context context = this.c;
            int i = oa0.a;
            mo7 mo7Var2 = new mo7(context, na0Var);
            mo7Var2.F.add(new af7(this));
            this.i = mo7Var2;
            kx2 i2 = vg5.i(mo7Var2.g, mo7Var2.l, "castDeviceControllerListenerKey");
            db5 db5Var = new db5();
            db5Var.e = true;
            vn5 vn5Var = new vn5((Object) mo7Var2, (byte) 11);
            ke2 ke2Var = ke2.e;
            db5Var.c = i2;
            db5Var.a = vn5Var;
            db5Var.b = ke2Var;
            db5Var.d = new nt1[]{qn7.a};
            db5Var.f = (short) 8428;
            mo7Var2.b(db5Var.a());
            return;
        }
        vy8.e("Must be called from the main thread.");
        if (vj7Var != null) {
            try {
                ij7 ij7Var = (ij7) vj7Var;
                Parcel r = ij7Var.r(ij7Var.p(), 9);
                int i3 = wp7.a;
                z = r.readInt() != 0;
                r.recycle();
            } catch (RemoteException e) {
                y03Var.a(e, "Unable to call %s on %s.", "isResuming", vj7.class.getSimpleName());
            }
            if (z) {
                if (vj7Var != null) {
                    try {
                        ij7 ij7Var2 = (ij7) vj7Var;
                        Parcel p = ij7Var2.p();
                        p.writeInt(2151);
                        ij7Var2.t(p, 12);
                        return;
                    } catch (RemoteException e2) {
                        y03Var.a(e2, "Unable to call %s on %s.", "notifyFailedToStartSession", vj7.class.getSimpleName());
                        return;
                    }
                }
                return;
            }
            if (vj7Var != null) {
                try {
                    ij7 ij7Var3 = (ij7) vj7Var;
                    Parcel p2 = ij7Var3.p();
                    p2.writeInt(2153);
                    ij7Var3.t(p2, 15);
                    return;
                } catch (RemoteException e3) {
                    y03Var.a(e3, "Unable to call %s on %s.", "notifyFailedToResumeSession", vj7.class.getSimpleName());
                    return;
                }
            }
            return;
        }
        z = false;
        if (z) {
        }
    }
}
