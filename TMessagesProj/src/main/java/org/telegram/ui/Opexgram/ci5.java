package org.telegram.ui.Opexgram;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;

public final /* synthetic */ class ci5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RtmpStreamPlayer b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ci5(RtmpStreamPlayer rtmpStreamPlayer, Runnable runnable, byte b) {
        this.a = b;
        this.b = rtmpStreamPlayer;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        RtmpStreamPlayer rtmpStreamPlayer = this.b;
        switch (b) {
            case 0:
                rtmpStreamPlayer.opex_lambda$schedule$6(runnable);
                break;
            default:
                rtmpStreamPlayer.opex_lambda$release$5(runnable);
                break;
        }
    }
}
