package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PaymentFormActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class lt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PaymentFormActivity b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ lt4(PaymentFormActivity paymentFormActivity, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = paymentFormActivity;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        PaymentFormActivity paymentFormActivity = this.b;
        switch (b) {
            case 0:
                paymentFormActivity.opex_lambda$loadPasswordInfo$34(tL_error, tLObject);
                break;
            case 1:
                paymentFormActivity.opex_lambda$sendForm$54(tL_error, tLObject);
                break;
            default:
                paymentFormActivity.opex_lambda$sendSavedForm$50(tL_error, tLObject);
                break;
        }
    }
}
