package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.simbinding.SimBindController;
import org.telegram.messenger.utils.PhotoUtilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Components.MenuToItemOptions;
import org.telegram.ui.Components.Paint.Views.LPhotoPaintView;
import org.telegram.ui.Components.RLottieDiceDrawable;
import org.telegram.ui.Components.StickerCategoriesListView;
import org.telegram.ui.Gifts.OnchainOfferSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.IntroActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsSettings;
import org.telegram.ui.NewsSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.Wallet.GramWalletWidget;
import org.telegram.utils.settings.SharedSettings;

public final /* synthetic */ class v92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v92(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                GramWallet.k(i, (Runnable) obj);
                break;
            case 1:
                GramWallet.W(i, (GramWallet) obj);
                break;
            case 2:
                GramWalletWidget.q(i, (pb2) obj);
                break;
            case 3:
                GroupCallActivity.i1((GroupCallActivity) obj, i);
                break;
            case 4:
                GroupCreateActivity.q((GroupCreateActivity) obj, i);
                break;
            case 5:
                IntroActivity.e((IntroActivity.EGLThread) obj, i);
                break;
            case 6:
                LPhotoPaintView.A0((LPhotoPaintView) obj, i);
                break;
            case 7:
                LoginActivity.LoginActivityEmailCodeView.n((LoginActivity.LoginActivityEmailCodeView) obj, i);
                break;
            case 8:
                LoginActivity.LoginActivitySmsView.D((LoginActivity.LoginActivitySmsView) obj, i);
                break;
            case 9:
                MediaController.lambda$saveFile$46((AlertDialog) obj, i);
                break;
            case 10:
                ((MenuToItemOptions) obj).lambda$add$0(i);
                break;
            case 11:
                NewsSettings.c(i, (TL_feed.FeedSettings) obj);
                break;
            case 12:
                NewsSettingsActivity.k((NewsSettingsActivity) obj, i);
                break;
            case 13:
                NotificationsSettingsActivity.f((NotificationsSettingsActivity) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                OnchainOfferSheet.o0((OnchainOfferSheet) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                v94 v94Var = (v94) obj;
                if (i != p74.G()) {
                    if (i != 0 && i != 1 && i != 2) {
                        i = -1;
                    }
                    try {
                        p74.n().edit().putInt("transcribe_provider", i).apply();
                    } catch (Throwable unused) {
                    }
                    p74.w(null);
                    v94Var.h();
                    break;
                }
                break;
            case 16:
                qd4 qd4Var = (qd4) obj;
                if (ec4.a(i)) {
                    dc4 b2 = ec4.b(i, qd4Var.c, true);
                    ArrayList arrayList = (ArrayList) ec4.a.get(i);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        dc4 dc4Var = (dc4) arrayList.get(size);
                        if (dc4Var != b2) {
                            long j = dc4Var.b;
                            if (j != 0 && j == qd4Var.d) {
                                arrayList.remove(size);
                            }
                        }
                    }
                    b2.b = qd4Var.d;
                    b2.c = qd4Var.e;
                    b2.d = qd4Var.b;
                    rd4 rd4Var = qd4Var.f;
                    b2.e = rd4Var != null ? rd4Var.a : 0;
                    ec4.e(i);
                    NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.botEventsUpdated, new Object[0]);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int[] iArr = pe4.a;
                SharedSettings.roundVideoVideoBitrate.set(i);
                ((qe4) obj).listView.adapter.update(true);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                zj4 zj4Var = (zj4) obj;
                rj4.c();
                int i2 = (i == 0 || i == 1 || i == 2) ? i : 1;
                if (rj4.g != i2) {
                    rj4.g = i2;
                    rj4.b().putInt("menu_style", i2);
                    rj4.a();
                }
                AndroidUtilities.runOnUIThread(new e74(zj4Var, (byte) 16), 150L);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                lo4 lo4Var = (lo4) obj;
                NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
                notificationCenter.addObserver(lo4Var, NotificationCenter.messageReceivedByServer);
                notificationCenter.addObserver(lo4Var, NotificationCenter.messageSendError);
                notificationCenter.addObserver(lo4Var, NotificationCenter.sendingMessagesChanged);
                break;
            case 20:
                PhotoUtilities.g(i, (INavigationLayout) obj);
                break;
            case 21:
                PhotoViewer.U((PhotoViewer) obj, i);
                break;
            case 22:
                ProfileActivity.u0((ProfileActivity) obj, i);
                break;
            case 23:
                PushListenerController.f(i, (TLRPC.TL_updates) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                RLottieDiceDrawable.l((RLottieDiceDrawable) obj, i);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                SendMessagesHelper.lambda$handleError$124(i, (AccountInstance) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                SessionsActivity.C((SessionsActivity) obj, i);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                SimBindController.i((SimBindController) obj, i);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StarsController.S((StarsController) obj, i);
                break;
            default:
                StickerCategoriesListView.i0((StickerCategoriesListView) obj, i);
                break;
        }
    }

    public /* synthetic */ v92(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
