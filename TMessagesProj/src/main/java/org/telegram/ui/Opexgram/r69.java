package org.telegram.ui.Opexgram;
import android.os.StrictMode;
import java.util.concurrent.Callable;

public abstract class r69 {
    public static Object a(Callable callable) {
        try {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
