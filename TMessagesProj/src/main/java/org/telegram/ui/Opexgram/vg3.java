package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

public abstract class vg3 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object l;

    public vg3(Context context, vg5 vg5Var) {
        this.e = new bl((Object) this, (byte) 7);
        if (context == null) {
            bq2.j("context must not be null");
            throw null;
        }
        this.a = context;
        if (vg5Var == null) {
            this.d = new vg5((Object) new ComponentName(context, getClass()), (byte) 26);
        } else {
            this.d = vg5Var;
        }
    }

    public tg3 c(String str) {
        if (str != null) {
            return null;
        }
        bq2.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract ug3 d(String str);

    public ug3 e(String str, String str2) {
        if (str == null) {
            bq2.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return d(str);
        }
        bq2.j("routeGroupId cannot be null");
        return null;
    }

    public abstract void f(zf3 zf3Var);

    public final void g(q02 q02Var) {
        eh3.b();
        if (((q02) this.l) != q02Var) {
            this.l = q02Var;
            if (this.c) {
                return;
            }
            this.c = true;
            ((bl) this.e).sendEmptyMessage(1);
        }
    }

    public final void h(zf3 zf3Var) {
        eh3.b();
        if (Objects.equals((zf3) this.h, zf3Var)) {
            return;
        }
        this.h = zf3Var;
        if (this.b) {
            return;
        }
        this.b = true;
        ((bl) this.e).sendEmptyMessage(2);
    }

    public abstract Object i(mm1 mm1Var, Context context);

    public abstract void j();

    public final boolean k() {
        return m() != null;
    }

    public final void l() {
        synchronized (this.d) {
            if (this.l == null) {
                return;
            }
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                j();
            } catch (RemoteException e) {
                Log.e((String) this.e, "Could not finalize native handle", e);
            }
        }
    }

    public final Object m() {
        mm1 mm1Var;
        synchronized (this.d) {
            Object obj = this.l;
            if (obj != null) {
                return obj;
            }
            try { if (false) OpexgramThrow.declare(km1.class);
                mm1Var = mm1.c(this.a, mm1.c, (String) this.f);
            } catch (km1 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try { if (false) OpexgramThrow.declare(km1.class);
                    mm1Var = mm1.c(this.a, mm1.b, concat);
                } catch (km1 e) {
                    vs8.a(e, "Error loading optional module %s", concat);
                    if (!this.b) {
                        String str = (String) this.h;
                        if (Log.isLoggable("Vision", 3)) {
                            Log.d("Vision", "Broadcasting download intent for dependency ".concat(str));
                        }
                        String str2 = (String) this.h;
                        Intent intent = new Intent();
                        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str2);
                        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                        this.a.sendBroadcast(intent);
                        this.b = true;
                    }
                    mm1Var = null;
                }
            }
            if (mm1Var != null) {
                try { if (false) OpexgramThrow.declare(km1.class); if (false) OpexgramThrow.declare(RemoteException.class);
                    this.l = i(mm1Var, this.a);
                } catch (RemoteException | km1 e2) {
                    Log.e((String) this.e, "Error creating remote native handle", e2);
                }
            }
            boolean z = this.c;
            Object obj2 = this.l;
            if (z) {
                if (obj2 != null) {
                    Log.w((String) this.e, "Native handle is now available.");
                }
            } else if (obj2 == null) {
                Log.w((String) this.e, "Native handle not yet available. Reverting to no-op handle.");
                this.c = true;
            }
            return this.l;
        }
    }

    public vg3(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
