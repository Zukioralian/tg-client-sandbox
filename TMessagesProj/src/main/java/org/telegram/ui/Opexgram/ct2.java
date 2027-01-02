package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.ArrayList;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionIntroActivity;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.Loadable;
import org.telegram.ui.Components.LoadingDrawable;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.LiveCaptions;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.LivePlayer;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.ThemePreviewActivity;

public final /* synthetic */ class ct2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ct2(Object obj, Object obj2, byte b) {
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
                LaunchActivity.opex_lambda$handleIntent$23((ActionIntroActivity) obj2, (TLRPC.TL_error) obj);
                break;
            case 1:
                ((LaunchActivity) obj2).opex_lambda$didReceivedNotification$172((Bulletin) obj);
                break;
            case 2:
                ((LaunchActivity) obj2).opex_lambda$handleIntent$19((TLGen_account_Password) obj);
                break;
            case 3:
                ((LaunchActivity) obj2).opex_lambda$showPasscodeActivity$6((Runnable) obj);
                break;
            case 4:
                ((LaunchActivity) obj2).opex_lambda$runLinkRequest$105((ThemePreviewActivity) obj);
                break;
            case 5:
                ((LaunchActivity) obj2).opex_lambda$runLinkRequest$108((Browser.Progress) obj);
                break;
            case 6:
                LaunchActivity.opex_lambda$runLinkRequest$51((Browser.Progress) obj2, (AlertDialog) obj);
                break;
            case 7:
                ((LaunchActivity) obj2).opex_lambda$handleIntent$8((String) obj);
                break;
            case 8:
                LimitReachedBottomSheet.w0((LimitReachedBottomSheet) obj2, (TLObject) obj);
                break;
            case 9:
                LimitReachedBottomSheet.r0((LimitReachedBottomSheet) obj2, (Loadable) obj);
                break;
            case 10:
                ((LinkManager) obj2).opex_lambda$handleSettings$1((TLObject) obj);
                break;
            case 11:
                ((LinkManager) obj2).opex_lambda$handleSettings$0((FiltersSetupActivity) obj);
                break;
            case 12:
                LinkSpanDrawable.ClickableSmallTextView.a((LinkSpanDrawable.ClickableSmallTextView) obj2, (LinkSpanDrawable) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                LinkSpanDrawable.LinkCollector.a((LinkSpanDrawable.LinkCollector) obj2, (LoadingDrawable) obj);
                break;
            case 14:
                LiveCaptions.a((LiveCaptions) obj2, (DictationAsr.Route) obj);
                break;
            case 15:
                LiveCommentsView.z((StoryViewer) obj2, (LiveCommentsView.Message) obj);
                break;
            case 16:
                LiveCommentsView.f((LiveCommentsView) obj2, (LiveCommentsView.LiveCommentView) obj);
                break;
            case 17:
                LiveCommentsView.x((LiveCommentsView) obj2, (LiveCommentsView.Message) obj);
                break;
            case 18:
                LivePlayer.l((LivePlayer) obj2, (ArrayList) obj);
                break;
            case 19:
                ((LocationActivity) obj2).opex_lambda$onCheckGlScreenshot$47((GLSurfaceView) obj);
                break;
            case 20:
                ((LocationActivity) obj2).opex_lambda$createView$4((LocationController.SharingLocationInfo) obj);
                break;
            case 21:
                ((EditText) obj2).removeTextChangedListener((TextWatcher) obj);
                break;
            case 22:
                ((LoginActivity.LoginActivityEmailCodeView) obj2).opex_lambda$animateSuccess$25((Runnable) obj);
                break;
            case 23:
                ((LoginActivity.LoginActivityPasswordView) obj2).opex_lambda$onNextPressed$9((TLGen_auth_Authorization_authorization) obj);
                break;
            case 24:
                ((LoginActivity.LoginActivityPasswordView) obj2).opex_lambda$onNextPressed$12((String) obj);
                break;
            case 25:
                ((LoginActivity.LoginActivityRegisterView) obj2).opex_lambda$onNextPressed$17((TLGen_auth_Authorization_authorization) obj);
                break;
            case 26:
                ((LoginActivity.LoginActivityRegisterView) obj2).opex_lambda$onNextPressed$16((TLRPC.FileLocation) obj);
                break;
            case 27:
                ((LoginActivity.LoginActivityResetWaitView) obj2).opex_lambda$new$0((TLRPC.TL_error) obj);
                break;
            case 28:
                ((LoginActivity.LoginActivitySmsView) obj2).opex_lambda$onNextPressed$27((Activity) obj);
                break;
            default:
                ((LoginActivity.LoginActivitySmsView) obj2).opex_lambda$new$3((TLRPC.TL_error) obj);
                break;
        }
    }
}
