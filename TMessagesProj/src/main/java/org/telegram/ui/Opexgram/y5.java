package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.SimpleTextView;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LinkActionView;
import org.telegram.ui.Components.MessagePreviewView;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Paint.PersistColorPalette;
import org.telegram.ui.Gifts.ActiveAuctionsSheet;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MessageSendPreview;
import org.telegram.ui.NewsLanguageMenu;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.RevenueSharingAdsInfoBottomSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Wallet.NewBottomSheet;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletRecipientView;
import org.telegram.ui.Wallet.WalletTonConnectSessionsFragment;
import org.telegram.ui.bots.BotAdView;
import org.telegram.ui.bots.BotStorage;

/* loaded from: classes4.dex */
public final /* synthetic */ class y5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y5(Context context, VideoAds videoAds, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, ItemOptions itemOptions) {
        this.a = (byte) 16;
        this.b = videoAds;
        this.d = itemOptions;
        this.e = tL_sponsoredMessage;
        this.c = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ActiveAuctionsSheet.m0((ActiveAuctionsSheet) obj4, (Context) obj3, (Theme.ResourcesProvider) obj, (GiftAuctionController.Auction) obj2, view);
                break;
            case 1:
                AlertsCreator.opex_lambda$createSoundFrequencyPickerDialog$188((NumberPicker) obj4, (NumberPicker) obj3, (AlertsCreator.SoundFrequencyDelegate) obj, (BottomSheet.Builder) obj2, view);
                break;
            case 2:
                ((BotAdView) obj4).opex_lambda$set$3((ChatActivity) obj3, (MessageObject) obj, (String) obj2, view);
                break;
            case 3:
                BotStorage.opex_lambda$showChooseStorage$2((String[]) obj4, (BotStorage.StorageConfig) obj3, (ArrayList) obj, (ButtonWithCounterView) obj2, view);
                break;
            case 4:
                BotStorage.opex_lambda$showChooseStorage$3((boolean[]) obj4, (Utilities.Callback) obj3, (String[]) obj, (BottomSheet) obj2, view);
                break;
            case 5:
                CallLogActivity.opex_lambda$showCallLinkSheet$29((BottomSheet) obj4, (Theme.ResourcesProvider) obj, (ImageView) obj3, (uj) obj2, view);
                break;
            case 6:
                ((ChatActivityEnterView) obj4).opex_lambda$setEditingMessageObject$113((ArrayList) obj3, (MessagePreviewView.ToggleButton) obj, (MessageSendPreview) obj2, view);
                break;
            case 7:
                ((ChatActivityEnterView) obj4).opex_lambda$setEditingMessageObject$114((MessageObject.GroupedMessages) obj3, (MessageObject) obj, (MessageSendPreview) obj2, view);
                break;
            case 8:
                ((ChatAttachAlert) obj4).opex_lambda$new$33((Context) obj3, (ActionBarMenuSubItem) obj2, (Theme.ResourcesProvider) obj, view);
                break;
            case 9:
                ((LinkActionView) obj4).opex_lambda$new$9((Context) obj3, (BottomSheet) obj, (BaseFragment) obj2, view);
                break;
            case 10:
                ((LoginActivity.LoginPayView) obj4).opex_lambda$setParams$2((String) obj3, (String) obj, (String) obj2, view);
                break;
            case 11:
                NewsLanguageMenu.opex_lambda$addItem$5((String) obj4, (String) obj3, (HashSet) obj, (i80) obj2, view);
                break;
            case 12:
                ((PaintView) obj4).opex_lambda$new$12((Context) obj3, (Bitmap) obj, (PersistColorPalette) obj2, view);
                break;
            case 13:
                ((ProfileActivity) obj4).opex_lambda$updateProfileData$117((TLRPC.EmojiStatus) obj3, (TLRPC.User) obj, (SimpleTextView) obj2, view);
                break;
            case 14:
                ((ProfileGiftsContainer.UnpinSheet) obj4).opex_lambda$new$2((StarsController.GiftsList) obj3, (TL_stars.SavedStarGift) obj, (Utilities.Callback0Return) obj2, view);
                break;
            case 15:
                ((RevenueSharingAdsInfoBottomSheet) obj4).opex_lambda$new$1((Utilities.Callback) obj3, (Theme.ResourcesProvider) obj, (ImageView) obj2, view);
                break;
            case 16:
                ((VideoAds) obj4).opex_lambda$show$7((ItemOptions) obj, (TLRPC.TL_sponsoredMessage) obj2, (Context) obj3, view);
                break;
            case 17:
                WalletKeysBackupFragment.opex_lambda$showRecoveryPhraseAlert$5((Context) obj3, (Theme.ResourcesProvider) obj, (Runnable) obj4, (BottomSheet) obj2, view);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((WalletRecipientView) obj4).opex_lambda$new$2((Theme.ResourcesProvider) obj, (Runnable) obj3, (Runnable) obj2, view);
                break;
            default:
                WalletTonConnectSessionsFragment.opex_lambda$openSessionSheet$3((ButtonWithCounterView) obj4, (Utilities.Callback) obj3, (NewBottomSheet) obj2, (Theme.ResourcesProvider) obj, view);
                break;
        }
    }

    public /* synthetic */ y5(Context context, Theme.ResourcesProvider resourcesProvider, Runnable runnable, BottomSheet bottomSheet) {
        this.a = (byte) 17;
        this.c = context;
        this.d = resourcesProvider;
        this.b = runnable;
        this.e = bottomSheet;
    }

    public /* synthetic */ y5(KeyEvent.Callback callback, Object obj, Object obj2, Theme.ResourcesProvider resourcesProvider, byte b) {
        this.a = b;
        this.b = callback;
        this.c = obj;
        this.e = obj2;
        this.d = resourcesProvider;
    }

    public /* synthetic */ y5(KeyEvent.Callback callback, Theme.ResourcesProvider resourcesProvider, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = callback;
        this.d = resourcesProvider;
        this.c = obj;
        this.e = runnable;
    }

    public /* synthetic */ y5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
