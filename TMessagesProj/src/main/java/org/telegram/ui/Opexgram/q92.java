package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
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
                GramWallet.G((GramWallet) obj5, (GramWallet.AddressInfo) obj6, (String) obj3, (Runnable) obj4, (TLGen_toncenter_ApiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                GramWallet.z((GramWallet) obj5, (Utilities.Callback2) obj6, (String) obj3, (String) obj4, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 2:
                GramWallet.c((GramWallet) obj5, (GramWallet.SecretPhrase) obj6, (Utilities.Callback) obj3, (byte[]) obj4, (TLGen_InputCheckPasswordSRP) obj, (Utilities.Callback) obj2);
                break;
            case 3:
                GramWallet.F0((GramWallet) obj5, (w92) obj6, (GramWallet.SecretPhrase) obj3, (byte[]) obj4, (Vector) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                GramWallet.S((Utilities.Callback) obj5, (Utilities.Callback) obj6, (byte[]) obj3, (TLGen_InputCheckPasswordSRP) obj4, (WalletEngine2.ImportedWalletProof) obj, (String) obj2);
                break;
            case 5:
                GramWallet.TransactionsList.d((GramWallet.TransactionsList) obj5, (String) obj3, (String) obj6, (String) obj4, (TLGen_WalletUserAddress) obj, (String) obj2);
                break;
            case 6:
                GramWalletTonConnect.i((w92) obj5, (GramWallet.SecretPhrase) obj6, (GramWalletTonConnect.Pending) obj3, (ob2) obj4, (TLGen_wallet_TonConnectChallenge) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                MediaDataController.s2((MediaDataController) obj5, (String) obj3, (Utilities.Callback) obj6, (TLGen_InputStickerSet) obj4, (Boolean) obj, (TLRPC.TL_messages_stickerSet) obj2);
                break;
            case 8:
                OAuthSheet.q((AlertDialog) obj5, (Runnable) obj4, (String) obj3, (Theme.ResourcesProvider) obj6, (TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 9:
                StarGiftSheet.O1((StarGiftSheet) obj5, (Utilities.Callback2) obj6, (ArrayList) obj3, (Runnable) obj4, (TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 10:
                StarGiftSheet.o4((StarGiftSheet) obj5, (Browser.Progress) obj6, (GiftRecipientSheet) obj3, (Utilities.Callback) obj4, (TLGen_payments_StarGiftDepositPayload) obj, (TLRPC.TL_error) obj2);
                break;
            case 11:
                WalletActivity.f1((boolean[]) obj5, (NewBottomSheet[]) obj6, (Theme.ResourcesProvider) obj3, (SpoilersTextView) obj4, (String) obj, (String) obj2);
                break;
            default:
                WalletSendSelectSender.k((WalletSendSelectSender) obj6, (GramWallet) obj5, (TLGen_User) obj4, (String) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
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

    public /* synthetic */ q92(WalletSendSelectSender walletSendSelectSender, GramWallet gramWallet, TLGen_User user, String str) {
        this.a = (byte) 12;
        this.d = walletSendSelectSender;
        this.b = gramWallet;
        this.e = user;
        this.c = str;
    }
}
