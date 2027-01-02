package org.telegram.ui.Wallet;

import android.view.View;

/* loaded from: classes4.dex */
public final /* synthetic */ class u implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                GramWalletWidget.opex_lambda$showSignData$18((GramWalletWidget.Window) obj, view);
                break;
            case 1:
                GramWalletWidget.opex_lambda$showTransaction$7((GramWalletWidget.Window) obj, view);
                break;
            default:
                ((WalletSearchTabs) obj).opex_lambda$new$1(view);
                break;
        }
    }
}
