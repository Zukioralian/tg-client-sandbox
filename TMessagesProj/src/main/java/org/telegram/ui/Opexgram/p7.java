package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;
import org.telegram.messenger.AndroidUtilities;

public final /* synthetic */ class p7 implements Executor {
    public final /* synthetic */ byte a;

    public /* synthetic */ p7(byte b) {
        this.a = b;
    }

    private final void a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                AndroidUtilities.runOnUIThread(runnable);
                break;
            case 1:
                runnable.run();
                break;
        }
    }
}
