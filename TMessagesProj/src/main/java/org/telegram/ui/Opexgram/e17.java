package org.telegram.ui.Opexgram;

import org.telegram.ui.Wallet.WalletActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class e17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletActivity.TabsView b;

    public /* synthetic */ e17(WalletActivity.TabsView tabsView, byte b) {
        this.a = b;
        this.b = tabsView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WalletActivity.TabsView tabsView = this.b;
        switch (b) {
            case 0:
                tabsView.opex_lambda$new$0();
                break;
            default:
                tabsView.stepAnimation();
                break;
        }
    }
}
