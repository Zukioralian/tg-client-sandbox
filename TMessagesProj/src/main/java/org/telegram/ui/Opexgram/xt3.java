package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Consumer;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationBadge;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.Timer;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Stories.recorder.HintView2;

public final /* synthetic */ class xt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xt3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception e = null;
        Throwable th;
        String str;
        byte b = this.a;
        byte b2 = 5;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                MessagesStorage.lambda$getMessages$182((Timer.Task) obj2, (Runnable) obj);
                return;
            case 1:
                ((MessagesStorage) obj2).lambda$deleteDialogFilter$89((MessagesController.DialogFilter) obj);
                return;
            case 2:
                ((MessagesStorage) obj2).lambda$putGiftChatThemes$288((List) obj);
                return;
            case 3:
                ((Utilities.Callback) obj2).run((MessagesStorage.NewsFeedCache) obj);
                return;
            case 4:
                ((MessagesStorage) obj2).lambda$removeOnchainOfferIntents$51((String) obj);
                return;
            case 5:
                ((MessagesStorage) obj2).lambda$putStoryPushMessage$44((NotificationsController.StoryNotification) obj);
                return;
            case 6:
                ((MessagesStorage) obj2).lambda$updateTopicsWithReadMessages$76((HashMap) obj);
                return;
            case 7:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) obj).registerReceiver(new ad((z11) obj2, b2), intentFilter);
                return;
            case 8:
                Context context = (Context) obj;
                z11 z11Var = (z11) ((ad) obj2).b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i = type != 9 ? 8 : 7;
                                        }
                                        i = 5;
                                    }
                                }
                                i = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                    i = 4;
                                    break;
                                case 13:
                                    i = 5;
                                    break;
                                case 16:
                                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                default:
                                    i = 6;
                                    break;
                                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                                    i = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i != 5) {
                    z11Var.i(i);
                    return;
                } else {
                    om.b(context, z11Var);
                    return;
                }
            case 9:
                NewContactBottomSheet.G0((NewContactBottomSheet) obj2, (String) obj);
                return;
            case 10:
                NewContactBottomSheet.z0((NewContactBottomSheet) obj2, (TLRPC.User) obj);
                return;
            case 11:
                NewsActivity.a0((NewsActivity) obj2, (HintView2) obj);
                return;
            case 12:
                NewsActivity.q((NewsActivity) obj2, (TLObject) obj);
                return;
            case 13:
                NewsActivity.u((NewsActivity) obj2, (UniversalRecyclerView) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                NewsHiddenChannelsActivity.l((BaseFragment) obj2, (CharSequence) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                NewsLinks.y((NewsLinks) obj2, (TLRPC.User) obj);
                return;
            case 16:
                NewsLinks.r((NewsLinks) obj2, (TLRPC.User[]) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                NewsLinks.B((NewsLinks) obj2, (TLRPC.TL_bankCardOpenUrl) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                NotificationBadge.NewHtcHomeBadger.lambda$executeBadge$0((Intent) obj2, (Intent) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((NotificationBadge.ZukHomeBadger) obj2).lambda$executeBadge$0((Bundle) obj);
                return;
            case 20:
                NotificationsController.lambda$showExtraNotifications$46((Uri) obj2, (File) obj);
                return;
            case 21:
                ((NotificationsController) obj2).lambda$didReceivedNotification$39((String) obj);
                return;
            case 22:
                NotificationsController.lambda$loadTopicsNotificationsExceptions$54((Consumer) obj2, (HashSet) obj);
                return;
            case 23:
                ((NotificationsController) obj2).lambda$processEditedMessages$23((m33) obj);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                NotificationsCustomSettingsActivity.m((NotificationsCustomSettingsActivity) obj2, (ArrayList) obj);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                OAuthSheet.a((BottomSheet[]) obj2, (boolean[]) obj);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                OnchainGiftSale.z((TL_stars.StarGift) obj2, (CharSequence) obj);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                OpeningHoursActivity.g((OpeningHoursActivity) obj2, (UItem) obj);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((o52) obj2).run((byte[]) obj);
                return;
            default:
                File file = (File) obj2;
                j74 j74Var = (j74) obj;
                DispatchQueue b3 = x94.b();
                wq2 wq2Var = x94.g;
                b3.cancelRunnable(wq2Var);
                File file2 = new File(AndroidUtilities.getCacheDir(), "opexgram_asr_" + SystemClock.elapsedRealtimeNanos() + ".pcm");
                String str2 = null;
                try {
                    try {
                        str = x94.d(file, file2);
                        try {
                            if (TextUtils.isEmpty(str)) {
                                str2 = LocaleController.getString(R.string.OpexgramAsrNoSpeech);
                            }
                        } catch (fk e$1) {{
                            e = e$1;
                            str2 = str;
                            String message = e.getMessage();
                            rk.b(file2);
                            String str3 = str2;
                            str2 = message;
                            str = str3;
                            x94.b().postRunnable(wq2Var, 60000L);
                            AndroidUtilities.runOnUIThread(new b04((Object) j74Var, (Object) str, (Object) str2, (byte) 13));
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            FileLog.e(th, false);
                            str2 = LocaleController.getString(R.string.OpexgramAsrEngineFailed);
                            x94.b().postRunnable(wq2Var, 60000L);
                            AndroidUtilities.runOnUIThread(new b04((Object) j74Var, (Object) str, (Object) str2, (byte) 13));
                            return;
                        }
                    } finally {
                        rk.b(file2);
                    }
                } catch (fk e2) {
                    e = e2;
                } catch (Throwable th3) {
                    th = th3;
                    str = null;
                }
                x94.b().postRunnable(wq2Var, 60000L);
                AndroidUtilities.runOnUIThread(new b04((Object) j74Var, (Object) str, (Object) str2, (byte) 13));
                return;
        }
    }
}
