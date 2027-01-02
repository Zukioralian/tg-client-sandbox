package org.telegram.ui.Wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class b1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletGiftStickers b;

    public /* synthetic */ b1(WalletGiftStickers walletGiftStickers, byte b) {
        this.a = b;
        this.b = walletGiftStickers;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WalletGiftStickers walletGiftStickers = this.b;
        switch (b) {
            case 0:
                walletGiftStickers.opex_lambda$showMenu$5();
                break;
            case 1:
                walletGiftStickers.sendCard();
                break;
            case 2:
                walletGiftStickers.opex_lambda$new$0();
                break;
            default:
                walletGiftStickers.opex_lambda$new$1();
                break;
        }
    }
}
