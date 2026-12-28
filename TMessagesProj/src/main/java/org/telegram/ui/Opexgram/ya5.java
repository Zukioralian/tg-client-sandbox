package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;

public class ya5 extends Handler {
    public ya5(Looper looper) {
        super(looper);
    }
    public ya5() {
        super();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(Looper looper, byte b) {
        super(looper);
        switch (b) {
            case 3:
            case 4:
            default:
                Looper.getMainLooper();
                break;
        }
    }

    public ya5(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Looper.getMainLooper();
    }
}
