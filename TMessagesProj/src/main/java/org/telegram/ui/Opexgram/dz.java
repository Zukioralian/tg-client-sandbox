package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.Gifts.ResaleGiftsFragment;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.NewsTranslator;
import org.telegram.ui.Stories.StoriesStorage;
import org.telegram.ui.Stories.recorder.StoryRecorder;

public final /* synthetic */ class dz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;

    public /* synthetic */ dz(Utilities.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Utilities.Callback callback = this.b;
        switch (b) {
            case 0:
                BoostRepository.C(callback);
                break;
            case 1:
                BoostRepository.t(callback);
                break;
            case 2:
                BoostRepository.R(callback);
                break;
            case 3:
                BoostRepository.V(callback);
                break;
            case 4:
                BoostRepository.h(callback);
                break;
            case 5:
                BoostRepository.S(callback);
                break;
            case 6:
                BoostRepository.u(callback);
                break;
            case 7:
                BoostRepository.s(callback);
                break;
            case 8:
                CacheControlActivity.z(callback);
                break;
            case 9:
                ChatActivity.F7(callback);
                break;
            case 10:
                AndroidUtilities.runOnUIThread(new dz(callback, (byte) 11));
                break;
            case 11:
                callback.run("CANCELLED");
                break;
            case 12:
                MediaDataController.lambda$loadStickers$98(callback);
                break;
            case 13:
                MediaDataController.lambda$loadStickers$99(callback);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                MediaDataController.lambda$loadStickers$94(callback);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                MediaDataController.lambda$loadStickers$95(callback);
                break;
            case 16:
                MediaDataController.lambda$loadStickers$96(callback);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                MediaDataController.lambda$loadBotInfo$200(callback);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                callback.run(null);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                MessagesController.lambda$addUserToChat$316(callback);
                break;
            case 20:
                MessagesController.lambda$addUserToChat$320(callback);
                break;
            case 21:
                callback.run(null);
                break;
            case 22:
                NewsTranslator.b(callback);
                break;
            case 23:
                callback.run("timeout");
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                callback.run((Object) null);
                lb4.n(true);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                callback.run((Object) null);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ResaleGiftsFragment.BalancePill.a(callback);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ShortcutResultReceiver.lambda$onReceive$0(callback);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StoriesStorage.c(callback);
                break;
            default:
                StoryRecorder.Y(callback);
                break;
        }
    }
}
