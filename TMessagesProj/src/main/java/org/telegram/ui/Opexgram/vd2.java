package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class vd2 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public vd2(Looper looper) {
        this.a = (byte) 0;
        this.b = new ya5(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ya5) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new yi5(runnable, (byte) 0));
                break;
            default:
                ((ya5) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ vd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
