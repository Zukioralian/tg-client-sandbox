package org.telegram.ui.Opexgram;
import java.util.LinkedHashMap;

public abstract class kt8 {
    public static final void a(sw6 sw6Var, wj5 wj5Var, iu2 iu2Var) {
        AutoCloseable autoCloseable;
        wj5Var.getClass();
        iu2Var.getClass();
        o84 o84Var = sw6Var.a;
        synchronized (((su0) o84Var.b)) {
            autoCloseable = (AutoCloseable) ((LinkedHashMap) o84Var.c).get("androidx.lifecycle.savedstate.vm.tag");
        }
        qj5 qj5Var = (qj5) autoCloseable;
        if (qj5Var == null || qj5Var.c) {
            return;
        }
        qj5Var.a(wj5Var, iu2Var);
        hu2 hu2Var = ((su2) iu2Var).b;
        if (hu2Var == hu2.b || hu2Var.compareTo(hu2.d) >= 0) {
            wj5Var.d();
        } else {
            iu2Var.a(new ad1(iu2Var, wj5Var, (byte) 1));
        }
    }
}
