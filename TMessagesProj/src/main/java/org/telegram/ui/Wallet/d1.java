package org.telegram.ui.Wallet;


/* loaded from: classes4.dex */
public final /* synthetic */ class d1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletGiftCell b;

    public /* synthetic */ d1(WalletGiftCell walletGiftCell, byte b) {
        this.a = b;
        this.b = walletGiftCell;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WalletGiftCell walletGiftCell = this.b;
        switch (b) {
            case 0:
                WalletGiftStickers.lambda$toss$6(walletGiftCell);
                break;
            default:
                WalletGiftStickers.AnonymousClass3.lambda$run$0(walletGiftCell);
                break;
        }
    }
}
