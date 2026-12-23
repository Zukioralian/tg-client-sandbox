package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.util.HashSet;

public abstract class vd1 {
    public Object a;
    public Object b;

    public vd1(nx5 nx5Var, e90 e90Var) {
        this.a = nx5Var;
        this.b = e90Var;
    }

    public final void c() {
        ad adVar = (ad) this.a;
        if (adVar != null) {
            try {
                ((xf) this.b).e.unregisterReceiver(adVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public final void d() {
        nx5 nx5Var = (nx5) this.a;
        e90 e90Var = (e90) this.b;
        HashSet hashSet = nx5Var.e;
        if (hashSet.remove(e90Var) && hashSet.isEmpty()) {
            nx5Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public final MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof mb6)) {
            return menuItem;
        }
        mb6 mb6Var = (mb6) menuItem;
        nv5 nv5Var = (nv5) this.b;
        if (nv5Var == null) {
            nv5Var = new nv5(0);
            this.b = nv5Var;
        }
        MenuItem menuItem2 = (MenuItem) nv5Var.get(mb6Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        im3 im3Var = new im3((Context) this.a, mb6Var);
        ((nv5) this.b).put(mb6Var, im3Var);
        return im3Var;
    }

    public final boolean h() {
        nx5 nx5Var = (nx5) this.a;
        android.view.View view = nx5Var.c.mView;
        int j = view.getAlpha() == 0.0f && view.getVisibility() == android.view.View.VISIBLE
                ? 4 : rq5.i(view.getVisibility());
        int i = nx5Var.a;
        if (j != i) {
            return (j == 2 || i == 2) ? false : true;
        }
        return true;
    }

    public abstract void i();

    public final void j() {
        c();
        IntentFilter e = e();
        if (e.countActions() == 0) {
            return;
        }
        ad adVar = (ad) this.a;
        if (adVar == null) {
            adVar = new ad(this, (byte) 1);
            this.a = adVar;
        }
        ((xf) this.b).e.registerReceiver(adVar, e);
    }

    public vd1(Context context) {
        this.a = context;
    }

    public vd1(xf xfVar) {
        this.b = xfVar;
    }
}
