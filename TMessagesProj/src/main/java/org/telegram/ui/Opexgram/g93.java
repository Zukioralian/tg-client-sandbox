package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Message;

public final class g93 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ h93 b;

    public g93(h93 h93Var, o83 o83Var) {
        this.b = h93Var;
        Handler q = et6.q(this);
        this.a = q;
        o83Var.l(this, q);
    }

    public final void a(long j) {
        g93 g93Var;
        o83 codec;
        h93 h93Var = this.b;
        g93Var = h93Var.tunnelingOnFrameRenderedListener;
        if (this == g93Var) {
            codec = h93Var.getCodec();
            if (codec != null) {
                if (j == Long.MAX_VALUE) {
                    h93Var.setPendingOutputEndOfStream();
                    return;
                }
                try {
                    h93Var.onProcessedTunneledBuffer(j);
                } catch (gr1 e) {
                    h93Var.setPendingPlaybackException(e);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = et6.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
