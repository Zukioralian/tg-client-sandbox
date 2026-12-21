package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class ea4 extends FrameLayout {
    public final Theme.ResourcesProvider a;
    public final ca4 b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public boolean f;
    public final AnimatedFloat h;
    public int l;
    public int n;
    public int p;
    public int r;
    public int s;
    public LinearGradient t;
    public int v;

    public ea4(Context context, Theme.ResourcesProvider resourcesProvider, int i) {
        super(context);
        ca4 ca4Var = new ca4(0);
        this.b = ca4Var;
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new RectF();
        this.h = new AnimatedFloat(this, 0L, 200L, CubicBezierInterpolator.EASE_OUT);
        this.a = resourcesProvider;
        int i2 = ga4.d[i];
        ca4Var.m(i2, false);
        setWillNotDraw(false);
        setContentDescription(LocaleController.getString(ca4.i(i2)));
        paint.setStyle(Paint.Style.STROKE);
        a();
    }

    public final void a() {
        int i = Theme.key_windowBackgroundWhiteBlueIcon;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color, 255);
        this.l = o;
        this.n = cw0.f(0.22f, o, -1);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        this.p = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        this.r = Theme.multAlpha(color2, 0.15f);
        this.s = Theme.getColor(Theme.key_radioBackgroundChecked, resourcesProvider);
        this.t = null;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = this.h.set(this.f ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(AndroidUtilities.lerp(1.0f, 2.0f, f));
        Paint paint = this.c;
        paint.setShader(null);
        paint.setColor(this.p);
        RectF rectF = this.e;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(14.0f), AndroidUtilities.dp(14.0f), paint);
        float f2 = dpf2 / 2.0f;
        rectF.inset(f2, f2);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(dpf2);
        paint2.setColor(cw0.f(f, this.r, this.s));
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(14.0f) - f2, AndroidUtilities.dp(14.0f) - f2, paint2);
        float min = Math.min(AndroidUtilities.dp(46.0f), Math.min(measuredWidth, measuredHeight) - AndroidUtilities.dp(14.0f));
        if (min <= 0.0f) {
            return;
        }
        if (this.t == null || this.v != ((int) min)) {
            this.v = (int) min;
            this.t = new LinearGradient(0.0f, 0.0f, min, min, this.n, this.l, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((measuredWidth - min) / 2.0f, (measuredHeight - min) / 2.0f);
        paint.setColor(this.l);
        paint.setShader(this.t);
        canvas.drawPath(this.b.j(0.0f, 0.0f, min, min, min / 2.0f, 1.0f), paint);
        paint.setShader(null);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.f);
    }
}
