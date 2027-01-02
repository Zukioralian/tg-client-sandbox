package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Components.TermsOfServiceView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.SessionBottomSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stories.StealthModeAlert;
import org.telegram.ui.TopicsNotifySettingsFragments;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.TwoStepVerificationSetupActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class u65 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ u65(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                QuickRepliesController.opex_lambda$reorder$9(tLObject, tL_error);
                break;
            case 1:
                QuickRepliesController.opex_lambda$deleteReplies$13(tLObject, tL_error);
                break;
            case 2:
                QuickRepliesController.opex_lambda$renameReply$11(tLObject, tL_error);
                break;
            case 3:
                SessionBottomSheet.opex_lambda$uploadSessionSettings$0(tLObject, tL_error);
                break;
            case 4:
                SessionsActivity.opex_lambda$createView$1(tLObject, tL_error);
                break;
            case 6:
                StealthModeAlert.opex_lambda$new$2(tLObject, tL_error);
                break;
            case 7:
                StickersDialogs.opex_lambda$showDeleteForEveryOneDialog$6(tLObject, tL_error);
                break;
            case 5:
            case 8:
            case 9:
            case 10:
            case 17:
                // These requests have no response-side actions in the APK.
                return;
            case 11:
                AndroidUtilities.runOnUIThread(new nc5((byte) 22));
                break;
            case 12:
                AndroidUtilities.runOnUIThread(new nc5((byte) 21));
                break;
            case 13:
                TermsOfServiceView.opex_lambda$accept$7(tLObject, tL_error);
                break;
            case 14:
                TopicsNotifySettingsFragments.opex_lambda$removeException$0(tLObject, tL_error);
                break;
            case 15:
                TwoStepVerificationActivity.opex_lambda$checkSecretValues$28(tLObject, tL_error);
                break;
            case 16:
                TwoStepVerificationSetupActivity.opex_lambda$createView$19(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                VoIPService.opex_lambda$createGroupInstance$71(tLObject, tL_error);
                break;
            default:
                VoIPService.opex_lambda$callFailed$111(tLObject, tL_error);
                break;
        }
    }
}
