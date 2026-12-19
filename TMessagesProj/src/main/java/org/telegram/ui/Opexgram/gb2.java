package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController$DialogFilter;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;

import org.telegram.messenger.SaveToGallerySettingsHelper$DialogException;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.SimpleActionBarMenuItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkActionView;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.Components.PhotoViewerCoverEditor;
import org.telegram.ui.Components.Premium.boosts.cells.selector.SelectorSearchCell;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Stars.MessageSuggestionOfferSheet;
import org.telegram.ui.Stories.HighlightMessageSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.Wallet.NavBottomSheet;
import org.telegram.ui.Wallet.WalletActivity;
import org.telegram.ui.Wallet.WalletRecipientView;
import org.telegram.ui.iv.RichCommand;
import org.telegram.ui.iv.RichCommandSuggestions;
import org.telegram.ui.iv.RichTextCell;

public final /* synthetic */ class gb2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gb2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                GramWalletTonConnect.L((JSONObject) obj3, (NavBottomSheet) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 1:
                HighlightMessageSheet.b((Utilities.Callback) obj3, (long[]) obj2, (BottomSheet) obj, view);
                break;
            case 2:
                LPhotoPaintView.T((LPhotoPaintView) obj3, (Context) obj2, (Bitmap) obj, view);
                break;
            case 3:
                LinkActionView.i((LinkActionView) obj3, (BottomSheet) obj2, (BaseFragment) obj, view);
                break;
            case 4:
                ((MainTabsActivity) obj3).lambda$openFoldersSelector$8((ItemOptions) obj2, (MessagesController$DialogFilter) obj, view);
                break;
            case 5:
                MessageSuggestionOfferSheet.l0((MessageSuggestionOfferSheet) obj3, (Context) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 6:
                OAuthSheet.lambda$showMatchCodeSheet$25((BottomSheet[]) obj3, (Utilities.Callback) obj2, (String) obj, view);
                break;
            case 7:
                OAuthSheet.lambda$showMatchCodeSheet$27((ButtonWithCounterView) obj3, (BottomSheet[]) obj2, (Runnable) obj, view);
                break;
            case 8:
                x74 x74Var = (x74) obj3;
                BaseFragment baseFragment = (BaseFragment) obj2;
                MessageObject messageObject = (MessageObject) obj;
                if (!x74Var.w) {
                    int currentAccount = baseFragment.getCurrentAccount();
                    if (messageObject == null) {
                        Pattern pattern = u74.a;
                    } else {
                        u74.i();
                        if (u74.d.remove(u74.k(currentAccount, messageObject.getId(), messageObject.getDialogId())) != null) {
                            u74.n();
                            try {
                                NotificationCenter.getInstance(currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.factCheckLoaded, new Object[0]);
                            } catch (Throwable th) {
                                FileLog.e(th, false);
                            }
                        }
                    }
                    x74Var.request();
                    break;
                }
                break;
            case 9:
                we4 we4Var = (we4) obj2;
                Runnable runnable = (Runnable) obj;
                BottomSheet bottomSheet = ((BottomSheet[]) obj3)[0];
                if (bottomSheet != null) {
                    bottomSheet.dismiss();
                }
                Activity parentActivity = we4Var.getParentActivity();
                if (parentActivity != null) {
                    wh4.a(parentActivity, we4Var.getResourceProvider(), R.OpexgramAiKey, p74.a(), p74.o() == 1 ? "AIza…" : "sk-…", 145, true, new ln1(runnable, (byte) 4));
                    break;
                }
                break;
            case 10:
                BaseFragment baseFragment2 = (BaseFragment) obj2;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) obj;
                rf4.b();
                BottomSheet bottomSheet2 = ((BottomSheet[]) obj3)[0];
                if (bottomSheet2 != null) {
                    bottomSheet2.dismiss();
                }
                AndroidUtilities.runOnUIThread(new ra4(new WeakReference(baseFragment2), chatlist_chatlistinvite, (byte) 18), 180L);
                break;
            case 11:
                PermanentLinkBottomSheet.n0((PermanentLinkBottomSheet) obj3, (TLRPC.ChatFull) obj2, (BaseFragment) obj, view);
                break;
            case 12:
                PhotoViewerCoverEditor.a((PhotoViewerCoverEditor) obj3, (Context) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ProfileGiftsContainer.Page.o((ProfileGiftsContainer.Page) obj3, (ItemOptions) obj2, (TL_stars.SavedStarGift) obj, view);
                break;
            case 14:
                RichCommandSuggestions.a((RichCommandSuggestions) obj3, (RichTextCell) obj2, (RichCommand) obj, view);
                break;
            case 15:
                ((SaveToGallerySettingsActivity) obj3).lambda$createView$4((ActionBarPopupWindow) obj2, (SaveToGallerySettingsHelper$DialogException) obj, view);
                break;
            case 16:
                SelectorSearchCell.a((SelectorSearchCell) obj3, (HashSet) obj2, (Runnable) obj, view);
                break;
            case 17:
                TranslateButton.n((TranslateButton) obj3, (TranslateController) obj2, (ActionBarPopupWindow) obj, view);
                break;
            case 18:
                WalletActivity.r0((WalletActivity) obj3, (Context) obj2, (SimpleActionBarMenuItem) obj, view);
                break;
            case 19:
                WalletActivity.p((GramWallet) obj3, (TL_wallet.currencyRate) obj2, (ItemOptions) obj, view);
                break;
            default:
                WalletRecipientView.a((WalletRecipientView) obj3, (AlertDialog[]) obj2, (Runnable) obj, view);
                break;
        }
    }
}
