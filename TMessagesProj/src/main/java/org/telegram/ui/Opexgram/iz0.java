package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class iz0 extends ReplacementSpan {
    public static final /* synthetic */ int c = 0;
    public final AnimatedTextView.AnimatedTextDrawable a;
    public final int b;

    public iz0(TextView textView) {
        int dp = AndroidUtilities.dp(2.0f) + ((int) Math.ceil(textView.getPaint().measureText(String.valueOf(10))));
        this.b = dp;
        AnimatedTextView.AnimatedTextDrawable animatedTextDrawable = new AnimatedTextView.AnimatedTextDrawable(false, false, true);
        this.a = animatedTextDrawable;
        animatedTextDrawable.setCallback(new ke(textView, (byte) 1));
        animatedTextDrawable.copyStylesFrom(textView.getPaint());
        animatedTextDrawable.setGravity(1);
        animatedTextDrawable.setOverrideFullWidth(dp);
        animatedTextDrawable.setAnimationProperties(0.4f, 0L, 240L, CubicBezierInterpolator.EASE_OUT_QUINT);
        animatedTextDrawable.setScaleProperty(0.4f);
        animatedTextDrawable.setText(String.valueOf(10), false);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int color = paint.getColor();
        AnimatedTextView.AnimatedTextDrawable animatedTextDrawable = this.a;
        animatedTextDrawable.setTextColor(color);
        int i6 = (int) f;
        animatedTextDrawable.setBounds(i6, i3, this.b + i6, i5);
        animatedTextDrawable.draw(canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return this.b;
    }
}
