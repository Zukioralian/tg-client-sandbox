package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

public final /* synthetic */ class w23 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginPayView b;
    public final /* synthetic */ TLRPC.TL_inputStorePaymentAuthCode c;
    public final /* synthetic */ TLRPC.PaymentForm d;

    public /* synthetic */ w23(LoginActivity.LoginPayView loginPayView, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, TLRPC.PaymentForm paymentForm, byte b) {
        this.a = b;
        this.b = loginPayView;
        this.c = tL_inputStorePaymentAuthCode;
        this.d = paymentForm;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        TLRPC.PaymentForm paymentForm = this.d;
        TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = this.c;
        LoginActivity.LoginPayView loginPayView = this.b;
        switch (b) {
            case 0:
                LoginActivity.LoginPayView.x(loginPayView, tL_inputStorePaymentAuthCode, paymentForm, (TLRPC.TL_payments_paymentResult) obj);
                break;
            default:
                LoginActivity.LoginPayView.E(loginPayView, tL_inputStorePaymentAuthCode, paymentForm, (TLRPC.payments_PaymentResult) obj);
                break;
        }
    }
}
