package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

public final class do4 extends FrameLayout {
    public final Theme.ResourcesProvider a;
    public final TextView b;
    public final AnimatedTextView c;
    public final zn4 d;
    public int e;
    public int f;
    public int h;
    public int l;
    public boolean n;
    public Utilities.CallbackReturn p;
    public Utilities.Callback r;
    public Runnable s;
    public boolean t;
    public boolean v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.view.View, org.telegram.ui.Components.SeekBarView, zn4] */
    public do4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.h = 1;
        this.n = true;
        this.a = resourcesProvider;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
        boolean z = LocaleController.isRTL;
        addView(textView, LayoutHelper.createFrame(-1, 22.0f, 55, z ? 80.0f : 21.0f, 10.0f, z ? 21.0f : 80.0f, 0.0f));
        AnimatedTextView animatedTextView = new AnimatedTextView(context, false, true, true);
        this.c = animatedTextView;
        animatedTextView.setAnimationProperties(0.3f, 0L, 220L, CubicBezierInterpolator.EASE_OUT_QUINT);
        animatedTextView.setTextSize(AndroidUtilities.dp(14.0f));
        animatedTextView.setGravity(LocaleController.isRTL ? 3 : 5);
        animatedTextView.setIgnoreRTL(!LocaleController.isRTL);
        addView((View) animatedTextView, (ViewGroup.LayoutParams) LayoutHelper.createFrame(-1, 22.0f, 55, 21.0f, 11.0f, 21.0f, 0.0f));
        zn4 zn4Var = new zn4(this, context, resourcesProvider);
        this.d = zn4Var;
        zn4Var.setReportChanges(true);
        zn4Var.setDelegate(new ao4(this));
        addView((View) zn4Var, LayoutHelper.createFrame(-1, g73.v(30), 55, 6.0f, 28.0f, 6.0f, 0.0f));
        textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
        animatedTextView.setTextColor(Theme.getColor(this.n ? Theme.key_windowBackgroundWhiteGrayText : Theme.key_windowBackgroundWhiteValueText, resourcesProvider), false);
    }

    public final void a(CharSequence charSequence, int i, int i2, int i3, int i4, boolean z, Utilities.CallbackReturn callbackReturn, Utilities.Callback callback, Runnable runnable, boolean z2) {
        TextView textView = this.b;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        this.e = i;
        int max = Math.max(1, i3);
        this.h = max;
        int max2 = Math.max(max + i, i2);
        this.f = max2;
        this.l = Math.max(i, Math.min(max2, i4));
        this.p = callbackReturn;
        this.r = callback;
        this.s = runnable;
        this.t = z2;
        textView.setText(charSequence);
        AnimatedTextView animatedTextView = this.c;
        animatedTextView.cancelAnimation();
        Utilities.CallbackReturn callbackReturn2 = this.p;
        int i5 = this.l;
        animatedTextView.setText(callbackReturn2 == null ? String.valueOf(i5) : (CharSequence) callbackReturn2.run(Integer.valueOf(i5)), equals);
        if (this.n != z) {
            this.n = z;
            animatedTextView.setTextColor(Theme.getColor(z ? Theme.key_windowBackgroundWhiteGrayText : Theme.key_windowBackgroundWhiteValueText, this.a), equals);
        }
        int i6 = this.h;
        int max3 = i6 > 1 ? Math.max(1, (this.f - this.e) / i6) + 1 : 0;
        zn4 zn4Var = this.d;
        zn4Var.setSeparatorsCount(max3);
        if (!this.v) {
            zn4Var.setProgress((this.l - i) / (this.f - i), false);
        }
        setWillNotDraw(!z2);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.t) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(21.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        int min = Math.min(of4.A(146.0f, size, 0), this.c.finalWidth()) + AndroidUtilities.dp(29.0f);
        if (LocaleController.isRTL) {
            if (layoutParams.leftMargin != min) {
                layoutParams.leftMargin = min;
            }
        } else if (layoutParams.rightMargin != min) {
            layoutParams.rightMargin = min;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        int dp = AndroidUtilities.dp(g73.v(30));
        if (layoutParams2.height != dp) {
            layoutParams2.height = dp;
        }
        int v = (g73.v(30) - 30) / 2;
        int dp2 = AndroidUtilities.dp(v + 28);
        if (layoutParams2.topMargin != dp2) {
            layoutParams2.topMargin = dp2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(g73.w(62, 30) + v), 1073741824));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 || this.v || (i5 = this.f) <= (i6 = this.e)) {
            return;
        }
        this.d.setProgress((this.l - i6) / (i5 - i6), false);
    }
}
