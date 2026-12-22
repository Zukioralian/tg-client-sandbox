package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VoIPPendingCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.messenger.voip.broadcast.RtmpStreamVideoSinks;
import org.telegram.messenger.voip.render.VoIPEglRenderer;
import org.telegram.ui.Components.Paint.UndoStore;
import org.telegram.ui.Components.Premium.VideoScreenPreview;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.UnsupportedBlockDrawable;
import org.telegram.ui.Components.VideoEditTextureView;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.Components.VideoPlayerSeekBar;
import org.telegram.ui.Components.voip.VoIPNotificationsLayout;
import org.telegram.ui.Components.voip.VoIPStatusTextView;
import org.telegram.ui.Components.voip.VoIPTimerView;
import org.telegram.ui.Components.voip.VoIpBitmapTextView;
import org.telegram.ui.Stories.ViewsForPeerStoriesRequester;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.WalletSecretPhraseFragment;
import org.telegram.ui.Wallet.WalletTestPhraseFragment;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.web.WebActionBar;
import org.telegram.ui.web.WebBrowserSettings;
import org.telegram.utils.proxy.WebProxyTransport;
import org.telegram.utils.proxy.b;
import org.telegram.utils.twidget.WidgetBootRunner;
import org.telegram.utils.twidget.WidgetSandboxSession;
import org.telegram.utils.wallpaper.WallpaperFiles;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoFileRenderer;

public final /* synthetic */ class gr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gr6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                UndoStore.a((UndoStore) obj);
                break;
            case 1:
                UndoView.e((UndoView) obj);
                break;
            case 2:
                ((UnsupportedBlockDrawable) obj).invalidateSelf();
                break;
            case 3:
                VideoEditTextureView.a((VideoEditTextureView) obj);
                break;
            case 4:
                ((VideoFileRenderer) obj).lambda$release$3();
                break;
            case 5:
                ((zu6) obj).c();
                break;
            case 6:
                VideoFramesRewinder.b((VideoFramesRewinder) obj);
                break;
            case 7:
                VideoPlayer.B((VideoPlayer) obj);
                break;
            case 8:
                VideoPlayerSeekBar.a((VideoPlayerSeekBar) obj);
                break;
            case 9:
                VideoScreenPreview.b((VideoScreenPreview) obj);
                break;
            case 10:
                ((ViewsForPeerStoriesRequester) obj).lambda$new$0();
                break;
            case 11:
                ((VoIPEglRenderer) obj).renderFrameOnRenderThread();
                break;
            case 12:
                ((VoIPFeedbackActivity) obj).finish();
                break;
            case 13:
                VoIPNotificationsLayout.a((VoIPNotificationsLayout) obj);
                break;
            case 14:
                VoIPPendingCall.a((VoIPPendingCall) obj);
                break;
            case 15:
                ((VoIPPermissionActivity) obj).finish();
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((RtmpStreamVideoSinks) obj).release();
                break;
            case 17:
                VoIPService.c0((VoipAudioManager) obj);
                break;
            case 18:
                ((VoIPStatusTextView) obj).lambda$setText$0();
                break;
            case 19:
                ((VoIPTimerView) obj).lambda$new$0();
                break;
            case 20:
                ((VoIpBitmapTextView) obj).lambda$onLayout$0();
                break;
            case 21:
                ((WalletEngine2) obj).lambda$close$56();
                break;
            case 22:
                ((WalletSecretPhraseFragment) obj).lambda$onContinuePressed$2();
                break;
            case 23:
                ((WalletTestPhraseFragment) obj).updateContinueButton();
                break;
            case 24:
                WallpaperFiles.a((SharedPreferences) obj);
                break;
            case 25:
                WallpapersListActivity.k((WallpapersListActivity) obj);
                break;
            case 26:
                ((WebActionBar.ForwardDrawable) obj).invalidateSelf();
                break;
            case 27:
                WebBrowserSettings.p((WebBrowserSettings) obj);
                break;
            case 28:
                b bVar = (b) ((WebProxyTransport.ReadyCallback) obj);
                bVar.a.lambda$processNext$2(bVar.b);
                break;
            default:
                WidgetBootRunner.lambda$run$1((WidgetSandboxSession[]) obj);
                break;
        }
    }
}
