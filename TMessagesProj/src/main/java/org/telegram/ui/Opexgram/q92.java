package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.spoilers.SpoilersTextView;
import org.telegram.ui.Gifts.GiftRecipientSheet;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.WalletSendSelectSender;

/* loaded from: classes4.dex */
public final /* synthetic */ class q92 implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q92(AlertDialog alertDialog, Runnable runnable, String str, Theme.ResourcesProvider resourcesProvider) {
        this.a = (byte) 8;
        this.b = alertDialog;
        this.e = runnable;
        this.c = str;
        this.d = resourcesProvider;
    }

    @Override // org.telegram.messenger.Utilities.Callback2
    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.b;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((GramWallet) obj5).lambda$getAddressBalanceAndPublicKey$82((GramWallet.AddressInfo) obj6, (String) obj3, (Runnable) obj4, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                ((GramWallet) obj5).lambda$decryptTransactionComment$51((Utilities.Callback2) obj6, (String) obj3, (String) obj4, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 2:
                ((GramWallet) obj5).lambda$importWallet$72((GramWallet.SecretPhrase) obj6, (Utilities.Callback) obj3, (byte[]) obj4, (TLRPC.InputCheckPasswordSRP) obj, (Utilities.Callback) obj2);
                break;
            case 3:
                ((GramWallet) obj5).lambda$enableBackup$26((w92) obj6, (GramWallet.SecretPhrase) obj3, (byte[]) obj4, (Vector) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                GramWallet.lambda$importWallet$71((Utilities.Callback) obj5, (Utilities.Callback) obj6, (byte[]) obj3, (TLRPC.InputCheckPasswordSRP) obj4, (WalletEngine2.ImportedWalletProof) obj, (String) obj2);
                break;
            case 5:
                ((GramWallet.TransactionsList) obj5).lambda$resolveStreamPeer$0((String) obj3, (String) obj6, (String) obj4, (TL_wallet.walletUserAddress) obj, (String) obj2);
                break;
            case 6:
                GramWalletTonConnect.lambda$decide$56((w92) obj5, (GramWallet.SecretPhrase) obj6, (GramWalletTonConnect.Pending) obj3, (ob2) obj4, (TL_wallet.tonConnectChallenge) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                ((MediaDataController) obj5).lambda$getStickerSet$38((String) obj3, (Utilities.Callback) obj6, (TLRPC.InputStickerSet) obj4, (Boolean) obj, (TLRPC.TL_messages_stickerSet) obj2);
                break;
            case 8:
                OAuthSheet.lambda$handle$22((AlertDialog) obj5, (Runnable) obj4, (String) obj3, (Theme.ResourcesProvider) obj6, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 9:
                ((StarGiftSheet) obj5).lambda$openCrafting$5((Utilities.Callback2) obj6, (ArrayList) obj3, (Runnable) obj4, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 10:
                StarGiftSheet giftSheet = (StarGiftSheet) obj5;
                Browser.Progress progress = (Browser.Progress) obj6;
                GiftRecipientSheet recipientSheet = (GiftRecipientSheet) obj3;
                Utilities.Callback callback = (Utilities.Callback) obj4;
                TL_stars.starGiftDepositPayload payload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error error = (TLRPC.TL_error) obj2;
                if (payload == null) {
                    progress.end();
                    BulletinFactory factory = recipientSheet != null
                            ? BulletinFactory.of(recipientSheet.container, giftSheet.resourcesProvider)
                            : giftSheet.getBulletinFactory();
                    factory.showForError(error);
                } else {
                    callback.run(payload);
                }
                break;
            case 11:
                WalletActivity.lambda$createTransactionSheetContent$61((boolean[]) obj5, (NewBottomSheet[]) obj6, (Theme.ResourcesProvider) obj3, (SpoilersTextView) obj4, (String) obj, (String) obj2);
                break;
            default:
                ((WalletSendSelectSender) obj6).lambda$selectRecipient$3((GramWallet) obj5, (TLRPC.User) obj4, (String) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ q92(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ q92(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }

    public /* synthetic */ q92(WalletSendSelectSender walletSendSelectSender, GramWallet gramWallet, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.d = walletSendSelectSender;
        this.b = gramWallet;
        this.e = user;
        this.c = str;
    }
}
