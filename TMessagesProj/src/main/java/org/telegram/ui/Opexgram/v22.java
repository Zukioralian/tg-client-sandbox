package org.telegram.ui.Opexgram;
import android.util.Log;

public abstract class v22 {
    public static final u22 a = u22.a;

    public static u22 a(m12 m12Var) {
        while (m12Var != null) {
            if (m12Var.isAdded()) {
                m12Var.getParentFragmentManager().getClass();
            }
            m12Var = m12Var.getParentFragment();
        }
        return a;
    }

    public static void b(q22 q22Var) {
        if (l22.G(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(q22Var.a.getClass().getName()), q22Var);
        }
    }

    public static final void c(m12 m12Var, String str) {
        str.getClass();
        b(new q22(m12Var, "Attempting to reuse fragment " + m12Var + " with previous ID " + str));
        a(m12Var).getClass();
    }
}
