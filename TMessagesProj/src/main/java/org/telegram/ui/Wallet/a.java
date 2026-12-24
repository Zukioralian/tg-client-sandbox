package org.telegram.ui.Wallet;

import android.content.Context;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((GramWallet.C1EmulationRequest) obj).cancel();
                break;
            case 1:
                ((GramWallet.C2EmulationRequest) obj).cancel();
                break;
            case 2:
                GramWalletStorageAuth.lambda$authenticate$1((GramWalletStorageAuth.Request) obj);
                break;
            case 3:
                int i = WalletActivity.AnonymousClass15.a;
                ((WalletActivity) obj).loadMoreNfts();
                break;
            case 4:
                ((WalletActivity.AnonymousClass28) obj).tick();
                break;
            case 5:
                ((WalletActivity.WalletHeaderSnapHelper) obj).lambda$new$0();
                break;
            case 6:
                ((WalletActivity.WalletQrCodeView) obj).lambda$new$0();
                break;
            case 7:
                WalletCard2DMaterial.lambda$prewarm$1((Context) obj);
                break;
            default:
                ((WalletQrDiamond) obj).updatePose();
                break;
        }
    }
}
