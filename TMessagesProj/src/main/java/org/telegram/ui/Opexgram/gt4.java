package org.telegram.ui.Opexgram;

import org.telegram.ui.PaymentFormActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class gt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PaymentFormActivity b;

    public /* synthetic */ gt4(PaymentFormActivity paymentFormActivity, byte b) {
        this.a = b;
        this.b = paymentFormActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PaymentFormActivity paymentFormActivity = this.b;
        switch (b) {
            case 0:
                paymentFormActivity.opex_lambda$onTransitionAnimationEnd$38();
                break;
            case 1:
                paymentFormActivity.opex_lambda$loadPasswordInfo$33();
                break;
            case 2:
                paymentFormActivity.goToNextStep();
                break;
            default:
                paymentFormActivity.opex_lambda$goToNextStep$40();
                break;
        }
    }
}
