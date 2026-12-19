package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

public final class wj5 {
    public boolean b;
    public Bundle c;
    public boolean d;
    public x85 e;
    public final xi5 a = new xi5();
    public boolean f = true;

    public final Bundle a(String str) {
        if (!this.d) {
            le6.f("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.c = null;
        return bundle2;
    }

    public final vj5 b() {
        String str;
        vj5 vj5Var;
        Iterator it = this.a.iterator();
        do {
            ti5 ti5Var = (ti5) it;
            if (!ti5Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) ti5Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            vj5Var = (vj5) entry.getValue();
        } while (!em2.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return vj5Var;
    }

    public final void c(String str, vj5 vj5Var) {
        Object obj;
        vj5Var.getClass();
        xi5 xi5Var = this.a;
        ui5 g = xi5Var.g(str);
        if (g != null) {
            obj = g.b;
        } else {
            ui5 ui5Var = new ui5(str, vj5Var);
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
        if (((vj5) obj) == null) {
            return;
        }
        bq2.j("SavedStateProvider with the given key is already registered");
    }

    public final void d() {
        if (!this.f) {
            le6.f("Can not perform this action after onSaveInstanceState");
            return;
        }
        x85 x85Var = this.e;
        if (x85Var == null) {
            x85Var = new x85(this);
        }
        this.e = x85Var;
        try {
            zt2.class.getDeclaredConstructor(null);
            x85 x85Var2 = this.e;
            if (x85Var2 != null) {
                x85Var2.a.add(zt2.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + zt2.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
