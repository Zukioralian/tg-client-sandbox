package org.telegram.ui.Opexgram;
import android.util.Pair;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Comparator;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.utils.tlutils.TlUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Adapters.SearchAdapterHelper;
import org.telegram.ui.Components.SeekBar;
import org.telegram.ui.Components.SeekBarView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.VideoPlayerSeekBar;
import org.telegram.ui.SettingsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.WearAuthSheet;

public final /* synthetic */ class oj5 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oj5(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$updateAllDialogs$0;
        int lambda$resendMessages$13;
        int lambda$checkSecretHoles$16;
        int lambda$sortTopics$9;
        switch (this.a) {
            case 0:
                lambda$updateAllDialogs$0 = SavedMessagesController.lambda$updateAllDialogs$0((SavedMessagesController.SavedDialog) obj, (SavedMessagesController.SavedDialog) obj2);
                return lambda$updateAllDialogs$0;
            case 1:
                return SearchAdapterHelper.e((SearchAdapterHelper.HashtagObject) obj, (SearchAdapterHelper.HashtagObject) obj2);
            case 2:
                lambda$resendMessages$13 = SecretChatHelper.lambda$resendMessages$13((TLRPC.Message) obj, (TLRPC.Message) obj2);
                return lambda$resendMessages$13;
            case 3:
                lambda$checkSecretHoles$16 = SecretChatHelper.lambda$checkSecretHoles$16((SecretChatHelper.TL_decryptedMessageHolder) obj, (SecretChatHelper.TL_decryptedMessageHolder) obj2);
                return lambda$checkSecretHoles$16;
            case 4:
                return SeekBar.a((Pair) obj, (Pair) obj2);
            case 5:
                return SeekBarView.b((Pair) obj, (Pair) obj2);
            case 6:
                return SettingsActivity.o((Integer) obj, (Integer) obj2);
            case 7:
                return ShareAlert.ShareSearchAdapter.d(obj, obj2);
            case 8:
                return SharedConfig.b((SharedConfig.ProxyInfo) obj, (SharedConfig.ProxyInfo) obj2);
            case 9:
                return SharedMediaLayout.C((SharedMediaLayout.Period) obj, (SharedMediaLayout.Period) obj2);
            case 10:
                return ((fw5) obj).a - ((fw5) obj2).a;
            case 11:
                return Float.compare(((fw5) obj).c, ((fw5) obj2).c);
            case 12:
                return StarsController.GiftsList.g((TL_stars.SavedStarGift) obj, (TL_stars.SavedStarGift) obj2);
            case 13:
                return StarsController.GiftsList.a((TL_stars.SavedStarGift) obj, (TL_stars.SavedStarGift) obj2);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return StarsReactionsSheet.v0((StarsReactionsSheet.SenderData) obj, (StarsReactionsSheet.SenderData) obj2);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return Double.compare(((a56) obj2).b, ((a56) obj).b);
            case 16:
                return StoriesController.StoriesList.o((Long) obj, (Long) obj2);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return Theme.n((Theme.ThemeAccent) obj, (Theme.ThemeAccent) obj2);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return Theme.b((Theme.ThemeInfo) obj, (Theme.ThemeInfo) obj2);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return ThemeActivity.m((Theme.ThemeInfo) obj, (Theme.ThemeInfo) obj2);
            case 20:
                return ThemeEditorView.a((Integer) obj, (Integer) obj2);
            case 21:
                return TlUtils.a((TLRPC.PollAnswer) obj, (TLRPC.PollAnswer) obj2);
            case 22:
                lambda$sortTopics$9 = TopicsController.lambda$sortTopics$9((TLRPC.TL_forumTopic) obj, (TLRPC.TL_forumTopic) obj2);
                return lambda$sortTopics$9;
            case 23:
                return UserInfoActivity.p((Integer) obj, (Integer) obj2);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return VideoPlayerSeekBar.b((Pair) obj, (Pair) obj2);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return WearAuthSheet.e((Integer) obj, (Integer) obj2);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return Integer.compare(((m57) obj).a.b, ((m57) obj2).a.b);
            default:
                return Long.compare(((l57) obj).b, ((l57) obj2).b);
        }
    }
}
