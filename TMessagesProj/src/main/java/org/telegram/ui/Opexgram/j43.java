package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Locale;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.NotificationBadge;
import org.telegram.messenger.NotificationsSettingsFacade;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Adapters.MessagesSearchAdapter;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.FragmentSearchField;
import org.telegram.ui.Components.MapGlassSnapshot;
import org.telegram.ui.Components.MarqueeTextView;
import org.telegram.ui.Components.MentionsContainerView;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.Components.MotionPhotoDrawable;
import org.telegram.ui.Components.MuteDrawable;
import org.telegram.ui.Components.Paint.Views.MessageEntityView;
import org.telegram.ui.Gifts.OnchainSellPriceSheet;
import org.telegram.ui.MainTabsLayout;
import org.telegram.ui.MessageEnterTransitionContainer;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.NewsTranslator;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stars.MessageSuggestionOfferSheet;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;

public final /* synthetic */ class j43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e43 e43Var = (e43) obj;
                if (e43Var.getTag() == null) {
                    e43Var.setVisibility(8);
                    return;
                }
                return;
            case 1:
                MainTabsLayout.d((MainTabsLayout) obj);
                return;
            case 2:
                MapGlassSnapshot.c((MapGlassSnapshot) obj);
                return;
            case 3:
                MarqueeTextView.a((MarqueeTextView) obj);
                return;
            case 4:
                ((q73) obj).invalidateSelf();
                return;
            case 5:
                ((Bulletin.UndoButton) obj).undo();
                return;
            case 6:
                MediaDataController.lambda$addRecentGif$27((TLRPC.Document) obj);
                return;
            case 7:
                ((af3) obj).n = -1;
                return;
            case 8:
                MentionsContainerView.b((MentionsContainerView) obj);
                return;
            case 9:
                MessageEnterTransitionContainer.a((MessageEnterTransitionContainer) obj);
                return;
            case 10:
                MessageEntityView.O((MessageEntityView) obj);
                return;
            case 11:
                MessagePrivateSeenView.e((MessagePrivateSeenView) obj);
                return;
            case 12:
                MessageSuggestionOfferSheet.o0((MessageSuggestionOfferSheet) obj);
                return;
            case 13:
                MessagesSearchAdapter.a((MessagesSearchAdapter) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((MotionPhotoDrawable) obj).invalidateSelf();
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                MultipleStoriesSelector.g((MultipleStoriesSelector) obj);
                return;
            case 16:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((MuteDrawable) obj).invalidateSelf();
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                wz3 wz3Var = (wz3) obj;
                fb1 fb1Var = (fb1) wz3Var.a.get();
                if (fb1Var != null) {
                    int h = wz3Var.c.h();
                    gb1 gb1Var = fb1Var.a;
                    synchronized (gb1Var) {
                        int i = gb1Var.n;
                        if (i == 0 || gb1Var.e) {
                            if (i != h || gb1Var.o == null) {
                                gb1Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (gb1Var.o == null) {
                                    Context context = gb1Var.a;
                                    String str = et6.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = qv7.d(networkCountryIso);
                                            gb1Var.o = d;
                                        }
                                    }
                                    d = qv7.d(Locale.getDefault().getCountry());
                                    gb1Var.o = d;
                                }
                                gb1Var.l = gb1Var.c(h);
                                gb1Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                gb1Var.e(gb1Var.g > 0 ? (int) (elapsedRealtime - gb1Var.h) : 0, gb1Var.i, gb1Var.l);
                                gb1Var.h = elapsedRealtime;
                                gb1Var.i = 0L;
                                gb1Var.k = 0L;
                                gb1Var.j = 0L;
                                gw5 gw5Var = gb1Var.f;
                                gw5Var.a.clear();
                                gw5Var.c = -1;
                                gw5Var.d = 0;
                                gw5Var.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((ProfileActivity.Button2) obj).requestLayout();
                return;
            case 20:
                ((FragmentSearchField) obj).jumpDrawablesToCurrentState();
                return;
            case 21:
                NewsHiddenChannelsActivity.f((NewsHiddenChannelsActivity) obj);
                return;
            case 22:
                NewsLinks.a0((gj) obj);
                return;
            case 23:
                NewsTranslator.a((NewsTranslator) obj);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                NotificationBadge.HuaweiHomeBadger.lambda$executeBadge$0((Bundle) obj);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                NotificationsSettingsActivity.l((NotificationsSettingsActivity) obj);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((NotificationsSettingsFacade) obj).lambda$applyDialogNotificationsSettings$0();
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                OldVideoPlayerRewinder.a((OldVideoPlayerRewinder) obj);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((f54) obj).a();
                return;
            default:
                OnchainSellPriceSheet.m0((OnchainSellPriceSheet) obj);
                return;
        }
    }
}
