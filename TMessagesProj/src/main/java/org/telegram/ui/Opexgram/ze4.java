package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;

public final class ze4 extends View implements Theme.Colorable {
    public static final float[][] t = {new float[]{1.0f, 0.0f, 0.0f, 38.0f, 3.0f, 19.0f}, new float[]{0.0f, 1.0f, 0.0f, 44.0f, 2.0f, 14.0f}, new float[]{0.0f, 0.0f, 1.0f, 40.0f, 2.0f, 20.0f}};
    public final Theme.ResourcesProvider a;
    public final Paint b;
    public final TextPaint c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final g53[] h;
    public final Drawable l;
    public final Drawable n;
    public final Drawable p;
    public int r;
    public long s;

    public ze4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
        this.h = new g53[6];
        this.r = -1;
        this.a = resourcesProvider;
        int i = 0;
        while (true) {
            g53[] g53VarArr = this.h;
            if (i >= g53VarArr.length) {
                this.l = context.getResources().getDrawable(R.drawable.input_smile).mutate();
                this.n = context.getResources().getDrawable(R.drawable.msg_input_attach2).mutate();
                this.p = context.getResources().getDrawable(R.drawable.input_mic).mutate();
                this.c.setTextSize(AndroidUtilities.dp(15.0f));
                updateColors();
                return;
            }
            g53VarArr[i] = new g53(380.0f, 0.8f, 0.002f);
            i++;
        }
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2) {
        float intrinsicWidth = drawable.getIntrinsicWidth() / 2.0f;
        float intrinsicHeight = drawable.getIntrinsicHeight() / 2.0f;
        drawable.setBounds(Math.round(f - intrinsicWidth), Math.round(f2 - intrinsicHeight), Math.round(f + intrinsicWidth), Math.round(f2 + intrinsicHeight));
        drawable.draw(canvas);
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4) {
        if (f3 <= 0.0f) {
            return;
        }
        RectF rectF = this.e;
        rectF.set(c(f, f3), f2, d(f, f3), f2 + f4);
        float f5 = f4 / 2.0f;
        canvas.drawRoundRect(rectF, f5, f5, this.b);
    }

    public final float c(float f, float f2) {
        return LocaleController.isRTL ? (getMeasuredWidth() - f) - f2 : f;
    }

    public final float d(float f, float f2) {
        return LocaleController.isRTL ? getMeasuredWidth() - f : f + f2;
    }

    public final void e(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        this.e.set(c(f, f5), f2, d(f, f5), f4);
    }

    public final void f(float f, int i) {
        Paint paint = this.b;
        paint.setColor(i);
        paint.setAlpha((int) (Math.min(1.0f, Math.max(0.0f, f)) * Color.alpha(i)));
    }

    public final float g(int i) {
        return this.h[i].d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        boolean z;
        RectF rectF;
        float f2;
        Paint paint2;
        float f3;
        float f4;
        float f5;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        int i = Theme.key_windowBackgroundGray;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        Paint paint3 = this.b;
        paint3.setColor(color);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, measuredHeight, paint3);
        RectF rectF2 = this.d;
        rectF2.set(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(10.0f), measuredWidth - AndroidUtilities.dp(16.0f), measuredHeight - AndroidUtilities.dp(10.0f));
        canvas.save();
        this.f.rewind();
        this.f.addRoundRect(rectF2, AndroidUtilities.dpf2(14.0f), AndroidUtilities.dpf2(14.0f), Path.Direction.CW);
        canvas.clipPath(this.f);
        int color2 = Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider);
        if (Color.alpha(color2) != 255) {
            color2 = cw0.k(color2, Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider));
        }
        paint3.setColor(color2);
        canvas.drawRect(rectF2, paint3);
        float dp = rectF2.left + AndroidUtilities.dp(10.0f);
        float dp2 = rectF2.right - AndroidUtilities.dp(10.0f);
        float width = rectF2.width() - AndroidUtilities.dp(20.0f);
        float f6 = width * 0.58f;
        float f7 = width * 0.46f;
        float dp3 = rectF2.top + AndroidUtilities.dp(12.0f);
        f(1.0f, Theme.getColor(Theme.key_chat_inBubble, resourcesProvider));
        float dp4 = AndroidUtilities.dp(38.0f);
        RectF rectF3 = this.e;
        rectF3.set(c(dp, f6), dp3, d(dp, f6), dp3 + dp4);
        float dpf2 = AndroidUtilities.dpf2(12.0f);
        aa4 aa4Var = eh5.a;
        float min = Math.min(dpf2, Math.min(Math.abs(f6), Math.abs(dp4)) / 2.0f);
        canvas.drawRoundRect(rectF3, min, min, paint3);
        f(0.28f, Theme.getColor(Theme.key_chat_messageTextIn, resourcesProvider));
        b(canvas, AndroidUtilities.dp(12.0f) + dp, AndroidUtilities.dp(13.0f) + dp3, f6 - AndroidUtilities.dp(30.0f), AndroidUtilities.dpf2(5.0f));
        b(canvas, dp + AndroidUtilities.dp(12.0f), dp3 + AndroidUtilities.dp(23.0f), (f6 - AndroidUtilities.dp(24.0f)) * 0.55f, AndroidUtilities.dpf2(5.0f));
        float dp5 = dp3 + AndroidUtilities.dp(46.0f);
        f(1.0f, Theme.getColor(Theme.key_chat_outBubble, resourcesProvider));
        float f8 = dp2 - f7;
        float dp6 = AndroidUtilities.dp(28.0f);
        rectF3.set(c(f8, f7), dp5, d(f8, f7), dp5 + dp6);
        float min2 = Math.min(AndroidUtilities.dpf2(12.0f), Math.min(Math.abs(f7), Math.abs(dp6)) / 2.0f);
        canvas.drawRoundRect(rectF3, min2, min2, paint3);
        f(0.28f, Theme.getColor(Theme.key_chat_messageTextOut, resourcesProvider));
        b(canvas, f8 + AndroidUtilities.dp(12.0f), AndroidUtilities.dp(12.0f) + dp5, f7 - AndroidUtilities.dp(34.0f), AndroidUtilities.dpf2(5.0f));
        if (this.r < 0) {
            paint = paint3;
            f = 0.0f;
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            paint = paint3;
            long previousTime = this.s;
            float f9 = previousTime == 0 ? 0.0f : (elapsedRealtime - previousTime) / 1000.0f;
            this.s = elapsedRealtime;
            float[][] fArr = t;
            g53[] g53VarArr = this.h;
            if (f9 > 0.0f) {
                z = true;
                f = 0.0f;
                for (int i2 = 0; i2 < g53VarArr.length; i2++) {
                    g53VarArr[i2].g(fArr[this.r][i2], f9, true);
                    z &= g53VarArr[i2].b();
                }
            } else {
                f = 0.0f;
                z = true;
                for (int i3 = 0; i3 < g53VarArr.length; i3++) {
                    z &= g53VarArr[i3].d == fArr[this.r][i3];
                }
            }
            if (z) {
                this.s = 0L;
            } else {
                invalidate();
            }
        }
        float dp7 = rectF2.bottom - AndroidUtilities.dp(10.0f);
        float dp8 = dp7 - AndroidUtilities.dp(48.0f);
        float dp9 = rectF2.left + AndroidUtilities.dp(10.0f);
        float dp10 = rectF2.right - AndroidUtilities.dp(10.0f);
        float g = g(0);
        float g2 = g(1);
        float g3 = g(2);
        float dpf22 = AndroidUtilities.dpf2(2.0f);
        float dp11 = dp10 - AndroidUtilities.dp(48.0f);
        float f10 = (dp8 + dp7) / 2.0f;
        Paint paint4 = paint;
        float dpf23 = AndroidUtilities.dpf2(g(3));
        float dpf24 = AndroidUtilities.dpf2(g(4));
        float f11 = dpf23 / 2.0f;
        float min3 = Math.min(AndroidUtilities.dpf2(g(5)), f11);
        float f12 = dp10 - dpf24;
        float f13 = f12 - dpf23;
        if (g > 0.01f) {
            rectF = rectF2;
            float dpf25 = AndroidUtilities.dpf2(22.0f);
            aa4 aa4Var2 = eh5.a;
            f2 = f10;
            float b = xl4.b(dpf25, 2);
            e(dp9, dp8, dp10, dp7);
            f(g, Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider));
            paint2 = paint4;
            canvas.drawRoundRect(rectF3, b, b, paint2);
        } else {
            rectF = rectF2;
            f2 = f10;
            paint2 = paint4;
        }
        int g4 = q43.g(resourcesProvider);
        if (g2 > 0.01f) {
            f5 = 6.0f;
            f4 = dp9;
            f3 = dp7;
            e(dp9 + dpf22, dp8 + dpf22, f13 - AndroidUtilities.dpf2(6.0f), f3 - dpf22);
            f(g2, g4);
            canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint2);
        } else {
            f3 = dp7;
            f4 = dp9;
            f5 = 6.0f;
        }
        if (g3 > 0.01f) {
            float dpf26 = (AndroidUtilities.dpf2(48.0f) / 2.0f) - dpf22;
            f(g3, g4);
            float f14 = dp8 + dpf22;
            float f15 = f3 - dpf22;
            e(f4 + dpf22, f14, (f4 + AndroidUtilities.dp(48.0f)) - dpf22, f15);
            canvas.drawRoundRect(rectF3, dpf26, dpf26, paint2);
            e((dp11 - AndroidUtilities.dp(48.0f)) + dpf22, f14, dp11 - dpf22, f15);
            canvas.drawRoundRect(rectF3, dpf26, dpf26, paint2);
        }
        e(f13, f2 - f11, f12, f2 + f11);
        f(1.0f, Theme.getColor(Theme.key_chat_messagePanelSend, resourcesProvider));
        canvas.drawRoundRect(rectF3, min3, min3, paint2);
        float f16 = f2;
        a(canvas, this.p, rectF3.centerX(), f16);
        float dp12 = (AndroidUtilities.dp(48.0f) / 2.0f) + f4;
        if (LocaleController.isRTL) {
            dp12 = getMeasuredWidth() - dp12;
        }
        a(canvas, this.l, dp12, f16);
        float dp13 = dp11 - (AndroidUtilities.dp(48.0f) / 2.0f);
        if (LocaleController.isRTL) {
            dp13 = getMeasuredWidth() - dp13;
        }
        a(canvas, this.n, dp13, f16);
        float B = x93.B(5.0f, g3, f4 + AndroidUtilities.dp(52.0f));
        String string = LocaleController.getString(R.string.TypeMessage);
        float dp14 = ((dp11 - AndroidUtilities.dp(48.0f)) - AndroidUtilities.dp(f5)) - B;
        if (dp14 > f) {
            canvas.save();
            canvas.clipRect(c(B, dp14), dp8, d(B, dp14), f3);
            boolean z2 = LocaleController.isRTL;
            TextPaint textPaint = this.c;
            if (z2) {
                B = d(B, dp14) - textPaint.measureText(string);
            }
            canvas.drawText(string, B, f16 - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
            canvas.restore();
        }
        canvas.restore();
        float dpf27 = AndroidUtilities.dpf2(1.0f);
        rectF3.set(rectF);
        float f17 = dpf27 / 2.0f;
        rectF3.inset(f17, f17);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dpf27);
        paint2.setColor(Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider), 0.12f));
        canvas.drawRoundRect(rectF3, AndroidUtilities.dpf2(14.0f), AndroidUtilities.dpf2(14.0f), paint2);
        paint2.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), AndroidUtilities.dp(172.0f));
    }

    public void setStyle(int i) {
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        int i3 = 0;
        boolean z = i2 < 0;
        this.r = i;
        if (z) {
            while (true) {
                g53[] g53VarArr = this.h;
                if (i3 >= g53VarArr.length) {
                    break;
                }
                g53VarArr[i3].e(t[i][i3]);
                i3++;
            }
        }
        this.s = 0L;
        invalidate();
    }

    public final void updateColors() {
        int i = Theme.key_chat_messagePanelHint;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.c.setColor(Theme.getColor(i, resourcesProvider));
        int color = Theme.getColor(Theme.key_glass_defaultIcon, resourcesProvider);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.l.setColorFilter(new PorterDuffColorFilter(color, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(color, mode));
        this.p.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_chat_messagePanelVoicePressed, resourcesProvider), mode));
        invalidate();
    }
}
