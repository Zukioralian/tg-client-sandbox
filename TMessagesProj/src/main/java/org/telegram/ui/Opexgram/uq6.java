package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class uq6 implements Executor {
    public static final uq6 a;
    public static final Handler b;
    public static final /* synthetic */ uq6[] c;

    static {
        uq6 uq6Var = new uq6("INSTANCE", 0);
        a = uq6Var;
        c = new uq6[]{uq6Var};
        b = new Handler(Looper.getMainLooper());
    }

    public static uq6 valueOf(String str) {
        return (uq6) Enum.valueOf(uq6.class, str);
    }

    public static uq6[] values() {
        return (uq6[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
