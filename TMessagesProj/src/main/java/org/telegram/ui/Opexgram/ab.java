package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.ChatThemeController;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DownloadController;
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
import org.telegram.ui.Components.FilterTabsView;
import org.telegram.ui.Stories.recorder.DualCameraView;

public final /* synthetic */ class ab implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ab(byte b) {
        this.a = b;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
            case 1:
                // The profile editors update the local model before sending the request.
                return;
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
                ContactsController.opex_lambda$resetImportedContacts$10(tLObject, tL_error);
                break;
            case 9:
                DownloadController.opex_lambda$savePresetToServer$3(tLObject, tL_error);
                break;
            case 10:
                DualCameraView.g0(tLObject, tL_error);
                break;
            case 11:
                // Feed read report completion is intentionally ignored.
                break;
            case 12:
                FileRefController.opex_lambda$onUpdateObjectReference$41(tLObject, tL_error);
                break;
            case 13:
                FileRefController.opex_lambda$onUpdateObjectReference$38(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                FileRefController.opex_lambda$onUpdateObjectReference$39(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                FileRefController.opex_lambda$onUpdateObjectReference$40(tLObject, tL_error);
                break;
            case 16:
                FilterTabsView.d(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                // auth.cancelCode is fire-and-forget; the view already stopped its timers.
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                MediaDataController.o2(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                MediaDataController.opex_lambda$removePeer$154(tLObject, tL_error);
                break;
            case 20:
                MediaDataController.opex_lambda$removeInline$152(tLObject, tL_error);
                break;
            case 21:
                MediaDataController.opex_lambda$removeWebapp$153(tLObject, tL_error);
                break;
            case 22:
                MediaDataController.opex_lambda$saveDraft$190(tLObject, tL_error);
                break;
            case 23:
                MediaDataController.h2(tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                MessagesController.opex_lambda$unregistedPush$337(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                MessagesController.opex_lambda$completeReadTask$251(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                MessagesController.opex_lambda$completeReadTask$253(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                MessagesController.opex_lambda$markMessageContentAsRead$245(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                MessagesController.opex_lambda$saveTheme$127(tLObject, tL_error);
                break;
            default:
                MessagesController.opex_lambda$markReactionsAsRead$460(tLObject, tL_error);
                break;
        }
    }
}
