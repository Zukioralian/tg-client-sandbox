package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PaymentFormActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ft4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PaymentFormActivity b;

    public /* synthetic */ ft4(PaymentFormActivity paymentFormActivity, byte b) {
        this.a = b;
        this.b = paymentFormActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        PaymentFormActivity paymentFormActivity = this.b;
        switch (b) {
            case 0:
                paymentFormActivity.opex_lambda$sendData$58(tLObject, tL_error);
                break;
            case 1:
                paymentFormActivity.opex_lambda$loadPasswordInfo$35(tLObject, tL_error);
                break;
            case 2:
                paymentFormActivity.opex_lambda$sendSavePassword$42(tLObject, tL_error);
                break;
            default:
                paymentFormActivity.opex_lambda$sendData$63(tLObject, tL_error);
                break;
        }
    }
}
