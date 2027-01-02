package org.telegram.ui.Opexgram;

import android.util.SparseArray;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;

/* loaded from: classes.dex */
public final /* synthetic */ class nd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nd(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        long j = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AndroidUtilities.applyProxyCheckResult((boolean[]) obj2, j, (ButtonSpan.TextViewButtons[]) obj);
                break;
            case 1:
                BulletinFactory.opex_lambda$createForwardedBulletin$7((kb) obj2, (BaseFragment) obj, j);
                break;
            case 2:
                ChannelAffiliateProgramsFragment.opex_lambda$showConnectAffiliateAlert$16((long[]) obj2, j, (Runnable) obj);
                break;
            case 3:
                ((ChatActivity) obj2).opex_lambda$sendSecretMediaDelete$173(j, (MessageObject) obj);
                break;
            case 4:
                ((ChatActivityEnterView) obj2).opex_lambda$didPressedBotButton$131((Runnable) obj, j);
                break;
            case 5:
                ((ChatAttachAlert) obj2).opex_lambda$new$27(j, (Theme.ResourcesProvider) obj);
                break;
            case 6:
                ((ChatThemeController) obj2).opex_lambda$processUpdate$9(j, (TLRPC.UserFull) obj);
                break;
            case 7:
                ((ChatUsersActivity) obj2).opex_lambda$createMenuForParticipant$14((TLRPC.User) obj, j);
                break;
            case 8:
                ((DialogStoriesCell) obj2).opex_lambda$openStoryForCell$5((DialogStoriesCell.StoryCell) obj, j);
                break;
            case 9:
                ((DialogsActivity) obj2).opex_lambda$didSelectResult$146(j, (rg1) obj);
                break;
            case 10:
                ((GiftSheet) obj2).opex_lambda$new$2((Utilities.Callback) obj, j);
                break;
            case 11:
                ((GroupCallActivity) obj2).opex_lambda$new$17((TLRPC.Updates) obj, j);
                break;
            case 12:
                ((LaunchActivity) obj2).opex_lambda$runLinkRequest$89((Long) obj, j);
                break;
            case 13:
                ((LaunchActivity) obj2).opex_lambda$processAttachedMenuBotFromShortcut$128(j, (lt2) obj);
                break;
            case 14:
                ((LocationActivity) obj2).opex_lambda$getRecentLocations$43((TLObject) obj, j);
                break;
            case 15:
                ((LocationController) obj2).opex_lambda$loadLiveLocations$25(j, (TLObject) obj);
                break;
            case 16:
                ((MediaDataController) obj2).opex_lambda$putBotInfo$203((TL_bots.BotInfo) obj, j);
                break;
            case 17:
                ((MediaDataController) obj2).opex_lambda$updateBotInfo$204((TL_update.TL_updateBotCommands) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MediaDataController) obj2).opex_lambda$savePinnedMessages$166((ArrayList) obj, j);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$416(j, (TL_update.TL_updateMessageWidgetData) obj);
                break;
            case 20:
                ((MessagesController) obj2).opex_lambda$didAddedNewTask$93(j, (SparseArray) obj);
                break;
            case 21:
                ((MessagesController) obj2).opex_lambda$addUserToChat$319((TLRPC.TL_chatInviteJoinResultWebView) obj, j);
                break;
            case 22:
                ((MessagesController) obj2).opex_lambda$getSavedReactionTags$511((TLRPC.messages_SavedReactionTags) obj, j);
                break;
            case 23:
                MessagesController.opex_lambda$convertToMegaGroup$277((MessagesStorage.LongCallback) obj2, (TLRPC.Updates) obj, j);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessagesController) obj2).opex_lambda$addUsersToChannel$287((TLRPC.TL_messages_invitedUsers) obj, j);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MessagesController) obj2).opex_lambda$saveSavedReactionsTags$513(j, (TLRPC.TL_messages_savedReactionsTags) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((MessagesController) obj2).opex_lambda$updateTimerProc$170(j, (TLRPC.TL_chatOnlines) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((MessagesStorage) obj2).opex_lambda$updateUserInfoContactBlocked$152(j, (TL_account.RequirementToContact) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesStorage) obj2).opex_lambda$createOrEditTopic$220(j, (TLRPC.TL_forumTopic) obj);
                break;
            default:
                ((MessagesStorage) obj2).opex_lambda$putChannelAdmins$144(j, (m33) obj);
                break;
        }
    }

    public /* synthetic */ nd(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
