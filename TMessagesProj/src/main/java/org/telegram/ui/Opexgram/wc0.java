package org.telegram.ui.Opexgram;

import org.telegram.ui.ChannelCreateActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class wc0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelCreateActivity b;

    public /* synthetic */ wc0(ChannelCreateActivity channelCreateActivity, byte b) {
        this.a = b;
        this.b = channelCreateActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChannelCreateActivity channelCreateActivity = this.b;
        switch (b) {
            case 0:
                channelCreateActivity.lambda$new$3();
                break;
            case 1:
                channelCreateActivity.lambda$showPremiumIncreaseLimitDialog$25();
                break;
            case 2:
                channelCreateActivity.lambda$createView$6();
                break;
            default:
                channelCreateActivity.lambda$loadAdminedChannels$16();
                break;
        }
    }
}
