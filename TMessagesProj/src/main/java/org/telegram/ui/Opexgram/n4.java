package org.telegram.ui.Opexgram;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.ImageLoader;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.BaseLocationAdapter;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatAttachAlertContactsLayout;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.HashtagsSearchAdapter;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FragmentUsernameBottomSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.GramWalletStreaming;
import org.telegram.ui.bots.BotBiometry;

public final /* synthetic */ class n4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n4(FeedTelemetry.Outbox outbox, int i, Runnable runnable, ArrayList arrayList) {
        this.a = (byte) 21;
        this.c = outbox;
        this.b = i;
        this.e = runnable;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        int i = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((ActionBarLayout) obj3).opex_lambda$animateThemedValues$7(i, (INavigationLayout.ThemeAnimationSettings) obj2, (Runnable) obj);
                break;
            case 1:
                ArticleViewer.opex_lambda$joinChannel$61((ArticleViewer.BlockChannelCell) obj3, i, (TLRPC.TL_error) obj2, (TLMethod_channels_joinChannel) obj);
                break;
            case 2:
                ((ArticleViewer) obj3).opex_lambda$processSearch$48(i, (ArrayList) obj2, (String) obj);
                break;
            case 3:
                ((ArticleViewer.WebpageAdapter) obj3).opex_lambda$new$0(i, (int[]) obj2, (int[]) obj);
                break;
            case 4:
                ((BaseLocationAdapter) obj3).opex_lambda$searchLocations$2(i, (String) obj2, (ArrayList) obj);
                break;
            case 5:
                BoostRepository.J((TLGen_Chat) obj3, i, (List) obj2, (Utilities.Callback) obj);
                break;
            case 6:
                BoostRepository.l((TLGen_Chat) obj3, i, (ArrayList) obj2, (Utilities.Callback) obj);
                break;
            case 7:
                BotBiometry.b(i, (ArrayList) obj3, (HashMap) obj2, (Utilities.Callback) obj);
                break;
            case 8:
                CameraView.d((CameraView) obj3, i, (CameraSession) obj2, (CameraView.CameraGLThread) obj);
                break;
            case 9:
                ((ChatActivity) obj3).opex_lambda$unpinMessage$352((ArrayList) obj2, (ArrayList) obj, i);
                break;
            case 10:
                ((ChatActivity) obj3).opex_lambda$processLoadedDiscussionMessage$421((boolean[]) obj2, i, (ChatActivity) obj);
                break;
            case 11:
                ((ChatActivity) obj3).opex_lambda$onFragmentCreate$13((MessagesStorage) obj2, i, (CountDownLatch) obj);
                break;
            case 12:
                ChatAttachAlertContactsLayout.ShareSearchAdapter.a((ChatAttachAlertContactsLayout.ShareSearchAdapter) obj3, i, (ArrayList) obj2, (ArrayList) obj);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ChatNotificationsPopupWrapper.k((ItemOptions) obj3, (Theme.ResourcesProvider) obj2, i, (sq0) obj);
                break;
            case 14:
                ContactsController.k(i, (ContactsController) obj3, (TLObject) obj, (TLRPC.TL_error) obj2);
                break;
            case 15:
                ContactsController.K((ContactsController) obj3, (ArrayList) obj2, i, (ArrayList) obj);
                break;
            case 16:
                ((ContentPreviewViewer) obj3).opex_lambda$onInterceptTouchEvent$10((RecyclerListView) obj2, i, (Theme.ResourcesProvider) obj);
                break;
            case 17:
                CreateBotAlert.p((int[]) obj3, (Runnable[]) obj2, (int[]) obj, i);
                break;
            case 18:
                ((DialogsSearchAdapter) obj3).opex_lambda$onBindViewHolder$34((ArrayList) obj2, i, (GraySectionCell) obj);
                break;
            case 19:
                ((DialogsSearchAdapter) obj3).opex_lambda$searchDialogs$21(i, (TLObject) obj2, (String) obj);
                break;
            case 20:
                DictationLid.k((byte[]) obj3, i, (DictationLid.Result) obj2, (String) obj);
                break;
            case 21:
                FeedTelemetry.Outbox.c((FeedTelemetry.Outbox) obj3, i, (Runnable) obj, (ArrayList) obj2);
                break;
            case 22:
                FolderBottomSheet.u0((BaseFragment) obj3, (TLObject) obj2, i, (Utilities.Callback) obj);
                break;
            case 23:
                FragmentUsernameBottomSheet.opex_lambda$open$0((String) obj3, i, (BottomSheet) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 24:
                GramWalletStreaming.a((GramWalletStreaming) obj3, (com.neovisionaries.ws.client.WebSocket) obj2, i, (String) obj);
                break;
            case 25:
                HashtagsSearchAdapter.g((HashtagsSearchAdapter) obj3, i, (TLObject) obj2, (String) obj);
                break;
            case 26:
                File file = (File) obj;
                ImageLoader.m(i, file, (String) obj2, (ImageLoader) obj3);
                break;
            case 27:
                ((LaunchActivity) obj3).opex_lambda$checkAppUpdate$141((TLGen_help_AppUpdate_appUpdate) obj2, i, (Browser.Progress) obj);
                break;
            case 28:
                ((LaunchActivity) obj3).opex_lambda$runLinkRequest$78(i, (TLGen_Chat) obj2, (DialogsActivity) obj);
                break;
            default:
                LimitReachedBottomSheet.y0((LimitReachedBottomSheet) obj3, (ArrayList) obj2, i, (TLGen_messages_InactiveChats) obj);
                break;
        }
    }

    public /* synthetic */ n4(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ n4(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ n4(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ n4(int i, ArrayList arrayList, HashMap hashMap, Utilities.Callback callback) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = callback;
    }
}
