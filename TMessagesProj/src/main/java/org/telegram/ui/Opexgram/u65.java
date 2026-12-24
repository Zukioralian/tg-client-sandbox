package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Components.TermsOfServiceView;
import org.telegram.ui.Components.ViewPagerFixed;
import org.telegram.ui.SessionBottomSheet;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StealthModeAlert;
import org.telegram.ui.Stories.StoriesController;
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
                QuickRepliesController.lambda$reorder$9(tLObject, tL_error);
                break;
            case 1:
                QuickRepliesController.lambda$deleteReplies$13(tLObject, tL_error);
                break;
            case 2:
                QuickRepliesController.lambda$renameReply$11(tLObject, tL_error);
                break;
            case 3:
                SessionBottomSheet.lambda$uploadSessionSettings$0(tLObject, tL_error);
                break;
            case 4:
                SessionsActivity.lambda$createView$1(tLObject, tL_error);
                break;
            case 5:
                StarsController.GiftsList.lambda$sendPinnedOrder$6(tLObject, tL_error);
                break;
            case 6:
                StealthModeAlert.lambda$new$2(tLObject, tL_error);
                break;
            case 7:
                StickersDialogs.lambda$showDeleteForEveryOneDialog$6(tLObject, tL_error);
                break;
            case 8:
                StoriesController.lambda$toggleHidden$6(tLObject, tL_error);
                break;
            case 9:
                StoriesController.lambda$setStoryReaction$22(tLObject, tL_error);
                break;
            case 10:
                StoriesController.StoriesList.lambda$markAsRead$9(tLObject, tL_error);
                break;
            case 11:
                StoriesController.StoriesList.lambda$updatePinned$15(tLObject, tL_error);
                break;
            case 12:
                StoriesController.StoriesList.lambda$updatePinnedOrder$17(tLObject, tL_error);
                break;
            case 13:
                TermsOfServiceView.lambda$accept$7(tLObject, tL_error);
                break;
            case 14:
                TopicsNotifySettingsFragments.lambda$removeException$0(tLObject, tL_error);
                break;
            case 15:
                TwoStepVerificationActivity.lambda$checkSecretValues$28(tLObject, tL_error);
                break;
            case 16:
                TwoStepVerificationSetupActivity.lambda$createView$19(tLObject, tL_error);
                break;
            case 17:
                ViewPagerFixed.TabsView.lambda$setIsEditing$5(tLObject, tL_error);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                VoIPService.lambda$createGroupInstance$71(tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, tL_error);
                break;
        }
    }
}
