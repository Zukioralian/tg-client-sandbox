package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.ArrayList;

public abstract class x22 {
    public static final c32 a = new c32();
    public static final c32 b;

    static {
        c32 c32Var = null;
        try {
            c32Var = (c32) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c32Var;
    }

    public static void a(int i, ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
