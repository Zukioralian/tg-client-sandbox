package org.telegram.ui.Opexgram;
import android.os.Build;
import android.os.StrictMode;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class ly0 implements a55 {
    private static final class SchedulerHolder {
        static final ScheduledExecutorService INSTANCE = Executors.newSingleThreadScheduledExecutor(new e71("Firebase Scheduler", 0, null));
    }

    public final /* synthetic */ byte a;

    public ly0(byte b) {
        this.a = b;
    }

    @Override // a55
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                StrictMode.ThreadPolicy.Builder builder = new StrictMode.ThreadPolicy.Builder().detectNetwork().detectResourceMismatches();
                if (Build.VERSION.SDK_INT >= 26) {
                    builder.detectUnbufferedIo();
                }
                StrictMode.ThreadPolicy policy = builder.penaltyLog().build();
                return new cf1(Executors.newFixedThreadPool(4, new e71("Firebase Background", 10, policy)), SchedulerHolder.INSTANCE);
            case 2:
                return new cf1(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new e71("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), SchedulerHolder.INSTANCE);
            case 3:
                return new cf1(Executors.newCachedThreadPool(new e71("Firebase Blocking", 11, null)), SchedulerHolder.INSTANCE);
            case 4:
                return SchedulerHolder.INSTANCE;
            case 5:
            default:
                return null;
        }
    }
}
