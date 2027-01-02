package org.telegram.ui.Wallet;


/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ e(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                GramWallet.PendingDisableBackup.opex_lambda$disableBackup$0();
                break;
            default:
                WalletCard2DMaterial.opex_lambda$prewarm$0();
                break;
        }
    }
}
