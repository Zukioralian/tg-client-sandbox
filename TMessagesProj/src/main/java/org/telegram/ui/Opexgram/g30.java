package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsHints;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.utils.twidget.WidgetMedia;

public final /* synthetic */ class g30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ g30(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                BotWebViewSheet.f(i);
                break;
            case 1:
                ConnectionsManager.opex_lambda$onUpdate$14(i);
                break;
            case 2:
                ConnectionsManager.opex_lambda$onSessionCreated$15(i);
                break;
            case 3:
                ConnectionsManager.opex_lambda$onLogout$17(i);
                break;
            case 4:
                DialogsSearchAdapter.a(i);
                break;
            case 5:
                LaunchActivity.T0(i);
                break;
            case 6:
                MediaController.opex_lambda$loadGalleryPhotosAlbums$55(i);
                break;
            case 7:
                NewsHints.a(i);
                break;
            case 8:
                NotificationRepeat.opex_lambda$onHandleIntent$0(i);
                break;
            case 9:
                NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.botEventsUpdated, new Object[0]);
                break;
            case 10:
                NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.botEventsUpdated, new Object[0]);
                break;
            case 11:
                NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.botEventsUpdated, new Object[0]);
                break;
            case 12:
                uf4.D(g73.e[i]);
                break;
            case 13:
                uf4.B(g73.b[i]);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                uf4.C(g73.c[i]);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                uf4.E(g73.a[i]);
                break;
            case 16:
                uf4.A(g73.d[i]);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                OpusDred.m(i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                OpusDred.k(i);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                OpusDred.e(i);
                break;
            case 20:
                OpusDred.b(i);
                break;
            case 21:
                PushListenerController.a(i);
                break;
            case 22:
                PushListenerController.g(i);
                break;
            case 23:
                SharedConfig.d(i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                SuggestEmojiView.c(i);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                WidgetMedia.e(i);
                break;
            default:
                WidgetMedia.k(i);
                break;
        }
    }
}
