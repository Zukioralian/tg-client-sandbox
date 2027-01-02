package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.ChannelColorActivity;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.boosts.GiftInfoBottomSheet;
import org.telegram.ui.Components.Premium.boosts.ReassignBoostBottomSheet;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.NewsTranslator;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletStorage;
import org.telegram.ui.Wallet.WalletImportFragment;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;

public final /* synthetic */ class sc0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sc0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                ((ChannelColorActivity) obj5).opex_lambda$buttonClick$7((boolean[]) obj4, (int[]) obj3, (int[]) obj2, (TLRPC.TL_error) obj);
                break;
            case 1:
                ChatActivityEnterView.U((ChatActivityEnterView) obj5, (MessageObject) obj4, (TL_keyboard.TL_buttonTypeRequestPeer) obj3, (TLRPC.User) obj2, (TLRPC.User) obj);
                break;
            case 2:
                ChatAttachAlertLocationLayout.s((ChatAttachAlertLocationLayout) obj5, (ChatActivity) obj4, (TLRPC.TL_messageMediaGeo) obj3, (Theme.ResourcesProvider) obj2, (Long) obj);
                break;
            case 3:
                ChatAttachAlertLocationLayout.r((ChatAttachAlertLocationLayout) obj5, (ChatActivity) obj4, (TLRPC.TL_messageMediaVenue) obj3, (Theme.ResourcesProvider) obj2, (Long) obj);
                break;
            case 4:
                ChatAttachAlertPollLayout.z((ChatAttachAlertPollLayout) obj5, (ChatActivity) obj4, (TLRPC.TL_messageMediaPoll) obj3, (ArrayList) obj2, (Long) obj);
                break;
            case 5:
                ((DialogsActivity) obj5).opex_lambda$createGroupForThis$72((Long) obj4, (ChannelCreateActivity) obj3, (BaseFragment) obj2, (Runnable) obj);
                break;
            case 6:
                GiftAuctionController.f((GiftAuctionController) obj5, (TL_payments.TL_StarGiftAuctionState) obj4, (Utilities.Callback2) obj3, (TLRPC.TL_error) obj2, (ArrayList) obj);
                break;
            case 7:
                GiftInfoBottomSheet.m0((AtomicBoolean) obj5, (BaseFragment) obj4, (String) obj3, (Browser.Progress) obj2, (TLRPC.TL_payments_checkedGiftCode) obj);
                break;
            case 8:
                GiftSheet.K0((GiftSheet) obj5, (Browser.Progress) obj4, (Utilities.Callback) obj3, (StarGiftSheet) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                GramWallet.q0((GramWallet) obj5, (GramWallet.AddressInfo) obj4, (String) obj3, (Runnable) obj2, (byte[]) obj);
                break;
            case 10:
                ((NewsTranslator) obj5).opex_lambda$detect$4((TLRPC.Message) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 11:
                QuickRepliesActivity.opex_lambda$openRenameReplyAlert$3((Runnable[]) obj5, (ValueAnimator[]) obj4, (TextView) obj3, (TextView) obj2, (Boolean) obj);
                break;
            case 12:
                ReassignBoostBottomSheet.o0((ReassignBoostBottomSheet) obj5, (TLRPC.Chat) obj4, (ArrayList) obj3, (HashSet) obj2, (TL_stories.TL_premium_myBoosts) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ReassignBoostBottomSheet.n0((ReassignBoostBottomSheet) obj5, (TL_stories.TL_premium_myBoosts) obj4, (List) obj3, (HashSet) obj2, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 14:
                ((SelectAnimatedEmojiDialog) obj5).opex_lambda$search$25((String[]) obj4, (String) obj3, (LinkedHashSet) obj2, (Runnable) obj);
                break;
            case 15:
                ((SelectAnimatedEmojiDialog) obj5).opex_lambda$search$29((String) obj4, (ArrayList) obj3, (HashMap) obj2, (Runnable) obj);
                break;
            case 16:
                SharedMediaLayout.b0((SharedMediaLayout) obj5, (HashSet) obj4, (TL_stories.StoryItem) obj3, (ItemOptions) obj2, (StoriesController.StoryAlbum) obj);
                break;
            case 17:
                WalletImportFragment.e((WalletImportFragment) obj5, (String) obj4, (GramWallet) obj3, (BaseFragment) obj2, (String) obj);
                break;
            case 18:
                WalletKeysBackupFragment.k((WalletKeysBackupFragment) obj5, (Utilities.Callback) obj4, (ArrayList) obj3, (GramWallet) obj2, (String) obj);
                break;
            default:
                WalletKeysBackupFragment.O((WalletKeysBackupFragment) obj5, (GramWallet) obj4, (String) obj3, (GramWalletStorage) obj2, (Utilities.Callback) obj);
                break;
        }
    }
}
