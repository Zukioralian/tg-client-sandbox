package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Map;

public final class xj5 {
    public final yj5 a;
    public final wj5 b = new wj5();
    public boolean c;

    public xj5(yj5 yj5Var) {
        this.a = yj5Var;
    }

    public final void a() {
        yj5 yj5Var = this.a;
        iu2 lifecycle = yj5Var.getLifecycle();
        if (((su2) lifecycle).b != hu2.b) {
            le6.f("Restarter must be created only during owner's initialization stage");
            return;
        }
        lifecycle.a(new y85(yj5Var, (byte) 0));
        final wj5 wj5Var = this.b;
        if (wj5Var.b) {
            le6.f("SavedStateRegistry was already attached.");
            return;
        }
        lifecycle.a(new nu2() { // from class: tj5
            @Override // nu2
            public final void b(qu2 qu2Var, gu2 gu2Var) {
                gu2 gu2Var2 = gu2.ON_START;
                wj5 wj5Var2 = wj5.this;
                if (gu2Var == gu2Var2) {
                    wj5Var2.f = true;
                } else if (gu2Var == gu2.ON_STOP) {
                    wj5Var2.f = false;
                }
            }
        });
        wj5Var.b = true;
        this.c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.c) {
            a();
        }
        iu2 lifecycle = this.a.getLifecycle();
        if (((su2) lifecycle).b.compareTo(hu2.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + ((su2) lifecycle).b).toString());
        }
        wj5 wj5Var = this.b;
        if (!wj5Var.b) {
            le6.f("You must call performAttach() before calling performRestore(Bundle).");
        } else if (wj5Var.d) {
            le6.f("SavedStateRegistry was already restored.");
        } else {
            wj5Var.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            wj5Var.d = true;
        }
    }

    public final void c(Bundle bundle) {
        bundle.getClass();
        Bundle bundle2 = new Bundle();
        wj5 wj5Var = this.b;
        Bundle bundle3 = wj5Var.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        xi5 xi5Var = wj5Var.a;
        vi5 vi5Var = new vi5(xi5Var);
        xi5Var.c.put(vi5Var, Boolean.FALSE);
        while (vi5Var.hasNext()) {
            Map.Entry entry = (Map.Entry) vi5Var.next();
            bundle2.putBundle((String) entry.getKey(), ((vj5) entry.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
