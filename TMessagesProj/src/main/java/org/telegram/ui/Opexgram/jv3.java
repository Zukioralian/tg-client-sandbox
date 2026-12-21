package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.audioinfo.AudioInfo;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.LayoutHelper;

public final class jv3 {
    public final View a;
    public final View b;
    public final hv3 c;
    public final gv3 d;
    public final Theme.ResourcesProvider e;
    public MessageObject f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    public jv3(FragmentContextView fragmentContextView, View view, View view2, Theme.ResourcesProvider resourcesProvider) {
        this.a = view;
        this.b = view2;
        this.e = resourcesProvider;
        View hv3Var = new hv3(fragmentContextView.getContext());
        this.c = hv3Var;
        hv3Var.setBackground(Theme.createRoundRectDrawable(AndroidUtilities.dp(6.0f), 855638016));
        hv3Var.setVisibility(8);
        hv3Var.setOnClickListener(new n53((byte) 1));
        fragmentContextView.addView(hv3Var, LayoutHelper.createFrame(28, 28.0f, 51, 5.0f, 4.0f, 0.0f, 0.0f));
        gv3 gv3Var = new gv3(fragmentContextView.getContext());
        this.d = gv3Var;
        gv3Var.setVisibility(8);
        gv3Var.setAlpha(0.0f);
        gv3Var.setOnActiveChanged(new o52(this, (byte) 21));
        gv3Var.setOnLyricsChanged(new iv3(this, (byte) 2));
        e();
        fragmentContextView.addView(gv3Var, LayoutHelper.createFrame(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
    }

    public final void a(boolean z) {
        hv3 hv3Var = this.c;
        hv3Var.setAlpha(1.0f);
        hv3Var.setScaleX(1.0f);
        hv3Var.setScaleY(1.0f);
        View view = this.a;
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        hv3Var.setVisibility(z ? 0 : 8);
        if (this.h) {
            view.setVisibility(z ? 8 : 0);
        }
    }

    public final void b(boolean z) {
        this.d.setAlpha(z ? 1.0f : 0.0f);
        this.b.setAlpha(z ? 0.0f : 1.0f);
    }

    public final void c(MessageObject messageObject) {
        gv3 gv3Var = this.d;
        if (messageObject == null || !messageObject.isMusic() || !hi4.b()) {
            this.f = null;
            this.g = false;
            gv3Var.setTrack(null);
            d(false);
            return;
        }
        MessageObject messageObject2 = this.f;
        if (messageObject2 != messageObject && (messageObject2 == null || messageObject2.getId() != messageObject.getId() || messageObject2.getDialogId() != messageObject.getDialogId())) {
            this.f = messageObject;
            this.g = this.c.b(messageObject);
        }
        gv3Var.setTrack(messageObject);
        d(true);
    }

    public final void d(boolean z) {
        View view = this.b;
        boolean z2 = view.getLayoutParams() instanceof FrameLayout.LayoutParams;
        gv3 gv3Var = this.d;
        if (z2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gv3Var.getLayoutParams();
            int i = layoutParams2.height;
            int i2 = layoutParams.height;
            if (i != i2 || layoutParams2.leftMargin != layoutParams.leftMargin || layoutParams2.topMargin != layoutParams.topMargin || layoutParams2.rightMargin != layoutParams.rightMargin) {
                layoutParams2.height = i2;
                layoutParams2.width = layoutParams.width;
                layoutParams2.gravity = layoutParams.gravity;
                layoutParams2.leftMargin = layoutParams.leftMargin;
                layoutParams2.topMargin = layoutParams.topMargin;
                layoutParams2.rightMargin = layoutParams.rightMargin;
                gv3Var.setLayoutParams(layoutParams2);
            }
            if (gv3Var.getPaddingRight() != view.getPaddingRight()) {
                gv3Var.setPadding(0, 0, view.getPaddingRight(), 0);
            }
        }
        boolean z3 = this.h && hi4.b() && this.g && gv3Var.p != null && gv3Var.r != null;
        boolean z4 = z3 != this.i;
        this.i = z3;
        if (z4) {
            View view2 = this.c;
            view2.animate().cancel();
            View view3 = this.a;
            view3.animate().cancel();
            if (z && this.h) {
                this.k = true;
                if (z3) {
                    view3 = view2;
                    view2 = view3;
                }
                view3.setVisibility(0);
                view3.setAlpha(0.0f);
                view3.setScaleX(0.7f);
                view3.setScaleY(0.7f);
                ViewPropertyAnimator duration = view3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L);
                CubicBezierInterpolator cubicBezierInterpolator = CubicBezierInterpolator.DEFAULT;
                duration.setInterpolator(cubicBezierInterpolator).start();
                view2.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(220L).setInterpolator(cubicBezierInterpolator).withEndAction(new iv3(this, (byte) 1)).start();
            } else {
                this.k = false;
                a(z3);
            }
        } else if (!this.k) {
            a(z3);
        }
        f(z);
    }

    public final void e() {
        int i = Theme.key_inappPlayerBackground;
        Theme.ResourcesProvider resourcesProvider = this.e;
        this.d.setTextColor((cw0.h(Theme.getColor(i, resourcesProvider)) > 0.4d ? 1 : (cw0.h(Theme.getColor(i, resourcesProvider)) == 0.4d ? 0 : -1)) < 0 ? -1 : Theme.getColor(Theme.key_inappPlayerTitle, resourcesProvider));
    }

    public final void f(boolean z) {
        boolean z2 = this.h;
        gv3 gv3Var = this.d;
        boolean z3 = z2 && hi4.b() && gv3Var.F && gv3Var.p != null && gv3Var.c.a >= 0;
        int i = this.h ? 0 : 8;
        if (gv3Var.getVisibility() != i) {
            gv3Var.setVisibility(i);
        }
        if (z3 == this.j) {
            if (this.l) {
                return;
            }
            b(z3);
            return;
        }
        this.j = z3;
        gv3Var.animate().cancel();
        View view = this.b;
        view.animate().cancel();
        if (!z) {
            this.l = false;
            b(z3);
            return;
        }
        this.l = true;
        ViewPropertyAnimator duration = gv3Var.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(220L);
        CubicBezierInterpolator cubicBezierInterpolator = CubicBezierInterpolator.DEFAULT;
        duration.setInterpolator(cubicBezierInterpolator).withEndAction(new iv3(this, (byte) 0)).start();
        view.animate().alpha(z3 ? 0.0f : 1.0f).setDuration(220L).setInterpolator(cubicBezierInterpolator).start();
    }

    public final void g() {
        MediaController mediaController;
        MessageObject playingMessageObject;
        if (this.f == null || (playingMessageObject = (mediaController = MediaController.getInstance()).getPlayingMessageObject()) == null) {
            return;
        }
        boolean z = this.g;
        hv3 hv3Var = this.c;
        if (!z) {
            int i = hv3.f;
            AudioInfo audioInfo = MediaController.getInstance().getAudioInfo();
            if (audioInfo != null && audioInfo.getCover() != null) {
                this.g = hv3Var.b(playingMessageObject);
            }
        }
        boolean isMessagePaused = mediaController.isMessagePaused();
        if (hv3Var.e != isMessagePaused) {
            hv3Var.e = isMessagePaused;
            hv3Var.c.setPause(!isMessagePaused, true);
            hv3Var.invalidate();
        }
        hv3Var.setContentDescription(LocaleController.getString(isMessagePaused ? R.string.AccActionPlay : R.string.AccActionPause));
        long progressMs = MediaController.getInstance().getProgressMs(playingMessageObject);
        if (progressMs < 0) {
            int i2 = playingMessageObject.audioPlayerDuration;
            progressMs = (long) (playingMessageObject.audioProgress * (i2 > 0 ? i2 : playingMessageObject.getDuration()) * 1000.0d);
        }
        float playbackSpeed = mediaController.getPlaybackSpeed(true);
        gv3 gv3Var = this.d;
        gv3Var.getClass();
        gv3Var.h = hi4.c();
        gv3Var.v = progressMs;
        gv3Var.x = SystemClock.elapsedRealtime();
        gv3Var.y = !isMessagePaused;
        if (playbackSpeed <= 0.0f) {
            playbackSpeed = 1.0f;
        }
        gv3Var.z = playbackSpeed;
        gv3Var.h(gv3Var.d());
        gv3Var.invalidate();
        d(true);
    }
}
