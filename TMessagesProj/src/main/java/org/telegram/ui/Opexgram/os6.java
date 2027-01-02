package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Looper;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.UserConfig;

import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.render.VoIPEglRenderer;
import org.telegram.messenger.voip.render.VoIPGlGenericDrawer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Components.Premium.PremiumFeatureBottomSheet;
import org.telegram.ui.Components.Premium.VideoScreenPreview;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.Components.VideoPlayerCaptions;
import org.telegram.ui.Components.VideoSeekPreviewImage;
import org.telegram.ui.DarkBlueThemeResourcesProvider;
import org.telegram.ui.RevenueSharingAdsInfoBottomSheet;
import org.telegram.ui.Stories.recorder.StoryCaptions;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.VoIPFragment;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

import org.telegram.messenger.Utilities;
public final /* synthetic */ class os6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ os6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                UserConfig.e((UserConfig) this.c, (TLObject) this.b);
                break;
            case 1:
                UserInfoActivity.AdminedChannelsFetcher.b((UserInfoActivity.AdminedChannelsFetcher) this.c, (TLObject) this.b);
                break;
            case 2:
                ((UserSelectorBottomSheet) this.c).opex_lambda$search$0((TLObject) this.b);
                break;
            case 3:
                gs5 gs5Var = (gs5) this.c;
                hx2 hx2Var = (hx2) this.b;
                if (((q1) gs5Var).a instanceof e1) {
                    hx2Var.cancel(false);
                    break;
                }
                break;
            case 4:
                ((VideoAds) this.c).opex_lambda$showPremium$19((PremiumFeatureBottomSheet) this.b);
                break;
            case 5:
                ((VideoAds) this.c).opex_lambda$load$0((TLObject) this.b);
                break;
            case 6:
                ((VideoAds) this.c).opex_lambda$show$16((Utilities.Callback) this.b);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                RevenueSharingAdsInfoBottomSheet.showAlert((Context) this.c, null, false, (DarkBlueThemeResourcesProvider) this.b);
                break;
            case 8:
                VideoCapturerDevice.c((VideoCapturerDevice) this.c, (Point) this.b);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                VideoFileRenderer.a((VideoFileRenderer) this.c, (VideoFrame) this.b);
                break;
            case 10:
                VideoFileRenderer.c((VideoFileRenderer) this.c, (CountDownLatch) this.b);
                break;
            case 11:
                VideoPlayer.t((VideoPlayer) this.c, (hx4) this.b);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((VideoPlayerCaptions) this.c).opex_lambda$setVideo$0((StoryCaptions[]) this.b);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                ((VideoPlayerCaptions) this.c).opex_lambda$start$2((StoryCaptions) this.b);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                nv6 nv6Var = (nv6) this.c;
                bv0 bv0Var = (bv0) this.b;
                ov6 listener = nv6Var.b;
                String str = et6.a;
                ((sr1) listener).a.G.L(bv0Var);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                nv6 nv6Var2 = (nv6) this.c;
                uv6 uv6Var = (uv6) this.b;
                ov6 listener2 = nv6Var2.b;
                String str2 = et6.a;
                xr1 xr1Var = ((sr1) listener2).a;
                xr1Var.k0 = uv6Var;
                xr1Var.m.e(25, new va1(uv6Var));
                break;
            case 16:
                nv6 nv6Var3 = (nv6) this.c;
                Exception exc = (Exception) this.b;
                ov6 listener3 = nv6Var3.b;
                String str3 = et6.a;
                xa1 xa1Var = ((sr1) listener3).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1030, new bw0(K, exc, (byte) 16));
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                nv6 nv6Var4 = (nv6) this.c;
                String str4 = (String) this.b;
                ov6 listener4 = nv6Var4.b;
                String str5 = et6.a;
                xa1 xa1Var2 = ((sr1) listener4).a.s;
                wc K2 = xa1Var2.K();
                xa1Var2.L(K2, 1019, new bw0(K2, str4, (byte) 23));
                break;
            case 18:
                ((VideoScreenPreview) this.c).opex_lambda$setVideo$1((TLRPC.Document) this.b);
                break;
            case 19:
                ((VideoScreenPreview) this.c).opex_lambda$setVideo$0((File) this.b);
                break;
            case 20:
                ((VideoSeekPreviewImage) this.c).opex_lambda$setProgress$1((Bitmap) this.b);
                break;
            case 21:
                VideoSource.d((VideoSource) this.c, (VideoFrame) this.b);
                break;
            case 22:
                VoIPEglRenderer.b((VoIPEglRenderer) this.c, (CountDownLatch) this.b);
                break;
            case 23:
                VoIPEglRenderer.g((VoIPEglRenderer) this.c, (Looper) this.b);
                break;
            case 24:
                VoIPEglRenderer.a((VoIPEglRenderer) this.c, (VoIPGlGenericDrawer.TextureCallback) this.b);
                break;
            case 25:
                VoIPFragment.O((VoIPFragment) this.c, (VoIPService) this.b);
                break;
            case 26:
                VoIPFragment.k((VoIPFragment) this.c, (Animator) this.b);
                break;
            case 27:
                ((VoIPService) this.c).opex_lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                break;
            case 28:
                ((VoIPService) this.c).opex_lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                break;
            default:
                ((VoIPService) this.c).opex_lambda$startConferenceGroupCall$59((rk0) this.b);
                break;
        }
    }
}
