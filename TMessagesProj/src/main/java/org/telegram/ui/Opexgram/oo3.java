package org.telegram.ui.Opexgram;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Comparator;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.ProxyRotationController;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Adapters.DialogsSearchAdapter.DialogSearchResult;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.Reactions.ReactionsLayoutInBubble;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stars.ProfileGiftsView;

public final /* synthetic */ class oo3 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oo3(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int opex_lambda$processChannelsUpdatesQueue$344;
        int opex_lambda$processLoadedMessages$203;
        int opex_lambda$processLoadedMessages$204;
        int opex_lambda$processLoadedMessages$205;
        int opex_lambda$processLoadedDialogFilters$26;
        int opex_lambda$processUpdatesQueue$346;
        int opex_lambda$processUpdatesQueue$347;
        int opex_lambda$loadDialogFilters$83;
        int opex_lambda$processLoadedFilterPeersInternal$87;
        int opex_lambda$localSearch$283;
        int opex_lambda$getMessagesInternal$180;
        int opex_lambda$quotesFor$0;
        int opex_lambda$updatePinnedOrder$4;
        int opex_lambda$updatePinnedOrder$5;
        switch (this.a) {
            case 0:
                opex_lambda$processChannelsUpdatesQueue$344 = MessagesController.opex_lambda$processChannelsUpdatesQueue$344((TLRPC.Updates) obj, (TLRPC.Updates) obj2);
                return opex_lambda$processChannelsUpdatesQueue$344;
            case 1:
                opex_lambda$processLoadedMessages$203 = MessagesController.opex_lambda$processLoadedMessages$203((MessageObject) obj, (MessageObject) obj2);
                return opex_lambda$processLoadedMessages$203;
            case 2:
                opex_lambda$processLoadedMessages$204 = MessagesController.opex_lambda$processLoadedMessages$204((MessageObject) obj, (MessageObject) obj2);
                return opex_lambda$processLoadedMessages$204;
            case 3:
                opex_lambda$processLoadedMessages$205 = MessagesController.opex_lambda$processLoadedMessages$205((MessageObject) obj, (MessageObject) obj2);
                return opex_lambda$processLoadedMessages$205;
            case 4:
                opex_lambda$processLoadedDialogFilters$26 = MessagesController.opex_lambda$processLoadedDialogFilters$26((MessagesController.DialogFilter) obj, (MessagesController.DialogFilter) obj2);
                return opex_lambda$processLoadedDialogFilters$26;
            case 5:
                opex_lambda$processUpdatesQueue$346 = MessagesController.opex_lambda$processUpdatesQueue$346((TLRPC.Updates) obj, (TLRPC.Updates) obj2);
                return opex_lambda$processUpdatesQueue$346;
            case 6:
                opex_lambda$processUpdatesQueue$347 = MessagesController.opex_lambda$processUpdatesQueue$347((TLRPC.Updates) obj, (TLRPC.Updates) obj2);
                return opex_lambda$processUpdatesQueue$347;
            case 7:
                opex_lambda$loadDialogFilters$83 = MessagesStorage.opex_lambda$loadDialogFilters$83((MessagesController.DialogFilter) obj, (MessagesController.DialogFilter) obj2);
                return opex_lambda$loadDialogFilters$83;
            case 8:
                opex_lambda$processLoadedFilterPeersInternal$87 = MessagesStorage.opex_lambda$processLoadedFilterPeersInternal$87((MessagesController.DialogFilter) obj, (MessagesController.DialogFilter) obj2);
                return opex_lambda$processLoadedFilterPeersInternal$87;
            case 9:
                opex_lambda$localSearch$283 = MessagesStorage.opex_lambda$localSearch$283((DialogsSearchAdapter.DialogSearchResult) obj, (DialogsSearchAdapter.DialogSearchResult) obj2);
                return opex_lambda$localSearch$283;
            case 10:
                opex_lambda$getMessagesInternal$180 = MessagesStorage.opex_lambda$getMessagesInternal$180((TLRPC.Message) obj, (TLRPC.Message) obj2);
                return opex_lambda$getMessagesInternal$180;
            case 11:
                return NewsActivity.compareAlbumMessages((MessageObject) obj, (MessageObject) obj2);
            case 12:
                return OAuthSheet.compareAccountLoginTime((Integer) obj, (Integer) obj2);
            case 13:
                return OpeningHoursActivity.compareOpeningTimes((TL_account.TL_businessWeeklyOpen) obj, (TL_account.TL_businessWeeklyOpen) obj2);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                MessageObject messageObject = (MessageObject) obj;
                MessageObject messageObject2 = (MessageObject) obj2;
                TLRPC.Message message = messageObject.messageOwner;
                int i = message == null ? 0 : message.date;
                TLRPC.Message message2 = messageObject2.messageOwner;
                int compare = Integer.compare(i, message2 != null ? message2.date : 0);
                return compare == 0 ? Integer.compare(messageObject.getId(), messageObject2.getId()) : compare;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return Integer.compare(((a94) obj2).d, ((a94) obj).d);
            case 16:
                b94 b94Var = (b94) obj;
                b94 b94Var2 = (b94) obj2;
                int i2 = b94Var.a;
                int i3 = b94Var2.a;
                return i2 != i3 ? Integer.compare(i3, i2) : Integer.compare(b94Var2.b, b94Var.b);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                tj4 tj4Var = (tj4) obj;
                tj4 tj4Var2 = (tj4) obj2;
                int i4 = tj4Var.d;
                int i5 = tj4Var2.d;
                return i4 != i5 ? Integer.compare(i4, i5) : Integer.compare(tj4Var.e, tj4Var2.e);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                MessageObject messageObject3 = (MessageObject) obj;
                MessageObject messageObject4 = (MessageObject) obj2;
                int compare2 = Integer.compare(messageObject3.messageOwner.date, messageObject4.messageOwner.date);
                return compare2 == 0 ? Integer.compare(messageObject3.getId(), messageObject4.getId()) : compare2;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return Integer.compare(((mm4) obj).i, ((mm4) obj2).i);
            case 20:
                return PasscodeView.compareRemovalIndices((Integer) obj, (Integer) obj2);
            case 21:
                return PhotoViewer.comparePhotoIds((MessageObject) obj, (MessageObject) obj2);
            case 22:
                return ProfileGiftsView.compareBubbleDepth((ProfileGiftsView.Gift) obj, (ProfileGiftsView.Gift) obj2);
            case 23:
                return ProxyRotationController.compareProxyPing((SharedConfig.ProxyInfo) obj, (SharedConfig.ProxyInfo) obj2);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return QuickRepliesController.compareReplyOrder((QuickRepliesController.QuickReply) obj, (QuickRepliesController.QuickReply) obj2);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return ReactionsLayoutInBubble.compareUsers((TLObject) obj, (TLObject) obj2);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return RecyclerListView.SectionsDrawer.compareSectionStart((RecyclerListView.SectionsDrawer.Section) obj, (RecyclerListView.SectionsDrawer.Section) obj2);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                opex_lambda$quotesFor$0 = RichMessageLayout.opex_lambda$quotesFor$0((RichMessageLayout.QuoteBackground) obj, (RichMessageLayout.QuoteBackground) obj2);
                return opex_lambda$quotesFor$0;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                opex_lambda$updatePinnedOrder$4 = SavedMessagesController.opex_lambda$updatePinnedOrder$4((SavedMessagesController.SavedDialog) obj, (SavedMessagesController.SavedDialog) obj2);
                return opex_lambda$updatePinnedOrder$4;
            default:
                opex_lambda$updatePinnedOrder$5 = SavedMessagesController.opex_lambda$updatePinnedOrder$5((SavedMessagesController.SavedDialog) obj, (SavedMessagesController.SavedDialog) obj2);
                return opex_lambda$updatePinnedOrder$5;
        }
    }
}
