package org.telegram.ui.Opexgram;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stars.StarGiftOnchainSalePayload;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.AuctionJoinSheet;
import org.telegram.ui.Gifts.OnchainGiftConfirmSheet;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class w implements Utilities.Callback2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public final void run(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                AIEditorAlert.x0((AIEditorAlert) obj5, (Browser.Progress) obj4, (TL_aicompose.TL_aiComposeTone) obj3, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                AIEditorAlert.AiStyleAlert.l0((AIEditorAlert.AiStyleAlert) obj5, (Theme.ResourcesProvider) obj4, (TL_aicompose.AiComposeTone) obj3, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                AIEditorAlert.CreateAiStyleAlert.o0((AIEditorAlert.CreateAiStyleAlert) obj5, (Browser.Progress) obj4, (AlertDialog) obj3, (TLRPC.Bool) obj, (TLRPC.TL_error) obj2);
                break;
            case 3:
                ((AuctionJoinSheet) obj5).opex_lambda$new$2((HintView2[]) obj4, (FrameLayout) obj3, (View) obj, (CharSequence) obj2);
                break;
            case 4:
                ChatActivity.S4((ChatActivity) obj5, (TL_account.getWebPagePreview) obj4, (Utilities.Callback2) obj3, (Boolean) obj, (TLRPC.WebPage) obj2);
                break;
            case 5:
                ConnectionsManager.z((ConnectionsManager) obj5, (Executor) obj4, (Utilities.Callback2) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 6:
                DialogsActivity.e2((DialogsActivity) obj5, (ChannelCreateActivity) obj4, (AlertDialog) obj3, (BaseFragment) obj, (Long) obj2);
                break;
            case 7:
                ((GiftOfferSheet) obj5).opex_lambda$openConfirmAlert$7((Browser.Progress) obj4, (AlertDialog) obj3, (TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 8:
                ((GramWallet) obj5).opex_lambda$resolveWallet$80((String) obj4, (Utilities.Callback2) obj3, (TL_wallet.userAddresses) obj, (TLRPC.TL_error) obj2);
                break;
            case 9:
                ((GramWallet) obj5).opex_lambda$resolveWallet$78((Utilities.Callback2) obj4, (TLRPC.User) obj3, (TL_wallet.userAddresses) obj, (TLRPC.TL_error) obj2);
                break;
            case 10:
                ((GramWallet) obj5).opex_lambda$makeSureSecretPhraseBackedUpLocally$67((Utilities.Callback) obj4, (TL_wallet.TL_walletState) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 11:
                ((GramWallet) obj5).opex_lambda$enableBackup$25((Utilities.Callback) obj4, (TL_wallet.enableBackup) obj3, (WalletEngine2.ImportedWalletProof) obj, (String) obj2);
                break;
            case 12:
                ((GramWallet) obj5).opex_lambda$disableBackup$19((Utilities.Callback) obj4, (GramWallet.PreparedDisableBackup) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 13:
                ((GramWallet) obj5).opex_lambda$completeFetchingSecretPhrase$63((AlertDialog) obj4, (Utilities.Callback2) obj3, (GramWallet.SecretPhrase) obj, (String) obj2);
                break;
            case 14:
                ((GramWalletTonConnect) obj5).opex_lambda$preview$49((GramWalletTonConnect.Pending) obj4, (Utilities.Callback2) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
            case 15:
                OnchainGiftConfirmSheet.opex_lambda$estimateFee$10((boolean[]) obj5, (b04) obj4, (Utilities.Callback) obj3, (TL_wallet.walletTransaction) obj, (String) obj2);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                OnchainGiftSale.opex_lambda$quoteStarsLot$14((Utilities.Callback) obj5, (Utilities.Callback2) obj4, (TL_stars.TL_starGiftUnique) obj3, (TL_stars.StarGiftOnchainSalePayload) obj, (TLRPC.TL_error) obj2);
                break;
            case 17:
                PasskeysActivity.n((BottomSheet) obj5, (TL_account.Passkey) obj4, (String) obj3, (TL_account.Passkeys) obj, (TLRPC.TL_error) obj2);
                break;
            case 18:
                ResaleGiftsFragment.SelectGiftSheet.q0((ResaleGiftsFragment.SelectGiftSheet) obj5, (Browser.Progress) obj4, (TL_stars.TL_starGiftUnique) obj3, (Boolean) obj, (String) obj2);
                break;
            case 19:
                ((StarGiftSheet) obj5).opex_lambda$openValueStats$233((HintView2[]) obj4, (FrameLayout) obj3, (View) obj, (CharSequence) obj2);
                break;
            case 20:
                WalletActivity.opex_lambda$openOnramp$48((Utilities.Callback) obj5, (GramWallet) obj4, (ConnectionsManager) obj3, (Vector) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((WalletKeysBackupFragment) obj5).opex_lambda$onClick$21((AlertDialog) obj4, (GramWallet) obj3, (Long) obj, (String) obj2);
                break;
        }
    }
}
