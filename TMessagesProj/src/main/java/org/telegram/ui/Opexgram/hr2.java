package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.text.Layout;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.TelegramMediaSession;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LiteModeSettingsActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.MainTabsLayout;
import org.telegram.ui.MessageStatisticActivity;
import org.telegram.ui.MultiLayoutTypingAnimator;
import org.telegram.ui.Stars.MessageSuggestionOfferSheet;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class hr2 implements OnSuccessListener, OnFailureListener, RecyclerListView.OnItemLongClickListener, AlertDialog.OnButtonClickListener, RecyclerListView.OnItemClickListenerExtended, gt1, RecyclerListView.SectionBreak, ay1, StoryEntry.DecodeBitmap, vi3, m01, ok3, lk3, NativeLifecycleLock.NativeDisposer, AlertsCreator.ScheduleDatePickerDelegate, MultiLayoutTypingAnimator.Renderer, i63, Utilities.Callback5, TelegramMediaSession.BrowseChildrenCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hr2(lr5 lr5Var) {
        this.a = (byte) 14;
        Bundle bundle = Bundle.EMPTY;
        this.b = lr5Var;
    }

    private final void f(int i, float f, ht1 ht1Var) {
    }

    private final void g(int i, float f, ht1 ht1Var) {
    }

    @Override // vi3
    public final void a(qh3 qh3Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                Bundle bundle = Bundle.EMPTY;
                qh3Var.a(i, (lr5) obj);
                break;
            default:
                qh3Var.f(i, (vx4) obj);
                break;
        }
    }

    @Override // m01
    public final void accept(Object obj) {
        ((ky4) obj).setPlaybackParameters((jx4) this.b);
    }

    @Override // i63
    public final Object b(Object obj, Object obj2) {
        return ut8.b((List) ((Collection) obj2), new e63(((tx3) this.b).f, obj));
    }

    @Override // lk3
    public final void c(ky4 ky4Var, rh3 rh3Var) {
        ((m01) this.b).accept(ky4Var);
    }

    @Override // ay1
    public final void d(float f) {
        ((h93) this.b).D(f);
    }

    public final Bitmap decode(BitmapFactory.Options options) {
        return ((MediaController.PhotoEntry) this.b).opexDecodePhoto(options);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        ((MessageSuggestionOfferSheet) this.b).opexScheduleSelected(z, i, i2);
    }

    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((MediaSource) obj).opexDisposeSource(j);
                break;
            default:
                ((MediaStream) obj).opexDisposeStream(j);
                break;
        }
    }

    @Override // org.telegram.ui.MultiLayoutTypingAnimator.Renderer
    public final void draw(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                lk3 lk3Var = (lk3) obj;
                if (wi3Var.i()) {
                    return hj2.b;
                }
                wi3Var.t();
                lk3Var.c(wi3Var.t, rh3Var);
                rk3.u(wi3Var, rh3Var, i, new rr5(0));
                return hj2.b;
            default:
                return wi3Var.o(rh3Var, sj2.u((zd3) obj), -1, -9223372036854775807L);
        }
    }

    public final void h(b43 b43Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((o43) obj).j(b43Var, i);
                break;
            default:
                gv3 gv3Var = (gv3) obj;
                gv3Var.s = null;
                if (b43Var != null && b43Var.a()) {
                    gv3Var.p = b43Var;
                    gv3Var.r = su8.a(b43Var);
                    gv3Var.t = -1;
                    gv3Var.h(gv3Var.d());
                    gv3Var.invalidate();
                }
                Runnable runnable = gv3Var.H;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    @Override
    public final void onResult(List list) {
        ((MediaBrowserService.Result) this.b).sendResult(list);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                AndroidUtilities.addToClipboard((StringBuilder) obj);
                break;
            case 4:
            default:
                ln3 ln3Var = (ln3) obj;
                AlertDialog alertDialog2 = ln3Var.b;
                ln3Var.b = null;
                if (alertDialog2 != null) {
                    try {
                        alertDialog2.dismiss();
                        break;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
            case 5:
                ((LoginActivity.LoginActivityEmailCodeView) obj).opexConfirmResetEmail(alertDialog, i);
                break;
            case 6:
                ((LoginActivity.LoginActivityPasswordView) obj).opexResetAccount(alertDialog, i);
                break;
            case 7:
                ((LoginActivity.LoginActivityResetWaitView) obj).opexConfirmResetAccount(alertDialog, i);
                break;
        }
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    @Override // gt1
    public final void onFactorChangeFinished(int i, float f, ht1 ht1Var) {
        byte b = this.a;
    }

    @Override // gt1
    public final void onFactorChanged(int i, float f, float f2, ht1 ht1Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((MainTabsLayout) obj).opexSetScaleFactor(f);
                break;
            default:
                ((MediaActivity) obj).opexStoriesBottomChanged();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        LanguageDetector.ExceptionCallback callback = (LanguageDetector.ExceptionCallback) this.b;
        if (callback != null) {
            callback.run(exc);
        }
    }

    public final boolean onItemClick(View view, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                return ((LanguageSelectActivity) obj).opexLanguageLongClicked(view, i);
            default:
                return ((MessageStatisticActivity) obj).opexMessageLongClicked(view, i);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        LanguageDetector.StringCallback callback = (LanguageDetector.StringCallback) this.b;
        String language = (String) obj;
        if (callback != null) {
            callback.run(language);
        }
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((MultipleStoriesSelector) this.b).opexItemClicked((UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
    }

    public /* synthetic */ hr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        ((LiteModeSettingsActivity) this.b).opexItemClicked(view, i, f, f2);
    }


    public final void i(List list) {
        ((MediaBrowserService.Result) this.b).sendResult(list);
    }
}
