package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FeedReports;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.FileRefController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ArchiveSettingsActivity;
import org.telegram.ui.ChangeNameActivity;
import org.telegram.ui.ChangeUsernameActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.FilterTabsView;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stories.recorder.DualCameraView;

public final /* synthetic */ class ab implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ab(byte b) {
        this.a = b;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                AlertsCreator.L2(tLObject, tL_error);
                break;
            case 1:
                AlertsCreator.b3(tLObject, tL_error);
                break;
            case 2:
                ArchiveSettingsActivity.g(tLObject, tL_error);
                break;
            case 3:
                ChangeNameActivity.h(tLObject, tL_error);
                break;
            case 4:
                ChangeUsernameActivity.p(tLObject, tL_error);
                break;
            case 5:
                if (tL_error != null) {
                    FileLog.e("ChatExport: finishTakeoutSession failed: " + tL_error.text);
                    break;
                }
                break;
            case 6:
                ChatThemeController.i(tLObject, tL_error);
                break;
            case 7:
                ChatUsersActivity.j(tLObject, tL_error);
                break;
            case 8:
                ContactsController.lambda$resetImportedContacts$10(tLObject, tL_error);
                break;
            case 9:
                DownloadController.lambda$savePresetToServer$3(tLObject, tL_error);
                break;
            case 10:
                DualCameraView.g0(tLObject, tL_error);
                break;
            case 11:
                FeedReports.Reads.lambda$flush$0(tLObject, tL_error);
                break;
            case 12:
                FileRefController.lambda$onUpdateObjectReference$41(tLObject, tL_error);
                break;
            case 13:
                FileRefController.lambda$onUpdateObjectReference$38(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                FileRefController.lambda$onUpdateObjectReference$39(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                FileRefController.lambda$onUpdateObjectReference$40(tLObject, tL_error);
                break;
            case 16:
                FilterTabsView.d(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                LoginActivity.LoginActivitySmsView.G(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                MediaDataController.lambda$markFeaturedStickersByIdAsRead$66(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                MediaDataController.lambda$removePeer$154(tLObject, tL_error);
                break;
            case 20:
                MediaDataController.lambda$removeInline$152(tLObject, tL_error);
                break;
            case 21:
                MediaDataController.lambda$removeWebapp$153(tLObject, tL_error);
                break;
            case 22:
                MediaDataController.lambda$saveDraft$190(tLObject, tL_error);
                break;
            case 23:
                MediaDataController.lambda$markFeaturedStickersAsRead$65(tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                MessagesController.lambda$unregistedPush$337(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                MessagesController.lambda$completeReadTask$251(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                MessagesController.lambda$completeReadTask$253(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                MessagesController.lambda$markMessageContentAsRead$245(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                MessagesController.lambda$saveTheme$127(tLObject, tL_error);
                break;
            default:
                MessagesController.lambda$markReactionsAsRead$460(tLObject, tL_error);
                break;
        }
    }
}
