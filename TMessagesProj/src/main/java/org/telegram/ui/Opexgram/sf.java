package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

public abstract class sf {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, xf xfVar) {
        Objects.requireNonNull(xfVar);
        rf rfVar = new rf(xfVar, (byte) 0);
        za.b(obj).registerOnBackInvokedCallback(1000000, rfVar);
        return rfVar;
    }

    public static void c(Object obj, Object obj2) {
        za.b(obj).unregisterOnBackInvokedCallback(za.a(obj2));
    }
}
