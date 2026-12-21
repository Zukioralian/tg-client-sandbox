package org.telegram.ui.Opexgram;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

public final class zj5 implements uw6 {
    public final Application a;
    public final tw6 b;
    public final Bundle c;
    public final iu2 d;
    public final wj5 e;

    public zj5(Application application, yj5 yj5Var, Bundle bundle) {
        tw6 tw6Var;
        this.e = yj5Var.getSavedStateRegistry();
        this.d = yj5Var.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            tw6Var = tw6.z;
            if (tw6Var == null) {
                tw6Var = new tw6(application);
                tw6.z = tw6Var;
            }
        } else {
            tw6Var = new tw6(null);
        }
        this.b = tw6Var;
    }

    @Override // uw6
    public final sw6 i(Class cls, w41 w41Var) {
        AutoCloseable autoCloseable;
        Application application;
        w41Var.getClass();
        String str = (String) w41Var.a(ke2.d);
        if (str == null) {
            le6.f("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (w41Var.a(em7.a) != null && w41Var.a(em7.b) != null) {
            Application application2 = (Application) w41Var.a(tw6.E);
            boolean isAssignableFrom = sd.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? ak5.a(ak5.b, cls) : ak5.a(ak5.a, cls);
            return a == null ? this.b.i(cls, w41Var) : (!isAssignableFrom || application2 == null) ? ak5.b(cls, a, em7.a(w41Var)) : ak5.b(cls, a, application2, em7.a(w41Var));
        }
        if (this.d == null) {
            le6.f("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        iu2 iu2Var = this.d;
        if (iu2Var == null) {
            c37.b("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = sd.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? ak5.a(ak5.b, cls) : ak5.a(ak5.a, cls);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.e(cls);
            }
            ke2 ke2Var = ke2.w;
            if (ke2Var == null) {
                ke2Var = new ke2((byte) 24);
                ke2.w = ke2Var;
            }
            return ke2Var.e(cls);
        }
        wj5 wj5Var = this.e;
        wj5Var.getClass();
        Bundle bundle = this.c;
        Bundle a3 = wj5Var.a(str);
        Class[] clsArr = pj5.f;
        pj5 a4 = h09.a(a3, bundle);
        qj5 qj5Var = new qj5(str, a4);
        qj5Var.a(wj5Var, iu2Var);
        hu2 hu2Var = ((su2) iu2Var).b;
        if (hu2Var == hu2.b || hu2Var.compareTo(hu2.d) >= 0) {
            wj5Var.d();
        } else {
            iu2Var.a(new ad1(iu2Var, wj5Var, (byte) 1));
        }
        sw6 b = (!isAssignableFrom2 || (application = this.a) == null) ? ak5.b(cls, a2, a4) : ak5.b(cls, a2, application, a4);
        b.getClass();
        o84 o84Var = b.a;
        if (o84Var.a) {
            o84.a(qj5Var);
            return b;
        }
        synchronized (((su0) o84Var.b)) {
            autoCloseable = (AutoCloseable) ((LinkedHashMap) o84Var.c).put("androidx.lifecycle.savedstate.vm.tag", qj5Var);
        }
        o84.a(autoCloseable);
        return b;
    }

    @Override // uw6
    public final /* synthetic */ sw6 l(pt0 pt0Var, w41 w41Var) {
        return rq5.a(this, pt0Var, w41Var);
    }
}
