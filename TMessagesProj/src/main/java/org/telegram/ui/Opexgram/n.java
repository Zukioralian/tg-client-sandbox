package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileUploadOperation;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.broadcast.BroadcastListenerSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.EmojiTabsStrip;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.HashtagActivity;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.FilterChatlistActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.Stories.recorder.LivePlayerView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.community.CommunityUtils;

public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((AIEditorAlert) obj).opex_lambda$setButtonLoading$15(z2);
                break;
            case 1:
                ActionBarMenuItem.n((ActionBarMenuItem) obj, z2);
                break;
            case 2:
                ((MessagesStorage.BooleanCallback) obj).run(z2);
                break;
            case 3:
                sr1 sr1Var = (sr1) ((po) obj).b;
                String str = et6.a;
                xr1 xr1Var = sr1Var.a;
                if (xr1Var.d0 != z2) {
                    xr1Var.d0 = z2;
                    xr1Var.m.e(23, new nr1((byte) 1, z2));
                    break;
                }
                break;
            case 4:
                BotPreviewsEditContainer.BotPreviewsEditLangContainer.d((BotPreviewsEditContainer.BotPreviewsEditLangContainer) obj, z2);
                break;
            case 5:
                BotWebViewSheet.V((BotWebViewSheet) obj, z2);
                break;
            case 6:
                BroadcastListenerSession.c((BroadcastListenerSession) obj, z2);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((CameraController) obj).opex_lambda$recordVideo$11(z2);
                break;
            case 8:
                ChannelMonetizationLayout.R((Context) obj, z2);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ChatEditActivity.K((ChatEditActivity) obj, z2);
                break;
            case 10:
                ((ChatThemeBottomSheet) obj).opex_lambda$setupLightDarkTheme$12(z2);
                break;
            case 11:
                CommunityUtils.PendingRequests.g((CommunityUtils.PendingRequests) obj, z2);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ConnectionsManager.h((ConnectionsManager) obj, z2);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                DialogsActivity.y1((DialogsActivity) obj, z2);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((EmojiTabsStrip) obj).opex_lambda$showGifts$0(z2);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                FileLoader.e((FileLoader) obj, z2);
                break;
            case 16:
                FileUploadOperation.b((FileUploadOperation) obj, z2);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                FilterChatlistActivity.e((FilterChatlistActivity) obj, z2);
                break;
            case 18:
                ((FolderBottomSheet) obj).opex_lambda$updateHeaderCell$20(z2);
                break;
            case 19:
                ((HashtagActivity) obj).opex_lambda$updateStoriesVisible$2(z2);
                break;
            case 20:
                LivePlayerView.b((LivePlayerView) obj, z2);
                break;
            case 21:
                LocationActivity.O((LocationActivity) obj, z2);
                break;
            case 22:
                LocationController.z((LocationController) obj, z2);
                break;
            case 23:
                LoginActivity.r((LoginActivity) obj, z2);
                break;
            case 24:
                MemberRequestsDelegate.f((MemberRequestsDelegate) obj, z2);
                break;
            case 25:
                WeakReference weakReference = (WeakReference) obj;
                wx8.a = null;
                BaseFragment baseFragment = (BaseFragment) weakReference.get();
                if (baseFragment != null) {
                    boolean z3 = false;
                    if (baseFragment.getContext() != null && baseFragment.getParentLayout() != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("folderId", 1);
                        z = baseFragment.presentFragment(new DialogsActivity(bundle));
                        if (z && z2) {
                            n nVar = new n((byte) 25, weakReference, z3);
                            wx8.a = nVar;
                            AndroidUtilities.runOnUIThread(nVar, 200L);
                            break;
                        }
                    }
                    z = false;
                    if (z) {
                    }
                }
                break;
            case 26:
                ((jn4) obj).run(Boolean.valueOf(z2));
                break;
            case 27:
                ((PaintView) obj).opex_lambda$updateTextDim$67(z2);
                break;
            case 28:
                PhotoViewer.s0((PhotoViewer) obj, z2);
                break;
            default:
                PollItemMenu.o((PollItemMenu) obj, z2);
                break;
        }
    }
}
