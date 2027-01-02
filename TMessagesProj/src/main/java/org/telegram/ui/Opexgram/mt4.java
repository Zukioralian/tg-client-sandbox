package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.PaymentFormActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class mt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PaymentFormActivity b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ mt4(PaymentFormActivity paymentFormActivity, TLObject tLObject, byte b) {
        this.a = b;
        this.b = paymentFormActivity;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        PaymentFormActivity paymentFormActivity = this.b;
        switch (b) {
            case 0:
                paymentFormActivity.opex_lambda$sendData$57(tLObject);
                break;
            case 1:
                paymentFormActivity.opex_lambda$sendData$67(tLObject);
                break;
            default:
                paymentFormActivity.opex_lambda$sendData$62(tLObject);
                break;
        }
    }
}
