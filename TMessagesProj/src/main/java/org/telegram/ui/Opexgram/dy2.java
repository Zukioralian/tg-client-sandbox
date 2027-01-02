package org.telegram.ui.Opexgram;

import org.telegram.ui.Stories.LivePlayer;

/* loaded from: classes4.dex */
public final /* synthetic */ class dy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LivePlayer b;

    public /* synthetic */ dy2(LivePlayer livePlayer, byte b) {
        this.a = b;
        this.b = livePlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LivePlayer livePlayer = this.b;
        switch (b) {
            case 0:
                livePlayer.opex_lambda$joinCall$2();
                break;
            case 1:
                livePlayer.opex_lambda$setPolling$6();
                break;
            case 2:
                livePlayer.opex_lambda$setPolling$7();
                break;
            case 3:
                livePlayer.opex_lambda$setConnected$4();
                break;
            case 4:
                livePlayer.storyDeleted();
                break;
            case 5:
                livePlayer.opex_lambda$poll2$8();
                break;
            case 6:
                livePlayer.opex_lambda$poll$11();
                break;
            case 7:
                livePlayer.opex_lambda$poll$12();
                break;
            default:
                livePlayer.continueStreaming();
                break;
        }
    }
}
