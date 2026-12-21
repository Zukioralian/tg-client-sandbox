package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import java.lang.ref.WeakReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LinkSpanDrawable;

public final class np4 extends ReplacementSpan {
    public final WeakReference a;
    public final float b = AndroidUtilities.dpf2(3.0f);
    public float c;

    public np4(LinkSpanDrawable.LinksTextView linksTextView) {
        this.a = new WeakReference(linksTextView);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6 = i2 - i;
        int alpha = paint.getAlpha();
        float f2 = 5.0f;
        float f3 = i6 + 5.0f;
        float f4 = f;
        int i7 = 0;
        while (i7 < i6) {
            int i8 = i + i7;
            int i9 = i8 + 1;
            float measureText = paint.measureText(charSequence, i8, i9);
            float f5 = ((this.c * f3) - i7) / f2;
            if (f5 > 0.0f) {
                float interpolation = f5 >= 1.0f ? 1.0f : CubicBezierInterpolator.EASE_OUT.getInterpolation(f5);
                paint.setAlpha((int) (alpha * interpolation));
                canvas.drawText(charSequence, i8, i9, f4, nv1.y(1.0f, interpolation, this.b, i4), paint);
            }
            f4 += measureText;
            i7++;
            f2 = 5.0f;
        }
        paint.setAlpha(alpha);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return (int) Math.ceil(paint.measureText(charSequence, i, i2));
    }
}
