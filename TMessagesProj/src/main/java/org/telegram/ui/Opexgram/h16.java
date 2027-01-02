package org.telegram.ui.Opexgram;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class h16 extends View implements Theme.Colorable {
    public long E;
    public float F;
    public String G;
    public String H;
    public float I;
    public int J;
    public int K;
    public String L;
    public String M;
    public final int[] N;
    public final String[] O;
    public final float[] P;
    public int Q;
    public float R;
    public ValueAnimator S;
    public int T;
    public int U;
    public int V;
    public int W;
    public final Theme.ResourcesProvider a;
    public int a0;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    private final Path l;
    public final float[] n;
    public final Drawable p;
    public int[] r;
    public long[][] s;
    public long[] t;
    public String[] v;
    public String[] w;
    public int[] x;
    public int[] y;
    public int[] z;

    public h16(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.f = textPaint3;
        this.h = new RectF();
        this.l = new Path();
        this.n = new float[8];
        this.r = new int[0];
        this.s = new long[0][];
        this.t = new long[0];
        this.v = new String[0];
        this.w = new String[0];
        this.x = new int[0];
        this.y = new int[0];
        this.z = new int[0];
        this.G = li7.a(-207693754275368L);
        this.H = li7.a(-207698049242664L);
        this.J = -1;
        this.K = -1;
        this.L = li7.a(-207702344209960L);
        this.M = li7.a(-207706639177256L);
        this.N = new int[2];
        this.O = new String[2];
        this.P = new float[2];
        this.R = 1.0f;
        this.a = resourcesProvider;
        textPaint.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint2.setTextSize(AndroidUtilities.dp(22.0f));
        textPaint2.setTypeface(AndroidUtilities.bold());
        textPaint3.setTextSize(AndroidUtilities.dp(12.0f));
        textPaint3.setTypeface(AndroidUtilities.bold());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(AndroidUtilities.dpf2(1.5f));
        this.p = context.getDrawable(org.telegram.messenger.R.drawable.star_small_inner).mutate();
        updateColors();
    }

    public final float a(int i) {
        float z = rq5.z(i, 0.5f, c(), AndroidUtilities.dp(16.0f));
        return LocaleController.isRTL ? getWidth() - z : z;
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public final void b(int i) {
        this.J = i;
        this.Q = 0;
        if (i < 0 || i >= this.t.length) {
            this.L = li7.a(-207719524079144L);
            this.M = li7.a(-207723819046440L);
            return;
        }
        String[] strArr = this.v;
        this.L = i < strArr.length ? strArr[i] : li7.a(-207728114013736L);
        this.M = LocaleController.formatNumber(this.t[i], ' ');
        int[] iArr = this.N;
        Arrays.fill(iArr, -1);
        int[] iArr2 = this.r;
        int length = iArr2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            int i3 = iArr2[i2];
            long j = this.s[i3][i];
            if (j > 0) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = iArr[i4];
                    if (i5 < 0 || j > this.s[i5][i]) {
                        for (int i6 = 1; i6 > i4; i6--) {
                            iArr[i6] = iArr[i6 - 1];
                        }
                        iArr[i4] = i3;
                    }
                }
            }
            i2++;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            int i8 = iArr[i7];
            if (i8 < 0) {
                break;
            }
            String formatNumber = LocaleController.formatNumber(this.s[i8][i], ' ');
            this.O[i7] = formatNumber;
            this.P[i7] = this.f.measureText(formatNumber);
            this.Q++;
        }
        setContentDescription(((Object) this.L) + li7.a(-207732408981032L) + this.M);
        invalidate();
    }

    public final float c() {
        return (getWidth() - (AndroidUtilities.dp(16.0f) * 2.0f)) / Math.max(1, this.t.length);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.S = null;
        }
        this.R = 1.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        int i;
        Paint paint;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float y;
        float f7;
        Paint paint2;
        int length = this.t.length;
        if (length == 0 || this.x.length == 0) {
            return;
        }
        float width = getWidth();
        float dp = AndroidUtilities.dp(16.0f);
        float dp2 = width - AndroidUtilities.dp(16.0f);
        boolean z2 = LocaleController.isRTL;
        float dp3 = (AndroidUtilities.dp(22.0f) / 2.0f) + AndroidUtilities.dp(16.0f);
        int i2 = this.U;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        textPaint.setTextAlign(z2 ? Paint.Align.RIGHT : Paint.Align.LEFT);
        String str = this.L;
        Canvas canvas2 = canvas;
        canvas2.drawText((CharSequence) str, 0, str.length(), z2 ? dp2 : dp, (AndroidUtilities.dp(12.0f) * 0.36f) + dp3, (Paint) textPaint);
        float dp4 = this.I + (AndroidUtilities.dp(10.0f) << 1);
        float f8 = z2 ? dp : dp2 - dp4;
        float dp5 = dp3 - (AndroidUtilities.dp(22.0f) / 2.0f);
        float f9 = z2 ? dp4 + dp : dp2;
        RectF rectF = this.h;
        rectF.set(f8, dp5, f9, (AndroidUtilities.dp(22.0f) / 2.0f) + dp3);
        int i3 = this.W;
        Paint paint3 = this.b;
        paint3.setColor(i3);
        canvas2.drawRoundRect(rectF, AndroidUtilities.dp(11.0f), AndroidUtilities.dp(11.0f), paint3);
        textPaint.setTextAlign(Paint.Align.CENTER);
        String str2 = this.H;
        float dp6 = (AndroidUtilities.dp(12.0f) * 0.36f) + dp3;
        Paint paint4 = paint3;
        canvas2.drawText((CharSequence) str2, 0, str2.length(), rectF.centerX(), dp6, (Paint) textPaint);
        float dp7 = (AndroidUtilities.dp(30.0f) / 2.0f) + AndroidUtilities.dp(42.0f);
        if (this.J >= 0) {
            int dp8 = AndroidUtilities.dp(20.0f);
            String str3 = this.M;
            TextPaint textPaint2 = this.e;
            float measureText = textPaint2.measureText(str3);
            int i4 = (int) (z2 ? dp2 - dp8 : dp);
            float f10 = dp8;
            float f11 = f10 / 2.0f;
            f = 2.0f;
            int i5 = (int) (dp7 + f11);
            z = z2;
            Drawable drawable = this.p;
            drawable.setBounds(i4, (int) (dp7 - f11), dp8 + i4, i5);
            drawable.draw(canvas2);
            textPaint2.setTextAlign(Paint.Align.LEFT);
            canvas2.drawText(this.M, z ? ((dp2 - f10) - AndroidUtilities.dp(6.0f)) - measureText : AndroidUtilities.dp(6.0f) + f10 + dp, (AndroidUtilities.dp(22.0f) * 0.36f) + dp7, textPaint2);
            float f12 = z ? dp : dp2;
            for (int i6 = 0; i6 < this.Q; i6++) {
                int i7 = this.N[i6];
                float dp9 = AndroidUtilities.dp(6.0f) + AndroidUtilities.dp(7.0f) + (AndroidUtilities.dp(8.0f) << 1) + this.P[i6];
                if (!z) {
                    f12 -= dp9;
                }
                rectF.set(f12, dp7 - (AndroidUtilities.dp(24.0f) / 2.0f), dp9 + f12, (AndroidUtilities.dp(24.0f) / 2.0f) + dp7);
                paint4.setColor(this.y[i7]);
                canvas2.drawRoundRect(rectF, AndroidUtilities.dp(24.0f) / 2.0f, AndroidUtilities.dp(24.0f) / 2.0f, paint4);
                paint4.setColor(this.x[i7]);
                float dp10 = (AndroidUtilities.dp(7.0f) / 2.0f) + rectF.left + AndroidUtilities.dp(8.0f);
                canvas2.drawCircle(dp10, dp7, AndroidUtilities.dp(7.0f) / 2.0f, paint4);
                int i8 = this.z[i7];
                TextPaint textPaint3 = this.f;
                textPaint3.setColor(i8);
                canvas2.drawText(this.O[i6], (AndroidUtilities.dp(7.0f) / 2.0f) + dp10 + AndroidUtilities.dp(6.0f), (AndroidUtilities.dp(12.0f) * 0.36f) + dp7, textPaint3);
                f12 = z ? rectF.right + AndroidUtilities.dp(6.0f) : rectF.left - AndroidUtilities.dp(6.0f);
            }
        } else {
            z = z2;
            f = 2.0f;
        }
        float f13 = 140.0f;
        float dp11 = AndroidUtilities.dp(84.0f) + AndroidUtilities.dp(140.0f);
        float max = Math.max(1.0f, Math.min(AndroidUtilities.dp(28.0f), c() - AndroidUtilities.dp(length > 20 ? f : 4.0f)));
        float f14 = max / f;
        float min = Math.min(f14, AndroidUtilities.dp(8.0f));
        float min2 = Math.min(f14, AndroidUtilities.dp(3.0f));
        float dpf2 = AndroidUtilities.dpf2(1.5f);
        int i9 = 0;
        while (i9 < length) {
            float a = a(i9) - f14;
            if (this.t[i9] > 0) {
                Paint paint5 = paint4;
                f2 = 4.0f;
                if (this.E <= 0) {
                    i = i9;
                    paint = paint5;
                } else {
                    f4 = f13;
                    float f15 = dp11;
                    float max2 = Math.max(AndroidUtilities.dp(6.0f), (this.t[i9] / this.E) * AndroidUtilities.dp(f4)) * this.R;
                    if (max2 <= 0.0f) {
                        f6 = min2;
                        i = i9;
                        paint = paint5;
                        f5 = f15;
                        f3 = f14;
                    } else {
                        f6 = min2;
                        float f16 = a + max;
                        f5 = f15;
                        rectF.set(a, f15 - max2, f16, f5);
                        float[] fArr = this.n;
                        fArr[3] = min;
                        fArr[2] = min;
                        fArr[1] = min;
                        fArr[0] = min;
                        fArr[7] = f6;
                        fArr[6] = f6;
                        fArr[5] = f6;
                        fArr[4] = f6;
                        f3 = f14;
                        this.l.rewind();
                        float f17 = a;
                        this.l.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.l);
                        int i10 = this.J;
                        float f18 = (i10 < 0 || i10 == i9) ? 1.0f : 0.45f;
                        int[] iArr = this.r;
                        int length2 = iArr.length;
                        float f19 = f18;
                        float f20 = f5;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length2) {
                            int[] iArr2 = iArr;
                            int i13 = iArr2[i11];
                            int i14 = length2;
                            float f21 = f16;
                            int i15 = i9;
                            long j = this.s[i13][i15];
                            if (j <= 0) {
                                y = f20;
                                paint2 = paint5;
                                f7 = f17;
                                f16 = f21;
                            } else {
                                Paint paint6 = paint5;
                                y = rq5.y((float) j, (float) this.t[i15], max2, f20);
                                paint6.setColor(this.x[i13]);
                                int i16 = this.K;
                                paint6.setAlpha((int) (((i16 < 0 || i16 == i13) ? f19 : 0.18f * f19) * 255.0f));
                                if (i12 != 0) {
                                    f20 -= dpf2;
                                }
                                f7 = f17;
                                f16 = f21;
                                canvas.drawRect(f7, y, f16, f20, paint6);
                                paint2 = paint6;
                                i12++;
                            }
                            i11++;
                            f17 = f7;
                            f20 = y;
                            paint5 = paint2;
                            iArr = iArr2;
                            length2 = i14;
                            i9 = i15;
                        }
                        canvas2 = canvas;
                        i = i9;
                        paint = paint5;
                        canvas2.restore();
                    }
                    min2 = f6;
                    dp11 = f5;
                    f13 = f4;
                    paint4 = paint;
                    i9 = i + 1;
                    f14 = f3;
                }
            } else {
                i = i9;
                paint = paint4;
                f2 = 4.0f;
            }
            f3 = f14;
            f6 = min2;
            f4 = f13;
            f5 = dp11;
            rectF.set(a, f5 - AndroidUtilities.dp(f2), a + max, f5);
            paint.setColor(this.V);
            canvas2.drawRoundRect(rectF, f6, f6, paint);
            min2 = f6;
            dp11 = f5;
            f13 = f4;
            paint4 = paint;
            i9 = i + 1;
            f14 = f3;
        }
        float f22 = f13;
        Paint paint7 = paint4;
        float f23 = dp11;
        long j2 = this.E;
        if (j2 > 0) {
            float f24 = this.F;
            if (f24 > 0.0f) {
                float dp12 = f23 - (((f24 / j2) * AndroidUtilities.dp(f22)) * this.R);
                float dp13 = AndroidUtilities.dp(4.0f) + AndroidUtilities.dp(4.0f);
                float f25 = dp;
                while (f25 < dp2) {
                    canvas2.drawLine(f25, dp12, Math.min(dp2, AndroidUtilities.dp(4.0f) + f25), dp12, this.c);
                    f25 += dp13;
                    paint7 = paint7;
                }
                Paint paint8 = paint7;
                float measureText2 = textPaint.measureText(this.G);
                float dp14 = z ? dp : (dp2 - measureText2) - AndroidUtilities.dp(4.0f);
                rectF.set(dp14 - AndroidUtilities.dp(4.0f), dp12 - AndroidUtilities.dp(16.0f), measureText2 + dp14 + AndroidUtilities.dp(4.0f), dp12 - AndroidUtilities.dp(f));
                paint8.setColor(this.a0);
                canvas2.drawRoundRect(rectF, AndroidUtilities.dp(4.0f), AndroidUtilities.dp(4.0f), paint8);
                textPaint.setTextAlign(Paint.Align.LEFT);
                textPaint.setColor(this.U);
                canvas2.drawText(this.G, dp14, dp12 - AndroidUtilities.dp(5.0f), textPaint);
            }
        }
        float dp15 = (AndroidUtilities.dp(14.0f) * 0.8f) + f23 + AndroidUtilities.dp(8.0f);
        textPaint.setColor(this.U);
        int i17 = 0;
        while (true) {
            String[] strArr = this.w;
            if (i17 >= strArr.length) {
                return;
            }
            String str4 = strArr[i17];
            if (!TextUtils.isEmpty(str4) && i17 < length) {
                float measureText3 = textPaint.measureText(str4);
                float max3 = Math.max(dp, Math.min(dp2 - measureText3, a(i17) - (measureText3 / f)));
                textPaint.setTextAlign(Paint.Align.LEFT);
                canvas2.drawText(str4, max3, dp15, textPaint);
            }
            i17++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), AndroidUtilities.dp(262.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int max;
        int actionMasked = motionEvent.getActionMasked();
        float dp = AndroidUtilities.dp(84.0f) - AndroidUtilities.dp(12.0f);
        if (actionMasked == 0) {
            if (motionEvent.getY() < dp) {
                return false;
            }
        } else {
            if (actionMasked != 1 && actionMasked != 2) {
                return super.onTouchEvent(motionEvent);
            }
            float x = motionEvent.getX();
            int length = this.t.length;
            if (length == 0) {
                max = -1;
            } else {
                float dp2 = x - AndroidUtilities.dp(16.0f);
                if (LocaleController.isRTL) {
                    dp2 = (getWidth() - AndroidUtilities.dp(16.0f)) - x;
                }
                max = Math.max(0, Math.min(length - 1, (int) (dp2 / c())));
            }
            if (max >= 0 && max != this.J && this.t[max] > 0) {
                AndroidUtilities.vibrateCursor(this);
                b(max);
            }
        }
        return true;
    }

    public void setHighlight(int i) {
        if (this.K != i) {
            this.K = i;
            invalidate();
        }
    }

    public final void updateColors() {
        int i = Theme.key_windowBackgroundWhiteBlackText;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.T = Theme.getColor(i, resourcesProvider);
        this.U = i16.c(resourcesProvider);
        int i2 = Theme.key_windowBackgroundWhite;
        this.V = cw0.f(0.08f, Theme.getColor(i2, resourcesProvider), Theme.getColor(i, resourcesProvider));
        this.W = cw0.f(0.05f, Theme.getColor(i2, resourcesProvider), Theme.getColor(i, resourcesProvider));
        this.a0 = Theme.getColor(i2, resourcesProvider);
        this.x = new int[9];
        this.y = new int[9];
        this.z = new int[9];
        int i3 = 0;
        while (true) {
            int[] iArr = this.x;
            if (i3 >= iArr.length) {
                this.c.setColor(this.U);
                this.e.setColor(this.T);
                invalidate();
                return;
            } else {
                iArr[i3] = b56.a(i3, resourcesProvider);
                this.y[i3] = i16.b(this.x[i3], resourcesProvider);
                this.z[i3] = i16.d(this.x[i3], resourcesProvider);
                i3++;
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }
}
