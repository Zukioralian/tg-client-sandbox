package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LoginActivity;

public final /* synthetic */ class x23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginPayView b;
    public final /* synthetic */ TLRPC.TL_inputStorePaymentAuthCode c;
    public final /* synthetic */ TLRPC.PaymentForm d;

    public /* synthetic */ x23(LoginActivity.LoginPayView loginPayView, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, TLRPC.PaymentForm paymentForm, byte b) {
        this.a = b;
        this.b = loginPayView;
        this.c = tL_inputStorePaymentAuthCode;
        this.d = paymentForm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.PaymentForm paymentForm = this.d;
        TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = this.c;
        LoginActivity.LoginPayView loginPayView = this.b;
        switch (b) {
            case 0:
                LoginActivity.LoginPayView.z(loginPayView, tL_inputStorePaymentAuthCode, paymentForm);
                break;
            default:
                LoginActivity.LoginPayView.w(loginPayView, tL_inputStorePaymentAuthCode, paymentForm);
                break;
        }
    }
}
