package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class eh3 {
    public static a82 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public eh3(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        le6.f("The media router service must only be accessed on the application's main thread.");
    }

    public static a82 c() {
        a82 a82Var = c;
        if (a82Var != null) {
            return a82Var;
        }
        le6.f("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static eh3 d(Context context) {
        if (context == null) {
            bq2.j("context must not be null");
            return null;
        }
        b();
        a82 a82Var = c;
        if (a82Var == null) {
            a82Var = new a82(context.getApplicationContext());
            c = a82Var;
        }
        ArrayList arrayList = a82Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                eh3 eh3Var = new eh3(context);
                arrayList.add(new WeakReference(eh3Var));
                return eh3Var;
            }
            eh3 eh3Var2 = (eh3) ((WeakReference) arrayList.get(size)).get();
            if (eh3Var2 == null) {
                arrayList.remove(size);
            } else if (eh3Var2.a == context) {
                return eh3Var2;
            }
        }
    }

    public static MediaSessionCompat.Token e() {
        a82 a82Var = c;
        if (a82Var == null) {
            return null;
        }
        di diVar = a82Var.C;
        if (diVar != null) {
            oi3 oi3Var = (oi3) diVar.b;
            if (oi3Var != null) {
                return oi3Var.a.c;
            }
            return null;
        }
        oi3 oi3Var2 = a82Var.D;
        if (oi3Var2 != null) {
            return oi3Var2.a.c;
        }
        return null;
    }

    public static ch3 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        hh3 hh3Var = c().u;
        return hh3Var == null || (bundle = hh3Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(hh3 hh3Var) {
        b();
        a82 c2 = c();
        hh3 hh3Var2 = c2.u;
        x72 x72Var = c2.a;
        c2.u = hh3Var;
        boolean f = c2.f();
        ef3 ef3Var = c2.r;
        if (f) {
            if (ef3Var == null) {
                ef3 ef3Var2 = new ef3(c2.h, new zd7(c2));
                c2.r = ef3Var2;
                c2.a(ef3Var2, true);
                c2.k();
                vf1 vf1Var = c2.c;
                ((Handler) vf1Var.d).post((cn2) vf1Var.h);
            }
            if ((hh3Var2 != null && hh3Var2.d) != hh3Var.d) {
                ef3 ef3Var3 = c2.r;
                ef3Var3.h = c2.A;
                if (!ef3Var3.b) {
                    ef3Var3.b = true;
                    ((bl) ef3Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (ef3Var != null) {
            bh3 d = c2.d(ef3Var);
            if (d != null) {
                b();
                ef3Var.f = null;
                ef3Var.h(null);
                c2.m(d, null);
                x72Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            vf1 vf1Var2 = c2.c;
            ((Handler) vf1Var2.d).post((cn2) vf1Var2.h);
        }
        x72Var.b(769, hh3Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            bq2.j("Unsupported reason to unselect route");
            return;
        }
        b();
        a82 c2 = c();
        ch3 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(wg3 wg3Var, xg3 xg3Var, int i) {
        yg3 yg3Var;
        if (wg3Var == null) {
            bq2.j("selector must not be null");
            return;
        }
        if (xg3Var == null) {
            bq2.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((yg3) arrayList.get(i2)).b == xg3Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            yg3Var = new yg3(this, xg3Var);
            arrayList.add(yg3Var);
        } else {
            yg3Var = (yg3) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != yg3Var.d) {
            yg3Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        yg3Var.e = elapsedRealtime;
        wg3 wg3Var2 = yg3Var.c;
        wg3Var2.a();
        wg3Var.a();
        if (wg3Var2.b.containsAll(wg3Var.b)) {
            z2 = z;
        } else {
            wg3 wg3Var3 = yg3Var.c;
            w72 w72Var = new w72((byte) 21);
            if (wg3Var3 == null) {
                bq2.j("selector must not be null");
                return;
            }
            wg3Var3.a();
            if (!wg3Var3.b.isEmpty()) {
                w72Var.b = new ArrayList(wg3Var3.b);
            }
            w72Var.M(wg3Var.c());
            yg3Var.c = w72Var.N();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(xg3 xg3Var) {
        if (xg3Var == null) {
            bq2.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((yg3) arrayList.get(i)).b == xg3Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().k();
        }
    }
}
