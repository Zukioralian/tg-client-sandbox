package org.telegram.ui.Opexgram;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class ly0 implements a55 {
    public final /* synthetic */ byte a;

    @Override // a55
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                ut2 ut2Var = ExecutorsRegistrar.a;
                return new cf1(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new e71("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                ut2 ut2Var2 = ExecutorsRegistrar.a;
                return new cf1(Executors.newCachedThreadPool(new e71("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                ut2 ut2Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new e71("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
