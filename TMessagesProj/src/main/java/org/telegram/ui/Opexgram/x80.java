package org.telegram.ui.Opexgram;
import java.util.concurrent.ScheduledFuture;

public final class x80 implements y80 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ x80(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y80
    public final void a(Throwable th) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((v32) obj).invoke(th);
                break;
            default:
                ((ek1) obj).dispose();
                break;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((v32) obj).getClass().getSimpleName() + '@' + ea1.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ek1) obj) + ']';
        }
    }
}
