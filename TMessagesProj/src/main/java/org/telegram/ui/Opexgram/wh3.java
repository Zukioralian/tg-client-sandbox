package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public final class wh3 extends Handler {
    public final /* synthetic */ zh3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh3(zh3 zh3Var, Looper looper) {
        super(looper);
        this.a = zh3Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ai3 ai3Var;
        zh3 zh3Var;
        wh3 wh3Var;
        if (message.what == 1) {
            synchronized (this.a.mLock) {
                ai3Var = this.a.mSessionImpl.get();
                zh3Var = this.a;
                wh3Var = zh3Var.mCallbackHandler;
            }
            if (ai3Var == null || zh3Var != ((bi3) ai3Var).d() || wh3Var == null) {
                return;
            }
            ai3Var.a((rj3) message.obj);
            this.a.handleMediaPlayPauseIfPendingOnHandler(ai3Var, wh3Var);
            ai3Var.a(null);
        }
    }
}
