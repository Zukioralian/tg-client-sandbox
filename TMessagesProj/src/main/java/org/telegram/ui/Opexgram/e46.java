package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class e46 extends View {
    public final TextPaint a;
    public final TextPaint b;
    public final Paint c;
    public final RectF d;
    public String[] e;
    public long[] f;
    public String[] h;
    public float[] l;
    public float[] n;
    public float p;
    public float r;
    public float s;
    public ValueAnimator t;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public e46(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.b = textPaint2;
        this.c = new Paint(1);
        this.d = new RectF();
        this.e = new String[0];
        this.f = new long[0];
        this.h = new String[0];
        this.l = new float[0];
        this.n = new float[0];
        this.s = 1.0f;
        textPaint.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint2.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint2.setTypeface(AndroidUtilities.bold());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.t = null;
        }
        this.s = 1.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int length = this.e.length;
        if (length != 0) {
            float width = getWidth();
            boolean z = LocaleController.isRTL;
            float dp = this.p + AndroidUtilities.dp(10.0f);
            float dp2 = (width - this.r) - AndroidUtilities.dp(10.0f);
            float f = 0.0f;
            float max = Math.max(0.0f, dp2 - dp);
            int i = 0;
            while (i < length) {
                float dp3 = (AndroidUtilities.dp(16.0f) / 2.0f) + ((AndroidUtilities.dp(8.0f) + AndroidUtilities.dp(16.0f)) * i);
                float dp4 = (AndroidUtilities.dp(12.0f) * 0.36f) + dp3;
                int i2 = i == 0 ? this.w : this.v;
                TextPaint textPaint = this.a;
                textPaint.setColor(i2);
                textPaint.setTextAlign(z ? Paint.Align.RIGHT : Paint.Align.LEFT);
                canvas.drawText(this.e[i], z ? width : f, dp4, textPaint);
                Paint.Align align = z ? Paint.Align.LEFT : Paint.Align.RIGHT;
                TextPaint textPaint2 = this.b;
                textPaint2.setTextAlign(align);
                canvas.drawText(this.h[i], z ? f : width, dp4, textPaint2);
                float dp5 = AndroidUtilities.dp(12.0f) / 2.0f;
                float f2 = z ? width - dp2 : dp;
                RectF rectF = this.d;
                rectF.set(f2, dp3 - dp5, f2 + max, dp3 + dp5);
                int i3 = this.x;
                Paint paint = this.c;
                paint.setColor(i3);
                canvas.drawRoundRect(rectF, dp5, dp5, paint);
                float dp6 = AndroidUtilities.dp(6.0f);
                float[] fArr = this.l;
                float f3 = i < fArr.length ? fArr[i] : f;
                f = 0.0f;
                float max2 = Math.max(dp6, Math.max(0.0f, ((this.n[i] - f3) * this.s) + f3) * max);
                if (z) {
                    rectF.left = rectF.right - Math.min(max2, max);
                } else {
                    rectF.right = Math.min(max2, max) + rectF.left;
                }
                paint.setColor(i == 0 ? this.y : this.z);
                canvas.drawRoundRect(rectF, dp5, dp5, paint);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int m;
        int length = this.e.length;
        int size = View.MeasureSpec.getSize(i);
        if (length == 0) {
            m = 0;
        } else {
            m = xu0.m(length, 1, AndroidUtilities.dp(8.0f), AndroidUtilities.dp(16.0f) * length);
        }
        setMeasuredDimension(size, m);
    }
}
