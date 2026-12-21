package org.telegram.ui.Opexgram;
import android.content.Context;
import androidx.car.app.navigation.model.Maneuver;
import java.io.EOFException;
import java.io.File;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarMenuSlider;
import org.telegram.ui.ActionBar.AdjustPanLayoutHelper;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.AlertDialogDecor;
import org.telegram.ui.ArchiveSettingsActivity;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Business.AwayMessagesActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AutoDeletePopupWrapper;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Gifts.AuctionWearingSheet;
import org.telegram.ui.web.AddressBarList;

public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(kk kkVar, mk mkVar) {
        this.a = (byte) 18;
        this.b = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        byte b = this.a;
        byte b2 = 11;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                AIEditorAlert.U0((BulletinFactory) obj);
                return;
            case 1:
                ((a4) obj).run();
                return;
            case 2:
                ActionBarLayout.c((n4) obj);
                return;
            case 3:
                ActionBarMenuItem.SearchFilterView.a((ActionBarMenuItem.SearchFilterView) obj);
                return;
            case 4:
                ActionBarMenuSlider.c((ActionBarMenuSlider) obj);
                return;
            case 5:
                AddressBarList.j((AddressBarList) obj);
                return;
            case 6:
                ((AdjustPanLayoutHelper) obj).onAttach();
                return;
            case 7:
                AlertDialog.AlertDialogView.a((AlertDialog.AlertDialogView) obj);
                return;
            case 8:
                AlertDialogDecor.d1((AlertDialogDecor) obj);
                return;
            case 9:
                AlertsCreator.V0((AlertsCreator.ThemedCursorEditText) obj);
                return;
            case 10:
                AnimatedEmojiDrawable.EmojiDocumentFetcher.h((AnimatedEmojiDrawable.EmojiDocumentFetcher) obj);
                return;
            case 11:
                ((AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable) obj).invalidate();
                return;
            case 12:
                ((gy5) obj).h();
                return;
            case 13:
                ArchiveSettingsActivity.f((ArchiveSettingsActivity) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ArticleViewer.d((ArticleViewer.BlockChannelCell) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ArticleViewer.BlockPhotoCell.a((ArticleViewer.BlockPhotoCell) obj);
                return;
            case 16:
                ArticleViewer.Sheet.a((ArticleViewer.Sheet) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ArticleViewer.WebpageAdapter.a((ArticleViewer.WebpageAdapter) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                kk kkVar = (kk) obj;
                File c = rk.c(kkVar);
                rk.a.put(c.getAbsolutePath(), Boolean.FALSE);
                rk.b(c);
                rk.b(rk.k(c));
                for (lk lkVar : kkVar.f) {
                    rk.b(rk.i(kkVar.a, lkVar.d));
                }
                pk b3 = pk.b();
                if (b3 != null) {
                    ArrayList a = mk.a();
                    int size = a.size();
                    while (true) {
                        if (i < size) {
                            Object obj2 = a.get(i);
                            i++;
                            mk mkVar = (mk) obj2;
                            mkVar.getClass();
                            pk b4 = pk.b();
                            if (b4 == null || !b4.a.equals(b3.a) || !rk.f(mkVar.f)) {
                            }
                        } else {
                            File d = rk.d(b3);
                            rk.a.put(d.getAbsolutePath(), Boolean.FALSE);
                            rk.b(d);
                            rk.b(rk.k(d));
                        }
                    }
                }
                AndroidUtilities.runOnUIThread(new q7(b2));
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                try {
                    ((HttpURLConnection) obj).disconnect();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 20:
                ik ikVar = (ik) obj;
                if (ikVar.b) {
                    return;
                }
                ikVar.c = true;
                AndroidUtilities.runOnUIThread(jk.e);
                try {
                    jk.i(ikVar);
                } catch (ek unused2) {
                } catch (fk e) {
                    string = e.getMessage();
                } catch (Throwable th) {
                    FileLog.e(th, false);
                    string = ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof SocketException) || (th instanceof EOFException)) ? LocaleController.getString(R.string.OpexgramAsrNetwork) : LocaleController.getString(R.string.OpexgramAsrDownloadFailed);
                }
                string = null;
                String str = ikVar.b ? null : string;
                if (str != null) {
                    FileLog.e("opexgram asr: download " + ikVar.a.a + " failed: " + str);
                }
                AndroidUtilities.runOnUIThread(new m(ikVar, str, b2));
                return;
            case 21:
                el elVar = (el) obj;
                synchronized (elVar.a) {
                    if (elVar.m) {
                        return;
                    }
                    long j = elVar.l - 1;
                    elVar.l = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        elVar.c(new IllegalStateException());
                        return;
                    } else {
                        elVar.a();
                        return;
                    }
                }
            case 22:
                AuctionBidSheet.o0((AuctionBidSheet) obj);
                return;
            case 23:
                ((AuctionWearingSheet) obj).onBackPressed();
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ax1 ax1Var = (ax1) obj;
                ((Context) ax1Var.b).unregisterReceiver((gm) ax1Var.c);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                gm gmVar = (gm) obj;
                if (gmVar.c.a) {
                    gmVar.a.a.n1(3, false);
                    return;
                }
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((lm) obj).c();
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ox2 ox2Var = (ox2) obj;
                ox2Var.getClass();
                if (Thread.currentThread() == ox2Var.a) {
                    ox2Var.e(-1, new sl((byte) 4));
                    return;
                }
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                AutoDeletePopupWrapper.k((AutoDeletePopupWrapper) obj);
                return;
            default:
                AwayMessagesActivity.i((AwayMessagesActivity) obj);
                return;
        }
    }

    public /* synthetic */ p(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
