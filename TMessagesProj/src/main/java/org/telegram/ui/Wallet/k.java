package org.telegram.ui.Wallet;

import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k(GramWalletStorageAuth.Request request, GramWalletStorageAuth.Current current, boolean z) {
        this.c = request;
        this.d = current;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                GramWalletStorageAuth.opex_lambda$authenticate$0((GramWalletStorageAuth.Request) obj2, (GramWalletStorageAuth.Current) obj, z);
                break;
            default:
                PasswordRequest.opex_lambda$init$4((PasswordRequest.RequestScope) obj2, z, (TwoStepVerificationActivity) obj);
                break;
        }
    }

    public /* synthetic */ k(PasswordRequest.RequestScope requestScope, boolean z, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.c = requestScope;
        this.b = z;
        this.d = twoStepVerificationActivity;
    }
}
