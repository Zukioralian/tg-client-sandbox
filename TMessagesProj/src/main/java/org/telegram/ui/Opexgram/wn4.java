package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class wn4 extends View {
    public final int a;
    public final Paint b;
    public final Paint c;
    private final Path d;
    public final RectF e;
    public final AnimatedFloat f;
    public boolean h;
    public int l;
    public final /* synthetic */ yn4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn4(yn4 yn4Var, Context context, int i) {
        super(context);
        this.n = yn4Var;
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Path();
        this.e = new RectF();
        this.f = new AnimatedFloat(this, 0L, 240L, CubicBezierInterpolator.EASE_OUT);
        this.a = i;
        paint.setStyle(Paint.Style.STROKE);
        setContentDescription(LocaleController.getString(ca4.i(i)));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = this.f.set(this.h ? 1.0f : 0.0f);
        float dpf2 = AndroidUtilities.dpf2(AndroidUtilities.lerp(1.0f, 2.0f, f));
        float dp = AndroidUtilities.dp(16.0f);
        Paint paint = this.b;
        paint.setShader(null);
        yn4 yn4Var = this.n;
        paint.setColor(yn4Var.w);
        RectF rectF = this.e;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, dp, dp, paint);
        float f2 = dpf2 / 2.0f;
        rectF.inset(f2, f2);
        Paint paint2 = this.c;
        paint2.setStrokeWidth(dpf2);
        paint2.setColor(cw0.f(f, yn4Var.x, yn4Var.y));
        float f3 = dp - f2;
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        int C = of4.C(12.0f, Math.min(width, height), AndroidUtilities.dp(40.0f));
        if (C > 0) {
            if (this.l != C) {
                this.l = C;
                float f4 = C / 2.0f;
                f53.d(this.d, this.a, f4, f4, f4);
            }
            paint.setColor(-1);
            paint.setShader(yn4Var.p.a(0.0f, 0.0f, C));
            float lerp = AndroidUtilities.lerp(0.9f, 1.0f, f);
            canvas.save();
            canvas.translate((width - C) / 2.0f, (height - C) / 2.0f);
            float f5 = C / 2.0f;
            canvas.scale(lerp, lerp, f5, f5);
            canvas.drawPath(this.d, paint);
            canvas.restore();
            paint.setShader(null);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.RadioButton");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.h);
    }
}
