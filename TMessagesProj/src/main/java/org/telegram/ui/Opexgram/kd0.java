package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class kd0 implements TwoStepVerificationActivity.TwoStepVerificationActivityDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelMonetizationLayout b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ kd0(ChannelMonetizationLayout channelMonetizationLayout, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = channelMonetizationLayout;
        this.c = twoStepVerificationActivity;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity.TwoStepVerificationActivityDelegate
    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ChannelMonetizationLayout channelMonetizationLayout = this.b;
        switch (b) {
            case 0:
                channelMonetizationLayout.opex_lambda$new$4(twoStepVerificationActivity, inputCheckPasswordSRP);
                break;
            case 1:
                channelMonetizationLayout.opex_lambda$new$16(twoStepVerificationActivity, inputCheckPasswordSRP);
                break;
            default:
                channelMonetizationLayout.opex_lambda$new$9(twoStepVerificationActivity, inputCheckPasswordSRP);
                break;
        }
    }
}
