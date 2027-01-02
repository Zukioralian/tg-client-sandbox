package org.telegram.ui.Opexgram;

import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.WalletActivity;

/* loaded from: classes2.dex */
public final /* synthetic */ class r62 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;

    public /* synthetic */ r62(Utilities.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                GiftAuctionController.opex_lambda$requestAuctionUpgrades$5(this.b, (TL_stars.starGiftUpgradeAttributes) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                GramWalletTonConnect.opex_lambda$disconnectSessionOnUIThread$11(this.b, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                MediaDataController.opex_lambda$searchStickerSets$251(this.b, (TLRPC.messages_FoundStickerSets) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                this.b.run((TL_stats.TL_statsPollStats) obj);
                break;
            default:
                WalletActivity.opex_lambda$openOnramp$47(this.b, (TL_toncenter.onrampSession) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
