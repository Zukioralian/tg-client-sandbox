package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ld0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelMonetizationLayout b;
    public final /* synthetic */ BaseFragment c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ld0(ChannelMonetizationLayout channelMonetizationLayout, BaseFragment baseFragment, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = channelMonetizationLayout;
        this.c = baseFragment;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        BaseFragment baseFragment = this.c;
        ChannelMonetizationLayout channelMonetizationLayout = this.b;
        switch (b) {
            case 0:
                channelMonetizationLayout.opex_lambda$new$5(baseFragment, twoStepVerificationActivity);
                break;
            case 1:
                channelMonetizationLayout.opex_lambda$new$17(baseFragment, twoStepVerificationActivity);
                break;
            default:
                channelMonetizationLayout.opex_lambda$new$10(baseFragment, twoStepVerificationActivity);
                break;
        }
    }
}
