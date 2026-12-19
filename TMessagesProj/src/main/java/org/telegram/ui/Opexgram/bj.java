package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.SurfaceTexture;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.render.TextureViewRenderer;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Gifts.SendGiftSheet;
import org.telegram.ui.Stories.recorder.LiveStreamTextureView;
import org.telegram.ui.web.BotWebViewContainer;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

public final /* synthetic */ class bj implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bj(sr1 sr1Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 6;
        this.d = sr1Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ArticleViewer.e(i2, i, (BotWebViewContainer.MyWebView) obj);
                break;
            case 1:
                ChatNotificationsPopupWrapper.q(i2, i, (ChatNotificationsPopupWrapper.Callback) obj);
                break;
            case 2:
                ChatNotificationsPopupWrapper.b(i2, i, (Utilities.Callback) obj);
                break;
            case 3:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i2, i);
                break;
            case 4:
                DialogsSearchAdapter.m(i2, i, (DialogsSearchAdapter.OnRecentSearchLoaded) obj);
                break;
            case 5:
                xr1 xr1Var = (xr1) obj;
                xr1Var.m.e(24, new iy(i2, i, (byte) 2));
                xr1Var.e1(2, 14, new ew5(i2, i));
                break;
            case 6:
                ((sr1) obj).a.X0(i2, i);
                break;
            case 7:
                LiveStreamTextureView.b((LiveStreamTextureView) obj, i2, i);
                break;
            case 8:
                ((MediaDataController) obj).lambda$processLoadedStickers$106(i2, i);
                break;
            case 9:
                ((NotificationsController) obj).lambda$deleteNotificationChannelGlobal$44(i2, i);
                break;
            case 10:
                ue4 ue4Var = new ue4((we4) obj, i2, (byte) 7);
                if (i2 <= i) {
                    ue4Var.run();
                    break;
                } else {
                    zh4.m(ue4Var);
                    break;
                }
            case 11:
                ((gm4) obj).f(i2, i);
                break;
            case 12:
                PushListenerController.d(i2, i, (String) obj);
                break;
            case 13:
                SendGiftSheet.B0((SendGiftSheet) obj, i2, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                SurfaceTextureHelper.e((SurfaceTextureHelper) obj, i2, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i2, i);
                break;
            case 16:
                TextureViewRenderer.a((TextureViewRenderer) obj, i2, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                VoIPGroupNotification.d((Context) obj, i2, i);
                break;
            default:
                VoIPService.l((VoIPService) obj, i2, i);
                break;
        }
    }

    public /* synthetic */ bj(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ bj(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
