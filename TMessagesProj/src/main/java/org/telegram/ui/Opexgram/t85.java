package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;

public final class t85 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    Socket socket = ((u85) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                ve3 ve3Var = (ve3) obj;
                ArrayDeque arrayDeque = ve3Var.h;
                if (!arrayDeque.isEmpty() && ve3Var.k == null && ve3Var.b != 0) {
                    sb5 sb5Var = ve3Var.c;
                    int[] e = ua0.e(arrayDeque);
                    sb5Var.getClass();
                    vy8.e("Must be called from the main thread.");
                    if (sb5Var.w()) {
                        dj7 dj7Var = new dj7(sb5Var, e);
                        sb5.x(dj7Var);
                        basePendingResult = dj7Var;
                    } else {
                        basePendingResult = sb5.t();
                    }
                    ve3Var.k = basePendingResult;
                    basePendingResult.setResultCallback(new gf9(ve3Var, (byte) 1));
                    arrayDeque.clear();
                    break;
                }
                break;
        }
    }
}
