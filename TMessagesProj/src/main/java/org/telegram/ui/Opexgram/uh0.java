package org.telegram.ui.Opexgram;
import org.telegram.ui.ChooseQualityLayout;
import android.app.Dialog;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.CompoundEmoji;
import org.telegram.messenger.ContactsLoadingObserver;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.Cells.ChatMessageUnsupportedCell;
import org.telegram.ui.Cells.CollapseTextCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatUsersActivity;
import org.telegram.ui.ChooseQualityLayout.QualityIcon;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatActivityEnterViewAnimatedIconView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayoutPreview;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Components.ChatReplyContainer;
import org.telegram.ui.Components.ClearHistoryAlert;
import org.telegram.ui.Components.CompatDrawable;
import org.telegram.ui.Components.chat.ChatActivityMessageMetricsView;
import org.telegram.ui.ComposeDrawable;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.Stories.recorder.CollageLayoutView2;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class uh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ActionBarMenuSubItem) obj).performClick();
                break;
            case 1:
                ChatActivity.opex_lambda$createMenu$333((AtomicReference) obj);
                break;
            case 2:
                ((ActionBarPopupWindow) obj).dismiss();
                break;
            case 3:
                ((ChatActivity.ChatScrollCallback) obj).opex_lambda$onEndAnimation$0();
                break;
            case 4:
                ChatActivityEnterView.n((pj0) obj);
                break;
            case 5:
                ((Dialog) obj).dismiss();
                break;
            case 6:
                ChatActivityEnterView.ControlsView.c((ChatActivityEnterView.ControlsView) obj);
                break;
            case 7:
                ChatActivityEnterViewAnimatedIconView.b((ChatActivityEnterViewAnimatedIconView) obj);
                break;
            case 8:
                ChatActivityMessageMetricsView.a((ChatActivityMessageMetricsView) obj);
                break;
            case 9:
                ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer.c((ChatAttachAlertBotWebViewLayout.WebViewSwipeContainer) obj);
                break;
            case 10:
                ChatAttachAlertPhotoLayoutPreview.c((ChatAttachAlertPhotoLayoutPreview) obj);
                break;
            case 11:
                ChatAttachAlertPollLayout.D((ChatAttachAlertPollLayout) obj);
                break;
            case 12:
                ((uo0) ((j53) obj).b).g();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                yp0 yp0Var = (yp0) obj;
                if (!yp0Var.F) {
                    to0 to0Var = yp0Var.v;
                    if (to0Var != null) {
                        yp0Var.h(to0Var);
                        yp0Var.c(yp0Var.v, true);
                    }
                    AndroidUtilities.runOnUIThread(yp0Var.G, 1000L);
                    break;
                }
                break;
            case 14:
                ((ChatMessageUnsupportedCell) obj).opex_lambda$new$0();
                break;
            case 15:
                ChatNotificationsPopupWrapper.i((ChatNotificationsPopupWrapper.Callback) obj);
                break;
            case 16:
                ChatReplyContainer.a((ChatReplyContainer.Layout) obj);
                break;
            case 17:
                ChatUsersActivity.opex_lambda$createMenuForParticipant$11((hs0) obj);
                break;
            case 18:
                ((ChatbotSheet) obj).opex_lambda$new$0();
                break;
            case 19:
                ((ChooseQualityLayout.QualityIcon) obj).invalidateSelf();
                break;
            case 20:
                ((ClearHistoryAlert) obj).dismiss();
                break;
            case 21:
                CollageLayoutView2.g((CollageLayoutView2.Part) obj);
                break;
            case 22:
                ((CollapseTextCell) obj).updateCollapseArrowTranslation();
                break;
            case 23:
                ((CompatDrawable) obj).onAttachedToWindow();
                break;
            case 24:
                ((fy0) obj).invalidateMenu();
                break;
            case 25:
                hy0.b((hy0) obj);
                break;
            case 26:
                ((ComposeDrawable) obj).invalidate();
                break;
            case 27:
                CompoundEmoji.CompoundEmojiDrawable.a((CompoundEmoji.CompoundEmojiDrawable) obj);
                break;
            case 28:
                ((ContactsLoadingObserver) obj).opex_lambda$new$1();
                break;
            default:
                ContentPreviewViewer.opex_lambda$addVoteOptions$0((ActionBarPopupWindow.ActionBarPopupWindowLayout) obj);
                break;
        }
    }
}
