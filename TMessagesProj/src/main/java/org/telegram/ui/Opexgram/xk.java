package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class xk implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g93 b;

    public /* synthetic */ xk(o83 o83Var, g93 g93Var, byte b) {
        this.a = b;
        this.b = g93Var;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                Handler handler = g93Var.a;
                if (Build.VERSION.SDK_INT >= 30) {
                    g93Var.a(j);
                    break;
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                }
            default:
                Handler handler2 = g93Var.a;
                if (Build.VERSION.SDK_INT >= 30) {
                    g93Var.a(j);
                    break;
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                }
        }
    }
}
