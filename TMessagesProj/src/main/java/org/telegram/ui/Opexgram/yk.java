package org.telegram.ui.Opexgram;
import android.os.HandlerThread;

public final /* synthetic */ class yk implements db6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ yk(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // db6
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(al.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(al.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
