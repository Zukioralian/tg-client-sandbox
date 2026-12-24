package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.SeekBarView;

public final class gm4 extends th4 {
    public static final int[] T = {org.telegram.messenger.R.string.OpexgramRoundingPresetSquare, org.telegram.messenger.R.string.OpexgramRoundingPresetSoft, org.telegram.messenger.R.string.OpexgramRoundingPresetSquircle, org.telegram.messenger.R.string.OpexgramRoundingPresetRound};
    public int E;
    public int F;
    public float G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final dm4 l;
    public final yl4 n;
    public final fm4 p;
    public final dn4 r;
    public int s;
    public CharSequence t;
    public cm4 v;
    public int w;
    public int x;
    public boolean y;
    public ValueAnimator z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.view.View, org.telegram.ui.SeekBarView, yl4] */
    public gm4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        this.w = 1;
        this.G = -1.0f;
        dm4 dm4Var = new dm4(this, context);
        this.l = dm4Var;
        this.r = new dn4(dm4Var, i, null);
        this.c.add(dm4Var);
        addView(dm4Var, LayoutHelper.createLinear(-1, 160, 0.0f, 2.0f, 0.0f, 0.0f));
        th4.c(AndroidUtilities.dp(this.e ? 12 : 21), dm4Var);
        yl4 yl4Var = new yl4(this, context, resourcesProvider);
        this.n = yl4Var;
        yl4Var.setReportChanges(true);
        yl4Var.setDelegate(new zl4(this));
        addView((View) yl4Var, LayoutHelper.createLinear(-1, g73.v(30), 0.0f, 4.0f, 0.0f, 0.0f));
        fm4 fm4Var = new fm4(this, context);
        this.p = fm4Var;
        addView(fm4Var, LayoutHelper.createLinear(-1, 30, 0.0f, 0.0f, 0.0f, 8.0f));
        int max = Math.max(0, AndroidUtilities.dp(this.e ? 12 : 21) - AndroidUtilities.dp(6.0f));
        th4.c(max, yl4Var);
        th4.c(max, fm4Var);
        updateColors();
    }

    public static String j() {
        xl4.h();
        if (!xl4.g) {
            return LocaleController.getString(org.telegram.messenger.R.string.OpexgramDisabled);
        }
        int f = xl4.f();
        if (f >= 0 && f < 4) {
            return LocaleController.getString(T[f]);
        }
        xl4.h();
        for (int i = 0; i < 6; i++) {
            if (!xl4.j[i]) {
                return LocaleController.getString(org.telegram.messenger.R.string.OpexgramRoundingPresetCustom);
            }
        }
        xl4.h();
        int i2 = xl4.i;
        xl4.h();
        if (xl4.h) {
            return LocaleController.formatString(org.telegram.messenger.R.string.OpexgramValueDp, Integer.valueOf(i2));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        return x93.l(sb, -219955885905448L);
    }

    @Override // th4
    public final void b() {
        int A = of4.A(6.0f, AndroidUtilities.dp(this.e ? 12 : 21), 0);
        th4.c(A, this.n);
        th4.c(A, this.p);
    }

    public final void e(int i, int i2) {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            this.z = null;
            valueAnimator.cancel();
        }
        this.E = i;
        this.F = i2;
        float progress = this.n.getProgress();
        float h = h(i);
        if (Math.abs(h - progress) < 0.001f) {
            f(i, i2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(progress, h);
        ofFloat.setDuration(280L);
        ofFloat.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
        ofFloat.addUpdateListener(new xm2(this, (byte) 15));
        ofFloat.addListener(new am4(this, i, i2));
        this.z = ofFloat;
        ofFloat.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:

        if (xl4.i != r4) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, int i2) {
        cm4 cm4Var;
        this.x = i;
        this.n.setProgress(h(i), false);
        if (i2 < 0 || (cm4Var = this.v) == null) {
            xl4.h();
            if (xl4.g) {
                xl4.h();
            }
            g(i);
        } else {
            cm4Var.b.run(Integer.valueOf(i2));
            this.b.setValue(j(), true);
            i(true);
            this.l.invalidate();
            this.p.invalidate();
        }
        cm4 cm4Var2 = this.v;
        if (cm4Var2 != null) {
            cm4Var2.c.run();
        }
    }

    public final void g(int i) {
        cm4 cm4Var = this.v;
        if (cm4Var != null) {
            cm4Var.a.run(Integer.valueOf(i));
        }
        this.b.setValue(j(), true);
        i(true);
        this.l.invalidate();
        this.p.invalidate();
    }

    public final float h(int i) {
        return Utilities.clamp01(i / this.w);
    }

    public final void i(boolean z) {
        xl4.h();
        float f = xl4.g ? 1.0f : 0.45f;
        float f2 = this.G;
        if (f2 == f) {
            return;
        }
        boolean z2 = f2 < 0.0f;
        this.G = f;
        SeekBarView seekBarView = this.n;
        seekBarView.animate().cancel();
        fm4 fm4Var = this.p;
        fm4Var.animate().cancel();
        if (!z || z2) {
            seekBarView.setAlpha(f);
            fm4Var.setAlpha(f);
        } else {
            seekBarView.animate().alpha(f).setDuration(200L).start();
            x93.x(fm4Var.animate(), f, 200L);
        }
    }

    @Override // th4, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.onAttachedToWindow();
    }

    @Override // th4, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator == null) {
            if (this.y) {
                this.y = false;
                AndroidUtilities.runOnUIThread(new e74(this, (byte) 20));
                return;
            }
            return;
        }
        int i = this.E;
        int i2 = this.F;
        if (valueAnimator != null) {
            this.z = null;
            valueAnimator.cancel();
        }
        AndroidUtilities.runOnUIThread(new bj((Object) this, i, i2, (byte) 11));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        int dp = AndroidUtilities.dp(g73.v(30));
        if (layoutParams.height != dp) {
            layoutParams.height = dp;
        }
        super.onMeasure(i, i2);
    }

    public final void updateColors() {
        int i = Theme.key_switchTrack;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        int color3 = Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider);
        this.H = Theme.multAlpha(color, 0.08f);
        this.I = Theme.multAlpha(color, 0.25f);
        this.J = Theme.multAlpha(color, 0.14f);
        this.K = Theme.multAlpha(color2, 0.22f);
        this.L = Theme.multAlpha(color2, 0.12f);
        this.M = Theme.multAlpha(color2, 0.45f);
        int color4 = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color4, 255);
        this.N = o;
        this.O = cw0.f(0.22f, color3, o);
        this.P = Theme.multAlpha(this.N, 0.75f);
        this.Q = Theme.multAlpha(uh4.i(this.N), 0.85f);
        int color5 = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider);
        this.R = color5;
        this.S = Theme.multAlpha(color5, 0.6f);
        dn4 dn4Var = this.r;
        TLRPC.User user = dn4Var.e;
        if (user != null) {
            dn4Var.c.setInfo(dn4Var.a, user);
        }
        dn4Var.k = null;
        dn4Var.f = null;
        dm4 dm4Var = this.l;
        dm4Var.s = null;
        dm4Var.invalidate();
        this.p.invalidate();
    }
}
