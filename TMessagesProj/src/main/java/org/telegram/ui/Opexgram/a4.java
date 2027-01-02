package org.telegram.ui.Opexgram;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter.NotificationCenterDelegate;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.AccountFrozenAlert;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.BusinessLinksController;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.HashtagsSearchAdapter;
import org.telegram.ui.Components.Paint.Brush;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.Reactions.ChatCustomReactionsEditActivity;
import org.telegram.ui.Components.emojiview.FoundEmojiPacksRecyclerView;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.bots.BotShareSheet;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class a4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a4(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AccountFrozenAlert.a(i, (Context) obj2, (BottomSheet[]) obj);
                break;
            case 1:
                AlertsCreator.opex_lambda$createScheduleDatePickerDialog$134((int[]) obj2, i, (Runnable) obj);
                break;
            case 2:
                ArticleViewer.i((ArticleViewer) obj2, (String) obj, i);
                break;
            case 3:
                ArticleViewer.p(i, (TLGen_messages_ChatInviteJoinResult_chatInviteJoinResultWebView) obj2, (TLGen_Chat) obj);
                break;
            case 4:
                ArticleViewer.s0((ArticleViewer) obj2, i, (Browser.Progress) obj);
                break;
            case 5:
                BotShareSheet.opex_lambda$loadWebPagePreview$8((int[]) obj2, i, (NotificationCenter.NotificationCenterDelegate[]) obj);
                break;
            case 6:
                BusinessLinksController.l((BusinessLinksController) obj2, i, (TLGen_BusinessChatLink) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                CallLogActivity.I((String) obj2, i, (BottomSheet[]) obj);
                break;
            case 8:
                ((CameraView) obj2).opex_lambda$createCamera$11(i, (SurfaceTexture) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((CameraView) obj2).opex_lambda$createCamera$10((CameraView.CameraGLThread) obj, i);
                break;
            case 10:
                ChatActivity.z8((ChatActivity) obj2, i, (EditTextBoldCursor) obj);
                break;
            case 11:
                ChatAttachAlertBotWebViewLayout.i((ChatAttachAlertBotWebViewLayout) obj2, (TLObject) obj, i);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ChatAttachAlertGramLayout.u((ChatAttachAlertGramLayout) obj2, i, (Theme.ResourcesProvider) obj);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((ChatAttachAlertPollLayout) obj2).opex_lambda$new$0(i, (View) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((ChatCustomReactionsEditActivity) obj2).opex_lambda$initSelectAnimatedEmojiDialog$10((AnimatedEmojiSpan) obj, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                DialogsSearchAdapter.J((DialogsSearchAdapter) obj2, i, (String) obj);
                break;
            case 16:
                DownloadController.f((DownloadController) obj2, (MessageObject) obj, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                FfmpegAudioWaveformLoader.b((FfmpegAudioWaveformLoader) obj2, (String) obj, i);
                break;
            case 18:
                FfmpegAudioWaveformLoader.c((FfmpegAudioWaveformLoader) obj2, (short[]) obj, i);
                break;
            case 19:
                FileLoader.c((FileLoader) obj2, (String) obj, i);
                break;
            case 20:
                FolderBottomSheet.opex_lambda$showForDeletion$2(i, (BaseFragment) obj2, (Utilities.Callback) obj);
                break;
            case 21:
                ((FoundEmojiPacksRecyclerView) obj2).opex_lambda$scrollOnSelect$1((View) obj, i);
                break;
            case 22:
                GroupCallActivity.n1((GroupCallActivity) obj2, (AlertDialog[]) obj, i);
                break;
            case 23:
                ((HashtagsSearchAdapter) obj2).opex_lambda$search$3(i, (String) obj);
                break;
            case 24:
                ImageLoader.l((ImageLoader) obj2, (ImageReceiver) obj, i);
                break;
            case 25:
                ((LPhotoPaintView) obj2).opex_lambda$onAddButtonPressed$35((Brush.Shape) obj, i);
                break;
            case 26:
                LaunchActivity.i0(i, (int[]) obj2, (ct2) obj);
                break;
            case 27:
                lx2 lx2Var = (lx2) obj;
                Iterator it = ((CopyOnWriteArraySet) obj2).iterator();
                while (it.hasNext()) {
                    nx2 nx2Var = (nx2) it.next();
                    if (!nx2Var.d) {
                        if (i != -1) {
                            nx2Var.b.b(i);
                        }
                        nx2Var.c = true;
                        lx2Var.invoke(nx2Var.a);
                    }
                }
                break;
            case 28:
                LocationController.l((LocationController) obj2, i, (LocationController.SharingLocationInfo) obj);
                break;
            default:
                MediaDataController.Q0((MediaDataController) obj2, i, (TLRPC.Document) obj);
                break;
        }
    }

    public /* synthetic */ a4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ a4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
