package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import org.telegram.messenger.AppStartReceiver;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BotGuardHelper;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.utils.BitmapsCache;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAttachAlertPollLayout;
import org.telegram.ui.Components.Reactions.ChatCustomReactionsEditActivity;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.web.BrowserHistory;

public final /* synthetic */ class q7 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ q7(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                break;
            case 1:
                AlertsCreator.x0();
                break;
            case 2:
                AlertsCreator.G0();
                break;
            case 3:
                AnimatedEmojiDrawable.c();
                break;
            case 4:
                AppStartReceiver.lambda$onReceive$0();
                break;
            case 5:
                ApplicationLoader.lambda$postInitApplication$1();
                break;
            case 6:
                ApplicationLoader.lambda$new$3();
                break;
            case 7:
                ApplicationLoader.startPushService();
                break;
            case 8:
                ApplicationLoader.lambda$postInitApplication$0();
                break;
            case 9:
                NotificationCenter.sanitize();
                break;
            case 10:
                ApplicationLoader.lambda$initPushServices$4();
                break;
            case 11:
                jk.j();
                break;
            case 12:
                AudioPlayerAlert.H0();
                break;
            case 13:
                AudioPlayerAlert.M0();
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                BitmapsCache.b();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                BotGuardHelper.lambda$openGuardBotWebApp$1();
                break;
            case 16:
                BotWebViewSheet.R();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                BrowserHistory.a();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                BrowserHistory.b();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                BrowserHistory.c();
                break;
            case 20:
                BulletinFactory.b();
                break;
            case 21:
                SavedMessagesController.openSavedMessages();
                break;
            case 22:
                SavedMessagesController.openSavedMessagesReminders();
                break;
            case 23:
                ChatActivity.H8();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ChatActivity.H4();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ChatActivity.ChatActivityAdapter.a();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ChatActivity.ChatActivityFragmentView.E();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ChatActivity.ThemeDelegate.g();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ChatAttachAlertPollLayout.f();
                break;
            default:
                ChatCustomReactionsEditActivity.j();
                break;
        }
    }
}
