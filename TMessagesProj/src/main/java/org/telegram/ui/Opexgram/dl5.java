package org.telegram.ui.Opexgram;

import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.simbinding.SimBindController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.SeekBarAccessibilityDelegate;
import org.telegram.ui.Components.SenderSelectPopup;
import org.telegram.ui.Components.SharedMediaFastScrollTooltip;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.SelectAudioAlert;

/* loaded from: classes2.dex */
public final /* synthetic */ class dl5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dl5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((SearchAdapterHelper) obj2).storeRecentHashtags((ArrayList<SearchAdapterHelper.HashtagObject>) obj);
                break;
            case 1:
                ((SecretChatHelper) obj2).onEncryptedSendError((TLRPC.Message) obj);
                break;
            case 2:
                ((SeekBarAccessibilityDelegate) obj2).sendAccessibilityEvent((View) obj, AccessibilityEvent.TYPE_VIEW_SELECTED);
                break;
            case 3:
                ((SelectAnimatedEmojiDialog) obj2).openStickerSettings((BaseFragment) obj);
                break;
            case 4:
                ((SelectAudioAlert) obj2).applySharedAudioResults((TLObject) obj);
                break;
            case 5:
                ((SelectAudioAlert) obj2).applyLocalAudioResults((ArrayList<MessageObject>) obj);
                break;
            case 6:
                ((SendMessagesHelper) obj2).showPriceChangedToast((ArrayList<MessageObject>) obj);
                break;
            case 7:
                ((SendMessagesHelper) obj2).applyShortSentMessage((TLRPC.TL_updateShortSentMessage) obj);
                break;
            case 8:
                ((SendMessagesHelper.ImportingStickers) obj2).finishMediaImport((String) obj);
                break;
            case 9:
                ((SenderSelectPopup) obj2).removeBulletinView((WindowManager) obj);
                break;
            case 10:
                ((SenderSelectPopup) obj2).openPremiumForSender((ChatActivity) obj);
                break;
            case 11:
                ((SettingsActivity) obj2).copySettingsLink((String) obj);
                break;
            case 12:
                ((SettingsActivity) obj2).launchAttachMenuBot((TLRPC.TL_attachMenuBot) obj);
                break;
            case 13:
                SharedMediaLayout.hideFastScrollHint((SharedMediaLayout.MediaPage) obj2, (SharedMediaFastScrollTooltip) obj);
                break;
            case 14:
                SharedMediaLayout.sortGiftList((StarsController.GiftsList) obj2, (Runnable[]) obj);
                break;
            case 15:
                ((SharedMediaLayout) obj2).onStoryAlbumCreated((StoriesController.StoryAlbum) obj);
                break;
            case 16:
                ((SharedMediaLayout.MediaSearchAdapter) obj2).runMediaSearch((String) obj);
                break;
            case 17:
                ((SharedMediaLayout.MediaSearchAdapter) obj2).applyMediaSearchResults((ArrayList<MessageObject>) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((SimBindController) obj2).applyUpdateState((TL_account.updateSimBindState) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StarGiftSheet.completeWalletTransferEstimate((Runnable[]) obj2, (Utilities.Callback<Long>) obj);
                break;
            case 20:
                ((StarGiftSheet) obj2).showRepostConfirmation((Long) obj);
                break;
            case 21:
                ((StarGiftSheet) obj2).continueUpgradeAfterBalanceCheck((StarsController) obj);
                break;
            case 22:
                ((StarGiftSheet) obj2).showWearStatistics((TLRPC.Chat) obj);
                break;
            case 23:
                ((StarGiftSheet) obj2).applyUpgradeUpdates((TLRPC.Updates) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((StarGiftSheet) obj2).opex_lambda$doUpgrade$145((ChatActivity) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((StarGiftSheet) obj2).opex_lambda$doUpgrade$148((boolean[]) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((StarGiftSheet) obj2).opex_lambda$showDeleteDescriptionAlert$78((TL_stars.TL_starGiftUnique) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((StarGiftSheet) obj2).opex_lambda$showDeleteDescriptionAlert$79((CharSequence) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((StarGiftSheet) obj2).showLoadedUniqueGift((TL_stars.TL_payments_uniqueStarGift) obj);
                break;
            default:
                StarGiftSheet.showUniqueGiftLoadError((AlertDialog) obj2, (TLRPC.TL_error) obj);
                break;
        }
    }
}
