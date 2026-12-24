package org.telegram.ui.Wallet;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class k0 implements TwoStepVerificationActivity.TwoStepVerificationActivityDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Utilities.CallbackReturn c;
    public final /* synthetic */ Utilities.Callback2 d;
    public final /* synthetic */ TwoStepVerificationActivity e;
    public final /* synthetic */ Utilities.Callback3 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ PasswordRequest.RequestScope n;

    public /* synthetic */ k0(int i, Utilities.CallbackReturn callbackReturn, Utilities.Callback2 callback2, TwoStepVerificationActivity twoStepVerificationActivity, Utilities.Callback3 callback3, boolean z, boolean z2, PasswordRequest.RequestScope requestScope, byte b) {
        this.a = b;
        this.b = i;
        this.c = callbackReturn;
        this.d = callback2;
        this.e = twoStepVerificationActivity;
        this.f = callback3;
        this.h = z;
        this.l = z2;
        this.n = requestScope;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity.TwoStepVerificationActivityDelegate
    public final void didEnterPassword(TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                PasswordRequest.init(this.b, this.c, this.d, inputCheckPasswordSRP, this.e, this.f, this.h, this.l, this.n);
                break;
            default:
                PasswordRequest.init(this.b, this.c, this.d, inputCheckPasswordSRP, this.e, this.f, this.h, this.l, this.n);
                break;
        }
    }
}
