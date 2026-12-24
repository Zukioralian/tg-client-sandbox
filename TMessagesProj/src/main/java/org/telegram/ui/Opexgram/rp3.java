package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationsController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class rp3 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ rp3(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                MessagesController.lambda$installTheme$128(tLObject, tL_error);
                break;
            case 1:
                MessagesController.lambda$installTheme$129(tLObject, tL_error);
                break;
            case 2:
                MessagesController.lambda$deleteParticipantFromChat$331(tLObject, tL_error);
                break;
            case 3:
                MessagesController.lambda$hidePeerSettingsBar$82(tLObject, tL_error);
                break;
            case 4:
                MessagesController.lambda$removeSuggestion$46(tLObject, tL_error);
                break;
            case 5:
                MessagesController.lambda$blockPeer$100(tLObject, tL_error);
                break;
            case 6:
                MessagesController.lambda$hidePromoDialog$146(tLObject, tL_error);
                break;
            case 7:
                MessagesController.lambda$reportSpam$83(tLObject, tL_error);
                break;
            case 8:
                MessagesController.lambda$reportSpam$84(tLObject, tL_error);
                break;
            case 9:
                MessagesController.lambda$reportSpam$85(tLObject, tL_error);
                break;
            case 10:
                MessagesController.lambda$markMentionMessageAsRead$247(tLObject, tL_error);
                break;
            case 11:
                MessagesController.lambda$setContentSettings$528(tLObject, tL_error);
                break;
            case 12:
                MessagesController.lambda$deleteParticipantFromChat$328(tLObject, tL_error);
                break;
            case 13:
                MessagesController.lambda$markPollVotesAsRead$461(tLObject, tL_error);
                break;
            case 14:
                NotificationsController.lambda$updateServerNotificationsSettings$51(tLObject, tL_error);
                break;
            case 15:
                NotificationsController.lambda$updateServerNotificationsSettings$52(tLObject, tL_error);
                break;
            case 16:
                NotificationsController.lambda$updateServerNotificationsSettings$53(tLObject, tL_error);
                break;
            case 17:
                NotificationsSettingsActivity.lambda$createView$7(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                PassportActivity.lambda$new$1(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                PassportActivity.PhoneConfirmationView.lambda$onBackPressed$9(tLObject, tL_error);
                break;
            case 20:
                PaymentFormActivity.lambda$createView$26(tLObject, tL_error);
                break;
            case 21:
                PaymentFormActivity.lambda$sendForm$52(tLObject, tL_error);
                break;
            case 22:
                PremiumPreviewFragment.lambda$sentPremiumBuyCanceled$22(tLObject, tL_error);
                break;
            case 23:
                PremiumPreviewFragment.lambda$sentShowFeaturePreview$23(tLObject, tL_error);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PremiumPreviewFragment.lambda$sentPremiumButtonClick$21(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PremiumPreviewFragment.lambda$sentShowScreenStat$20(tLObject, tL_error);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                PrivacySettingsActivity.lambda$onFragmentDestroy$2(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PrivacySettingsActivity.lambda$onFragmentDestroy$3(tLObject, tL_error);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PrivacySettingsActivity.lambda$createView$16(tLObject, tL_error);
                break;
            default:
                ProfileActivity.lambda$createView$25(tLObject, tL_error);
                break;
        }
    }
}
