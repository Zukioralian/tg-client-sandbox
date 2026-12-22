package org.telegram.ui.Opexgram;
import org.telegram.messenger.NotificationCenter;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.GramWalletWidget;

public final class pb2 implements NotificationCenter.NotificationCenterDelegate {
    public final int[] a;
    public final GramWallet b;
    public final GramWalletTonConnect.Transaction c;
    public final Runnable[] d;

    public pb2(int[] iArr, GramWallet gramWallet, GramWalletTonConnect.Transaction transaction, Runnable[] runnableArr) {
        this.a = iArr;
        this.b = gramWallet;
        this.c = transaction;
        this.d = runnableArr;
    }

    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        GramWalletWidget.i(this.a, this.b, this.c, this.d, i, i2, objArr);
    }
}
