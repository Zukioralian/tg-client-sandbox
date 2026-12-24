package org.telegram.ui.Opexgram;

import org.webrtc.RenderSynchronizer;

public final /* synthetic */ class zb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ RenderSynchronizer b;

    public /* synthetic */ zb5(RenderSynchronizer renderSynchronizer, byte b) {
        this.a = b;
        this.b = renderSynchronizer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RenderSynchronizer renderSynchronizer = this.b;
        switch (b) {
            case 0:
                RenderSynchronizer.a(renderSynchronizer);
                break;
            default:
                RenderSynchronizer.c(renderSynchronizer);
                break;
        }
    }
}
