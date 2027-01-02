package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tlgen.*;
import org.telegram.ui.LoginActivity;

public final /* synthetic */ class w23 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginPayView b;
    public final /* synthetic */ TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode c;
    public final /* synthetic */ TLGen_payments_PaymentForm d;

    public /* synthetic */ w23(LoginActivity.LoginPayView loginPayView, TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, TLGen_payments_PaymentForm paymentForm, byte b) {
        this.a = b;
        this.b = loginPayView;
        this.c = tL_inputStorePaymentAuthCode;
        this.d = paymentForm;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        TLGen_payments_PaymentForm paymentForm = this.d;
        TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = this.c;
        LoginActivity.LoginPayView loginPayView = this.b;
        switch (b) {
            case 0:
                LoginActivity.LoginPayView.x(loginPayView, tL_inputStorePaymentAuthCode, paymentForm, (TLGen_payments_PaymentResult_paymentResult) obj);
                break;
            default:
                LoginActivity.LoginPayView.E(loginPayView, tL_inputStorePaymentAuthCode, paymentForm, (TLGen_payments_PaymentResult) obj);
                break;
        }
    }
}
