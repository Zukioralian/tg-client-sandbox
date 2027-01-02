package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.view.View;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelCreateActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.PremiumPreviewBottomSheet;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.GroupCreateFinalActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.iv.ChatAttachAlertRichLayout;
import org.telegram.ui.iv.RichEditor;
import org.telegram.ui.web.BotWebViewContainer;

public final /* synthetic */ class b8 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((AlertDialog) obj).opex_lambda$showCancelAlert$13(dialogInterface);
                break;
            case 1:
                BotWebViewContainer.k((Runnable[]) obj, dialogInterface);
                break;
            case 2:
                ((ChannelCreateActivity) obj).opex_lambda$createView$7(dialogInterface);
                break;
            case 3:
                ChatActivity.opex_lambda$openClickableLink$437((ChatMessageCell) obj, dialogInterface);
                break;
            case 4:
                ChatAttachAlert.j1((ChatAttachAlert) obj, dialogInterface);
                break;
            case 5:
                ChatAttachAlertGramLayout.l((ChatAttachAlertGramLayout) obj, dialogInterface);
                break;
            case 6:
                ChatAttachAlertPollLayout.y((ChatAttachAlertPollLayout) obj, dialogInterface);
                break;
            case 7:
                ChatAttachAlertRichLayout.B((ChatAttachAlertRichLayout) obj, dialogInterface);
                break;
            case 8:
                ((ChatEditActivity) obj).opex_lambda$openSetPhotoAlert$56(dialogInterface);
                break;
            case 9:
                ((yp0) obj).e();
                break;
            case 10:
                ((ExternalActionActivity) obj).opex_lambda$handleIntent$4(dialogInterface);
                break;
            case 11:
                FragmentContextView.c((FragmentContextView) obj, dialogInterface);
                break;
            case 12:
                GiftSheet.y0((GiftSheet) obj, dialogInterface);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ((GroupCreateFinalActivity) obj).opex_lambda$createView$3(dialogInterface);
                break;
            case 14:
                LimitReachedBottomSheet.D0((LimitReachedBottomSheet) obj, dialogInterface);
                break;
            case 15:
                ((LoginActivity.LoginActivityRegisterView) obj).opex_lambda$new$6(dialogInterface);
                break;
            case 16:
                MemberRequestsDelegate.e((MemberRequestsDelegate) obj, dialogInterface);
                break;
            case 17:
                y84 y84Var = (y84) obj;
                y84Var.r0(0, (View) null);
                y84Var.n0();
                break;
            case 18:
                ((BottomSheet) obj).dismiss();
                break;
            case 19:
                ((PhotoViewer) obj).opex_lambda$showAlertDialog$108(dialogInterface);
                break;
            case 20:
                PremiumPreviewBottomSheet.o0((PremiumPreviewBottomSheet) obj, dialogInterface);
                break;
            case 21:
                ((PrivacyControlActivity) obj).opex_lambda$createView$5(dialogInterface);
                break;
            case 22:
                ((ProfileActivity) obj).opex_lambda$onWriteButtonClick$64(dialogInterface);
                break;
            case 23:
                RichEditor.m((RichEditor) obj, dialogInterface);
                break;
            case 24:
                ((SelectAnimatedEmojiDialog) obj).opex_lambda$onRecentLongClick$6(dialogInterface);
                break;
            case 25:
                ((ShareActivity) obj).opex_lambda$onCreate$0(dialogInterface);
                break;
            case 26:
                StickersAlert.h1((StickersAlert) obj, dialogInterface);
                break;
            case 27:
                StoryViewer.k((StoryViewer) obj, dialogInterface);
                break;
            case 28:
                ((ThemeActivity) obj).opex_lambda$didReceivedNotification$1(dialogInterface);
                break;
            default:
                ((TwoStepVerificationActivity) obj).opex_lambda$resetPassword$11(dialogInterface);
                break;
        }
    }
}
