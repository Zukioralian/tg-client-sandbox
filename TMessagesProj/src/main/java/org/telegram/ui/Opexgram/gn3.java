package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.ringtone.RingtoneDataStore;
import org.telegram.messenger.ringtone.RingtoneUploader;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.Components.ReactedHeaderView;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.RtcLivePlayer;
import org.telegram.ui.Stories.recorder.SelectAudioAlert;
import org.telegram.ui.iv.RichAIComposeSheet;
import org.telegram.ui.iv.RichMediaUploader;

public final /* synthetic */ class gn3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gn3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 13;
        Object obj = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.runOnUIThread(new mc3((hn3) obj, tLObject, tL_error, (byte) 10));
                break;
            case 1:
                MessagePrivateSeenView.d(tLObject, tL_error, (MessagePrivateSeenView) obj);
                break;
            case 2:
                MessagesController.u1((ConnectionsManager) obj, tLObject, tL_error);
                break;
            case 3:
                MessagesController.z4((MessagesController.IsInChatCheckedCallback) obj, tLObject, tL_error);
                break;
            case 4:
                MessagesController.SavedMusicIds.b((MessagesController.SavedMusicIds) obj, tLObject, tL_error);
                break;
            case 5:
                MessagesController.SavedMusicList.b((MessagesController.SavedMusicList) obj, tLObject, tL_error);
                break;
            case 6:
                ((NotificationsSettingsActivity) obj).opex_lambda$createView$5(tLObject, tL_error);
                break;
            case 7:
                ((OpeningHoursActivity) obj).opex_lambda$processDone$2(tLObject, tL_error);
                break;
            case 8:
                AndroidUtilities.runOnUIThread(new ra4((hc4) obj, tL_error, (byte) 11));
                break;
            case 9:
                AndroidUtilities.runOnUIThread(new b04(tLObject, (xx3) obj, tL_error));
                break;
            case 10:
                AndroidUtilities.runOnUIThread(new ra4((gd4) obj, tLObject, (byte) 13));
                break;
            case 11:
                od4 od4Var = (od4) obj;
                od4Var.getClass();
                AndroidUtilities.runOnUIThread(new ra4(od4Var, tL_error, (byte) 14));
                break;
            case 12:
                PostsSearchContainer.m((PostsSearchContainer) obj, tLObject, tL_error);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((PremiumPreviewFragment) obj).opex_lambda$createView$3(tLObject, tL_error);
                break;
            case 14:
                ((PrivacyControlActivity) obj).opex_lambda$didUploadPhoto$1(tLObject, tL_error);
                break;
            case 15:
                ((PrivacySettingsActivity) obj).opex_lambda$loadPasswordSettings$22(tLObject, tL_error);
                break;
            case 16:
                ((ProfileActivity.SearchAdapter) obj).opex_lambda$loadFaqWebPage$152(tLObject, tL_error);
                break;
            case 17:
                AndroidUtilities.runOnUIThread(new y15((n35) obj, tLObject, b2));
                break;
            case 18:
                ((QuickRepliesController) obj).opex_lambda$load$3(tLObject, tL_error);
                break;
            case 19:
                ReactedHeaderView.a((ReactedHeaderView) obj, tLObject, tL_error);
                break;
            case 20:
                ReactedUsersListView.b((ReactedUsersListView) obj, tLObject, tL_error);
                break;
            case 21:
                RichAIComposeSheet.l0((RichAIComposeSheet) obj, tLObject, tL_error);
                break;
            case 22:
                RichMediaUploader.b((RichMediaUploader) obj, tLObject, tL_error);
                break;
            case 23:
                RingtoneDataStore.c((RingtoneDataStore) obj, tLObject, tL_error);
                break;
            case 24:
                RingtoneUploader.a((RingtoneUploader) obj, tLObject, tL_error);
                break;
            case 25:
                RtcLivePlayer.t((RtcLivePlayer) obj, tLObject, tL_error);
                break;
            case 26:
                SelectAudioAlert.l0((SelectAudioAlert) obj, tLObject, tL_error);
                break;
            case 27:
                StarsController.GiftsList.d((StarsController.GiftsList) obj, tLObject, tL_error);
                break;
            case 28:
                StarsReactionsSheet.l0((StarsReactionsSheet) obj, tLObject, tL_error);
                break;
            default:
                ((StickersActivity) obj).opex_lambda$sendReorder$6(tLObject, tL_error);
                break;
        }
    }
}
