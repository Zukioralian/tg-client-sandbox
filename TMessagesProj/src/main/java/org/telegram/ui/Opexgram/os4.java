package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.AnimatedFileDrawable;
import org.telegram.ui.Components.Paint.Views.MaskPaintView;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Components.PostRunnableHolder;
import org.telegram.ui.Components.PostsSearchContainer;
import org.telegram.ui.Components.ProfileActionsView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PeerColorActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.DarkThemeResourceProvider;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.recorder.HintView2;
import org.telegram.ui.Stories.recorder.PreviewView;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.utils.pip.PipTextureView;

/* loaded from: classes3.dex */
public final /* synthetic */ class os4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ os4(Object obj, Object obj2, byte b) {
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
                PasskeysController.opex_lambda$create$2((Utilities.Callback2) obj2, (Throwable) obj);
                break;
            case 1:
                ((PassportActivity) obj2).opex_lambda$processSelectedFiles$71((MrzRecognizer.Result) obj);
                break;
            case 2:
                ((PassportActivity) obj2).opex_lambda$loadPasswordInfo$3((TLObject) obj);
                break;
            case 3:
                ((PassportActivity) obj2).opex_lambda$createRequestInterface$14((TLRPC.TL_error) obj);
                break;
            case 4:
                ((PaymentFormActivity) obj2).opex_lambda$createView$21((View) obj);
                break;
            case 5:
                ((PaymentFormActivity) obj2).opex_lambda$sendSavePassword$41((TLRPC.TL_error) obj);
                break;
            case 6:
                ((PaymentFormActivity) obj2).opex_lambda$sendForm$53((TLRPC.TL_payments_validatedRequestedInfo) obj);
                break;
            case 7:
                ((PaymentFormActivity) obj2).opex_lambda$sendData$60((TLRPC.Message[]) obj);
                break;
            case 8:
                ((PeerColorActivity) obj2).opex_lambda$apply$11((ArrayList) obj);
                break;
            case 9:
                ((PeerStoriesView) obj2).opex_lambda$showPaidMessageHint$29((HintView2) obj);
                break;
            case 10:
                ((PeerStoriesView) obj2).opex_lambda$openRepostStory$38((Activity) obj);
                break;
            case 11:
                ((PhotoView) obj2).opex_lambda$segmentImage$2((Bitmap) obj);
                break;
            case 12:
                ((PhotoViewer) obj2).opex_lambda$openAdsMenu$169((DarkThemeResourceProvider) obj);
                break;
            case 13:
                ((PhotoViewer) obj2).opex_lambda$showShareAlert$93((ShareAlert) obj);
                break;
            case 14:
                ((org.telegram.messenger.Utilities.Callback) obj2).run((Bitmap) obj);
                break;
            case 15:
                ((PhotoViewer) obj2).opex_lambda$closePhoto$149((MaskPaintView) obj);
                break;
            case 16:
                PhotoViewer.opex_lambda$switchToPip$97((AnimatedFileDrawable) obj2, (Bitmap) obj);
                break;
            case 17:
                ((PipTextureView) obj2).opex_lambda$onSurfaceTextureDestroyed$0((SurfaceTexture) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((PollItemMenu) obj2).opex_lambda$setCell$6((String) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((PollItemMenu) obj2).opex_lambda$setCell$7((TLRPC.PollAnswer) obj);
                break;
            case 20:
                ((PollItemMenu) obj2).opex_lambda$setCell$8((byte[]) obj);
                break;
            case 21:
                ((PostRunnableHolder) obj2).opex_lambda$post$0((Runnable) obj);
                break;
            case 22:
                ((PostsSearchContainer) obj2).opex_lambda$loadFlood$5((TLObject) obj);
                break;
            case 23:
                ((PreviewView) obj2).opex_lambda$setupImage$5((StoryEntry) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((PrivacyControlActivity) obj2).opex_lambda$didUploadPhoto$0((TLObject) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((PrivacyControlActivity) obj2).opex_lambda$applyCurrentPrivacySettings$13((boolean[]) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((PrivacySettingsActivity) obj2).opex_lambda$loadPasswordSettings$21((TL_account.Password) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((PrivacySettingsActivity) obj2).opex_lambda$createView$11((TextCheckCell) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((ProfileActionsView) obj2).opex_lambda$applyVisibleActions$1((ArrayList) obj);
                break;
            default:
                ((ProfileActivity) obj2).opex_lambda$onMemberClick$71((TLRPC.ChatParticipant) obj);
                break;
        }
    }
}
