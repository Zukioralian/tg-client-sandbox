package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;

public class ya5 extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya5(Looper looper, byte b) {
        super(looper);
        switch (b) {
            case 3:
                super(looper);
                Looper.getMainLooper();
                break;
            case 4:
                super(looper);
                Looper.getMainLooper();
                break;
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
