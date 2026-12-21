package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.LinkedHashMap;

public abstract class em7 {
    public static final kf9 a;
    public static final do9 b = new do9();
    public static final dc9 c;

    static {
        byte b2 = 21;
        a = new kf9(b2);
        c = new dc9(b2);
    }

    public static final pj5 a(w41 w41Var) {
        w41Var.getClass();
        yj5 yj5Var = (yj5) w41Var.a(a);
        if (yj5Var == null) {
            bq2.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ww6 ww6Var = (ww6) w41Var.a(b);
        if (ww6Var == null) {
            bq2.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) w41Var.a(c);
        String str = (String) w41Var.a(ke2.d);
        if (str == null) {
            bq2.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        vj5 b2 = yj5Var.getSavedStateRegistry().b();
        rj5 rj5Var = b2 instanceof rj5 ? (rj5) b2 : null;
        if (rj5Var == null) {
            le6.f("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(ww6Var).b;
        pj5 pj5Var = (pj5) linkedHashMap.get(str);
        if (pj5Var != null) {
            return pj5Var;
        }
        Class[] clsArr = pj5.f;
        rj5Var.a();
        Bundle bundle2 = rj5Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = rj5Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = rj5Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            rj5Var.c = null;
        }
        pj5 a2 = h09.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(yj5 yj5Var) {
        hu2 hu2Var = ((su2) yj5Var.getLifecycle()).b;
        if (hu2Var != hu2.b && hu2Var != hu2.c) {
            bq2.j("Failed requirement.");
        } else if (yj5Var.getSavedStateRegistry().b() == null) {
            rj5 rj5Var = new rj5(yj5Var.getSavedStateRegistry(), (ww6) yj5Var);
            yj5Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", rj5Var);
            yj5Var.getLifecycle().a(new y85(rj5Var, (byte) 3));
        }
    }

    public static final sj5 c(ww6 ww6Var) {
        cp9 cp9Var = new cp9((byte) 21);
        vw6 viewModelStore = ww6Var.getViewModelStore();
        w41 defaultViewModelCreationExtras = ww6Var instanceof ae2 ? ((ae2) ww6Var).getDefaultViewModelCreationExtras() : u41.b;
        viewModelStore.getClass();
        defaultViewModelCreationExtras.getClass();
        return (sj5) new pw3(viewModelStore, cp9Var, defaultViewModelCreationExtras).l(ga5.a(sj5.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
