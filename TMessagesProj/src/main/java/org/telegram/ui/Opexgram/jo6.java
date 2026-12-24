package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class jo6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TwoStepVerificationActivity b;

    public /* synthetic */ jo6(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.lambda$resetPassword$13(tLObject, tL_error);
                break;
            case 1:
                twoStepVerificationActivity.lambda$onPasswordForgot$15(tLObject, tL_error);
                break;
            case 2:
                twoStepVerificationActivity.lambda$cancelPasswordReset$9(tLObject, tL_error);
                break;
            case 3:
                twoStepVerificationActivity.lambda$clearPassword$22(tLObject, tL_error);
                break;
            case 4:
                twoStepVerificationActivity.lambda$clearPassword$26(tLObject, tL_error);
                break;
            case 5:
                twoStepVerificationActivity.lambda$processDone$32(tLObject, tL_error);
                break;
            default:
                twoStepVerificationActivity.lambda$clearPassword$24(tLObject, tL_error);
                break;
        }
    }
}
