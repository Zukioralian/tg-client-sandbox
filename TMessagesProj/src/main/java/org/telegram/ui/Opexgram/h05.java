package org.telegram.ui.Opexgram;
import android.media.AudioManager;
import android.view.View;
import java.io.IOException;
import org.telegram.messenger.RichMessageLayout;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.broadcast.RtmpStreamPlayer;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.RichWidgetBlock;
import org.telegram.ui.Components.SearchDownloadsContainer;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.SizeNotifierFrameLayoutPhoto;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.StarGiftPreviewSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.SelectPeerView;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.Wallet.WalletSendSelectSender;
import org.telegram.utils.twidget.WidgetSandboxSession;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoSource;

public final /* synthetic */ class h05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h05(k95 k95Var, IOException iOException, boolean z) {
        this.a = (byte) 11;
        this.c = k95Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                PremiumPreviewFragment.s((BaseFragment) obj, z);
                break;
            case 1:
                ProfileActivity.H1((ProfileActivity) obj, z);
                break;
            case 2:
                RichMessageLayout.RichBlock.a((RichMessageLayout.RichBlock) obj, z);
                break;
            case 3:
                ((RichWidgetBlock) obj).lambda$run$0(z);
                break;
            case 4:
                RtmpStreamPlayer.a((RtmpStreamPlayer) obj, z);
                break;
            case 5:
                SearchDownloadsContainer.e((SearchDownloadsContainer) obj, z);
                break;
            case 6:
                ((SelectPeerView) obj).lambda$setShowing$0(z);
                break;
            case 7:
                SizeNotifierFrameLayout.a((SizeNotifierFrameLayout) obj, z);
                break;
            case 8:
                SizeNotifierFrameLayoutPhoto.C((SizeNotifierFrameLayoutPhoto) obj, z);
                break;
            case 9:
                ((StarGiftPreviewSheet) obj).lambda$updateTranslationHeader$10(z);
                break;
            case 10:
                ((StarGiftSheet) obj).lambda$toggleWear$26(z);
                break;
            case 11:
                j53 j53Var = ((e66) ((k95) obj).b).e;
                j53Var.getClass();
                hf2 hf2Var = (hf2) j53Var.b;
                wy8.p(hf2Var.k);
                if (z && hf2Var.m == null) {
                    hf2Var.f();
                    break;
                }
                break;
            case 12:
                TodoItemMenu.d((TodoItemMenu) obj, z);
                break;
            case 13:
                UniversalAdapter.b((UniversalAdapter) obj, z);
                break;
            case 14:
                UserConfig.b((UserConfig) obj, z);
                break;
            case 15:
                ((VideoCapturerDevice) obj).lambda$new$0(z);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((VideoSource) obj).lambda$setIsScreencast$1(z);
                break;
            case 17:
                VoIPService.o((VoIPService) obj, z);
                break;
            case 18:
                VoipAudioManager.e((AudioManager) obj, z);
                break;
            case 19:
                WalletSendSelectSender.lambda$animateRecipientButton$11((View) obj, z);
                break;
            default:
                ((WidgetSandboxSession) obj).lambda$engineGone$14(z);
                break;
        }
    }

    public /* synthetic */ h05(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
