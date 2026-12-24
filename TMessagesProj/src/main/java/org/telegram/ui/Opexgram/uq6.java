package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public enum uq6 implements Executor {
    a;

    public static final Handler b = new Handler(Looper.getMainLooper());

    @Override
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
