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

    @Override
    public final void run(TLObject response, TLRPC.TL_error error) {
        switch (a) {
            case 0:
                TwoStepVerificationActivity.p(error, response, b);
                break;
            case 1:
                TwoStepVerificationActivity.M(error, response, b);
                break;
            case 2:
                TwoStepVerificationActivity.D(error, response, b);
                break;
            case 3:
                TwoStepVerificationActivity.F(error, response, b);
                break;
            case 4:
                TwoStepVerificationActivity.f(error, response, b);
                break;
            case 5:
                TwoStepVerificationActivity.I(error, response, b);
                break;
            default:
                TwoStepVerificationActivity.A(error, response, b);
                break;
        }
    }
}
