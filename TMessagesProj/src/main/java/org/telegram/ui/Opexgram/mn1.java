package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import java.nio.MappedByteBuffer;
import org.telegram.messenger.FactCheckController;
import org.telegram.messenger.FeedReports;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.FilePathDatabase;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.Components.FeedRefreshLayout;
import org.telegram.ui.Components.FilterTabsView;
import org.telegram.ui.Components.FireworksOverlay;
import org.telegram.ui.FilterChatlistActivity;
import org.telegram.ui.FilteredSearchView;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Gifts.GiftMarketMorphMenu;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Stars.ExplainStarsSheet;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.recorder.EmojiBottomSheet;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.utils.gallery.GalleryStore;

public final /* synthetic */ class mn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mn1(sr1 sr1Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 2;
        this.b = sr1Var;
    }

    private final void a() {
        g02 g02Var = (g02) this.b;
        synchronized (g02Var.c) {
            if (g02Var.g == null) {
                return;
            }
            try {
                r02 d = g02Var.d();
                int i = d.e;
                if (i == 2) {
                    synchronized (g02Var.c) {
                    }
                }
                if (i != 0) {
                    throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                }
                try {
                    int i2 = vl6.a;
                    Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                    Context context = g02Var.a;
                    r02[] r02VarArr = {d};
                    c39 c39Var = lq6.a;
                    q29.a("TypefaceCompat.createFromFontInfo");
                    try {
                        Typeface b = lq6.a.b(context, r02VarArr, 0);
                        Trace.endSection();
                        MappedByteBuffer d2 = d39.d(g02Var.a, d.a);
                        if (d2 == null || b == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            ir5 ir5Var = new ir5(b, aw8.a(d2));
                            Trace.endSection();
                            synchronized (g02Var.c) {
                                ol8 ol8Var = g02Var.g;
                                if (ol8Var != null) {
                                    ol8Var.b(ir5Var);
                                }
                            }
                            g02Var.b();
                        } finally {
                            int i3 = vl6.a;
                        }
                    } finally {
                        Trace.endSection();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                synchronized (g02Var.c) {
                    ol8 ol8Var2 = g02Var.g;
                    if (ol8Var2 != null) {
                        ol8Var2.a(th2);
                    }
                    g02Var.b();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.a) {
            case 0:
                EmojiBottomSheet.n0((EmojiBottomSheet) this.b);
                return;
            case 1:
                xr1 xr1Var = (xr1) this.b;
                gf gfVar = xr1Var.C;
                Context context = xr1Var.e;
                String str = et6.a;
                int generateAudioSessionId = vm.c(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                gfVar.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((cc6) gfVar.c).a.getLooper()) {
                    obj = gfVar.e;
                } else {
                    wy8.p(myLooper == ((cc6) gfVar.b).a.getLooper());
                    obj = gfVar.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    gfVar.f = valueOf;
                    Runnable htVar = new ht(gfVar, valueOf, (byte) 0);
                    cc6 cc6Var = (cc6) gfVar.c;
                    if (cc6Var.a.getLooper().getThread().isAlive()) {
                        cc6Var.e(htVar);
                    }
                    cc6 cc6Var2 = xr1Var.l.h;
                    bc6 b = cc6Var2.b(40, generateAudioSessionId, 0);
                    Handler handler = cc6Var2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 2:
                xr1 xr1Var2 = ((sr1) this.b).a;
                xr1Var2.i1(null);
                xr1Var2.X0(0, 0);
                return;
            case 3:
                iy4 iy4Var = (iy4) this.b;
                try {
                    synchronized (iy4Var) {
                    }
                    try {
                        iy4Var.a.handleMessage(iy4Var.c, iy4Var.d);
                        iy4Var.a(true);
                        return;
                    } catch (Throwable th) {
                        iy4Var.a(true);
                        throw th;
                    }
                } catch (gr1 e) {
                    ak7.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    le6.i(e);
                    return;
                }
            case 4:
                ExplainStarsSheet.l0((ExplainStarsSheet) this.b);
                return;
            case 5:
                ((FactCheckController) this.b).loadMissing();
                return;
            case 6:
                FeedPromptCell.g((FeedPromptCell) this.b);
                return;
            case 7:
                ((FeedRefreshLayout) this.b).resetIndicator();
                return;
            case 8:
                ((FeedReports.Reads) this.b).flush();
                return;
            case 9:
                ((FeedTelemetry.Outbox) this.b).flush();
                return;
            case 10:
                FfmpegAudioWaveformLoader.a((FfmpegAudioWaveformLoader) this.b);
                return;
            case 11:
                ((FilePathDatabase) this.b).opex_lambda$clear$3();
                return;
            case 12:
                Theme.setThemeFileReference((TLRPC.TL_theme) this.b);
                return;
            case 13:
                FilterChatlistActivity.m((FilterChatlistActivity) this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                FilterChatlistActivity.InviteLinkCell.f((FilterChatlistActivity.InviteLinkCell) this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                FilterTabsView.TouchHelperCallback.a((FilterTabsView.TouchHelperCallback) this.b);
                return;
            case 16:
                FilteredSearchView.e((FilteredSearchView) this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                FiltersSetupActivity.FilterCell.c((FiltersSetupActivity.FilterCell) this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                FiltersSetupActivity.TouchHelperCallback.a((FiltersSetupActivity.TouchHelperCallback) this.b);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((CancellationSignal) this.b).cancel();
                return;
            case 20:
                FireworksOverlay.a((FireworksOverlay) this.b);
                return;
            case 21:
                ((FrameLayout) this.b).invalidate();
                return;
            case 22:
                ((tz1) this.b).requestLayout();
                return;
            case 23:
                a();
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                d52 d52Var = (d52) this.b;
                if (!d52Var.F || d52Var.w > 0 || d52Var.x > 0.0f) {
                    return;
                }
                d52Var.F = false;
                View view = (View) d52Var.a.get();
                if (view != null) {
                    view.getOverlay().remove(d52Var);
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(d52Var.o);
                        return;
                    }
                    return;
                }
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                f52 f52Var = (f52) this.b;
                if (f52Var.h && f52Var.b.isEmpty()) {
                    f52Var.h = false;
                    View view2 = (View) f52Var.a.get();
                    if (view2 != null) {
                        view2.getOverlay().remove(f52Var);
                        return;
                    }
                    return;
                }
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                GalleryStore.a((GalleryStore) this.b);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                GiftMarketMorphMenu.d((GiftMarketMorphMenu) this.b);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                GiftOfferSheet.s0((GiftOfferSheet) this.b);
                return;
            default:
                GiftSheet.N0((GiftSheet) this.b);
                return;
        }
    }

    public /* synthetic */ mn1(gs1 gs1Var, iy4 iy4Var) {
        this.a = (byte) 3;
        this.b = iy4Var;
    }

    public /* synthetic */ mn1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
