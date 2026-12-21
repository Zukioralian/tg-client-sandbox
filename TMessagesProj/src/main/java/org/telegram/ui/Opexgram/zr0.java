package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.DispatchQueue2;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;

public final /* synthetic */ class zr0 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((DispatchQueue2) obj).postRunnable(runnable);
                break;
            case 1:
                ((cc6) obj).e(runnable);
                break;
            case 2:
                ((x72) obj).post(runnable);
                break;
            case 3:
                et6.X(((wi3) obj).l, runnable);
                break;
            case 4:
                ((pj3) obj).L(runnable);
                break;
            case 5:
                ((rk3) obj).p(runnable);
                break;
            case 6:
                ((RtmpStreamPlayer) obj).post(runnable);
                break;
            default:
                ((DispatchQueue) obj).postRunnable(runnable);
                break;
        }
    }
}
