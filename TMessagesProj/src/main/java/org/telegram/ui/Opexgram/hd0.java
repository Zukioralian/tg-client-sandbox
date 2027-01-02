package org.telegram.ui.Opexgram;

import org.telegram.ui.ChannelMonetizationLayout;

/* loaded from: classes3.dex */
public final /* synthetic */ class hd0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelMonetizationLayout b;

    public /* synthetic */ hd0(ChannelMonetizationLayout channelMonetizationLayout, byte b) {
        this.a = b;
        this.b = channelMonetizationLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChannelMonetizationLayout channelMonetizationLayout = this.b;
        switch (b) {
            case 0:
                channelMonetizationLayout.opex_lambda$new$1();
                break;
            case 1:
                channelMonetizationLayout.opex_lambda$new$3();
                break;
            case 2:
                channelMonetizationLayout.updateList();
                break;
            case 3:
                channelMonetizationLayout.opex_lambda$sendCpmUpdate$38();
                break;
            case 4:
                channelMonetizationLayout.opex_lambda$new$12();
                break;
            case 5:
                channelMonetizationLayout.opex_lambda$initLevel$33();
                break;
            case 6:
                channelMonetizationLayout.opex_lambda$applyStarsStats$30();
                break;
            default:
                channelMonetizationLayout.sendCpmUpdate();
                break;
        }
    }
}
