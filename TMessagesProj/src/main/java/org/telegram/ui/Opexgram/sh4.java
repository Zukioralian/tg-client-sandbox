package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class sh4 extends ReplacementSpan {
    public final v15 a;
    public final Paint b = new Paint(1);
    public final TextPaint c;
    public WeakReference d;
    public ValueAnimator e;
    public boolean f;
    public float h;

    public sh4(v15 v15Var) {
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.a = v15Var;
        textPaint.setTypeface(AndroidUtilities.bold());
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public final void a(TextView textView, boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        this.d = new WeakReference(textView);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h, z ? 1.0f : 0.0f);
        this.e = ofFloat;
        ofFloat.setDuration(140L);
        this.e.setInterpolator(CubicBezierInterpolator.DEFAULT);
        this.e.addUpdateListener(new xm2(this, (byte) 10));
        this.e.start();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float dpf2 = AndroidUtilities.dpf2(13.0f);
        float dpf22 = AndroidUtilities.dpf2(4.0f) + f;
        float f2 = dpf2 / 2.0f;
        float f3 = dpf22 + f2;
        float descent = ((paint.descent() + paint.ascent()) / 2.0f) + i4;
        int multAlpha = Theme.multAlpha(paint.getColor(), AndroidUtilities.lerp(0.13f, 0.32f, this.h));
        Paint paint2 = this.b;
        paint2.setColor(multAlpha);
        canvas.drawCircle(f3, descent, f2, paint2);
        int multAlpha2 = Theme.multAlpha(paint.getColor(), 0.75f);
        TextPaint textPaint = this.c;
        textPaint.setColor(multAlpha2);
        textPaint.setTextSize(dpf2 * 0.68f);
        canvas.drawText("?", f3, descent - ((textPaint.descent() + textPaint.ascent()) / 2.0f), textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return AndroidUtilities.dp(17.0f);
    }
}
