package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.Map;

public abstract class by2 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final xi5 b = new xi5();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final cn2 j;

    public by2() {
        Object obj = k;
        this.f = obj;
        this.j = new cn2((Object) this, (byte) 12);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        hi.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        le6.f(x93.j("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ay2 ay2Var) {
        if (ay2Var.b) {
            if (!ay2Var.e()) {
                ay2Var.a(false);
                return;
            }
            int i = ay2Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ay2Var.c = i2;
            ay2Var.a.L(this.e);
        }
    }

    public final void c(ay2 ay2Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ay2Var != null) {
                b(ay2Var);
                ay2Var = null;
            } else {
                xi5 xi5Var = this.b;
                vi5 vi5Var = new vi5(xi5Var);
                xi5Var.c.put(vi5Var, Boolean.FALSE);
                while (vi5Var.hasNext()) {
                    b((ay2) ((Map.Entry) vi5Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(qu2 qu2Var, q44 q44Var) {
        Object obj;
        a("observe");
        if (((su2) qu2Var.getLifecycle()).b != hu2.a) {
            zx2 zx2Var = new zx2(this, qu2Var, q44Var);
            xi5 xi5Var = this.b;
            ui5 g = xi5Var.g(q44Var);
            if (g != null) {
                obj = g.b;
            } else {
                ui5 ui5Var = new ui5(q44Var, zx2Var);
                xi5Var.d++;
                ui5 ui5Var2 = xi5Var.b;
                if (ui5Var2 == null) {
                    xi5Var.a = ui5Var;
                    xi5Var.b = ui5Var;
                } else {
                    ui5Var2.c = ui5Var;
                    ui5Var.d = ui5Var2;
                    xi5Var.b = ui5Var;
                }
                obj = null;
            }
            ay2 ay2Var = (ay2) obj;
            if (ay2Var == null) {
                qu2Var.getLifecycle().a(zx2Var);
            } else {
                if (ay2Var.d(qu2Var)) {
                    return;
                }
                bq2.j("Cannot add the same observer with different lifecycles");
            }
        }
    }

    public void g(q44 q44Var) {
        a("removeObserver");
        ay2 ay2Var = (ay2) this.b.i(q44Var);
        if (ay2Var == null) {
            return;
        }
        ay2Var.c();
        ay2Var.a(false);
    }

    public final void h(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
