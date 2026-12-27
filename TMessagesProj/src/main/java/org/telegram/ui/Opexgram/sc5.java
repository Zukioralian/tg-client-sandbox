package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import static org.telegram.ui.Opexgram.uc5.a.Companion;

public abstract class sc5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, gu2 gu2Var) {
        gu2Var.getClass();
        if (activity instanceof qu2) {
            iu2 lifecycle = ((qu2) activity).getLifecycle();
            if (lifecycle instanceof su2) {
                ((su2) lifecycle).e(gu2Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            Companion.getClass();
            tc5.a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new uc5(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
