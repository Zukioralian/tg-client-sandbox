package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

public final class zg4 extends View implements NotificationCenter.NotificationCenterDelegate {
    public final Theme.ResourcesProvider a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    public final RectF f;
    private final Path h;
    public final AnimatedFloat l;
    public final String n;
    public final String p;
    public final String r;
    public final String s;
    public String t;
    public yg4 v;
    public yg4 w;
    public int x;
    public int y;

    public zg4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new Paint(1);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new Path();
        this.l = new AnimatedFloat(this, 0L, 360L, CubicBezierInterpolator.EASE_OUT_QUINT);
        this.a = resourcesProvider;
        this.n = LocaleController.getString(R.string.FontSizePreviewName);
        this.p = LocaleController.getString(R.string.FontSizePreviewLine1);
        this.r = LocaleController.getString(R.string.FontSizePreviewLine2);
        this.s = LocaleController.getInstance().getFormatterDay().format(System.currentTimeMillis());
        paint.setColor(Theme.getColor(Theme.key_chat_inBubble, resourcesProvider));
        paint2.setColor(Theme.getColor(Theme.key_chat_outBubble, resourcesProvider));
        yg4 yg4Var = this.v;
        if (yg4Var != null) {
            yg4Var.f();
        }
        yg4 yg4Var2 = this.w;
        if (yg4Var2 != null) {
            yg4Var2.f();
        }
        invalidate();
    }

    public final void a(String str, boolean z) {
        if (TextUtils.equals(this.t, str) && this.w != null) {
            return;
        }
        this.t = str;
        yg4 yg4Var = new yg4(this, bh4.c(str, false), bh4.c(str, true));
        yg4 yg4Var2 = (!z || this.w == null) ? null : this.w;
        this.v = yg4Var2;
        this.w = yg4Var;
        this.l.set(yg4Var2 == null ? 1.0f : 0.0f, true);
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.emojiLoaded) {
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.emojiLoaded);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.emojiLoaded);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(Theme.key_windowBackgroundGray, resourcesProvider);
        Paint paint = this.d;
        paint.setColor(color);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, measuredHeight, paint);
        float dp = AndroidUtilities.dp(16.0f);
        float dp2 = AndroidUtilities.dp(8.0f);
        RectF rectF = this.e;
        rectF.set(dp, dp2, measuredWidth - AndroidUtilities.dp(16.0f), measuredHeight - AndroidUtilities.dp(8.0f));
        if (this.x != measuredWidth || this.y != measuredHeight) {
            this.x = measuredWidth;
            this.y = measuredHeight;
            this.h.rewind();
            this.h.addRoundRect(rectF, AndroidUtilities.dpf2(16.0f), AndroidUtilities.dpf2(16.0f), Path.Direction.CW);
        }
        canvas.save();
        canvas.clipPath(this.h);
        Drawable cachedWallpaperNonBlocking = Theme.getCachedWallpaperNonBlocking();
        if ((cachedWallpaperNonBlocking instanceof ColorDrawable) || (cachedWallpaperNonBlocking instanceof GradientDrawable) || (cachedWallpaperNonBlocking instanceof MotionBackgroundDrawable)) {
            cachedWallpaperNonBlocking.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            cachedWallpaperNonBlocking.draw(canvas);
        } else if ((cachedWallpaperNonBlocking instanceof BitmapDrawable) && cachedWallpaperNonBlocking.getIntrinsicWidth() > 0 && cachedWallpaperNonBlocking.getIntrinsicHeight() > 0) {
            canvas.save();
            if (((BitmapDrawable) cachedWallpaperNonBlocking).getTileModeX() == Shader.TileMode.REPEAT) {
                float f = 2.0f / getResources().getDisplayMetrics().density;
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(f, f);
                cachedWallpaperNonBlocking.setBounds(0, 0, (int) Math.ceil(rectF.width() / f), (int) Math.ceil(rectF.height() / f));
            } else {
                float max = Math.max(rectF.width() / cachedWallpaperNonBlocking.getIntrinsicWidth(), rectF.height() / cachedWallpaperNonBlocking.getIntrinsicHeight());
                int ceil = (int) Math.ceil(cachedWallpaperNonBlocking.getIntrinsicWidth() * max);
                int ceil2 = (int) Math.ceil(cachedWallpaperNonBlocking.getIntrinsicHeight() * max);
                int centerX = (int) (rectF.centerX() - (ceil / 2.0f));
                int centerY = (int) (rectF.centerY() - (ceil2 / 2.0f));
                cachedWallpaperNonBlocking.setBounds(centerX, centerY, ceil + centerX, ceil2 + centerY);
            }
            cachedWallpaperNonBlocking.draw(canvas);
            canvas.restore();
        } else {
            paint.setColor(Theme.getColor(Theme.key_chat_wallpaper, resourcesProvider));
            canvas.drawRect(rectF, paint);
        }
        yg4 yg4Var = this.w;
        if (yg4Var != null) {
            int width = (int) (rectF.width() * 0.8f);
            yg4Var.d(width);
            float f2 = this.v == null ? 1.0f : this.l.set(1.0f);
            yg4 yg4Var2 = this.v;
            yg4 yg4Var3 = yg4Var2 != null ? yg4Var2 : yg4Var;
            if (yg4Var2 != null) {
                yg4Var2.d(width);
            }
            float lerp = AndroidUtilities.lerp(yg4Var3.o, yg4Var.o, f2);
            float lerp2 = AndroidUtilities.lerp(yg4Var3.p, yg4Var.p, f2);
            float lerp3 = AndroidUtilities.lerp(yg4Var3.q, yg4Var.q, f2);
            float lerp4 = AndroidUtilities.lerp(yg4Var3.r, yg4Var.r, f2);
            float centerY2 = rectF.centerY() - (((AndroidUtilities.dp(6.0f) + lerp2) + lerp4) / 2.0f);
            float min = Math.min(AndroidUtilities.dp(SharedConfig.bubbleRadius), Math.min(lerp2, lerp4) / 2.0f);
            boolean z = LocaleController.isRTL;
            float dp3 = z ? (rectF.right - AndroidUtilities.dp(10.0f)) - lerp : rectF.left + AndroidUtilities.dp(10.0f);
            float f3 = lerp + dp3;
            float f4 = lerp2 + centerY2;
            RectF rectF2 = this.f;
            rectF2.set(dp3, centerY2, f3, f4);
            canvas.drawRoundRect(rectF2, min, min, this.b);
            if (yg4Var3 != yg4Var) {
                yg4Var3.a(canvas, rectF2, 1.0f - f2);
            }
            yg4Var.a(canvas, rectF2, f2);
            float dp4 = f4 + AndroidUtilities.dp(6.0f);
            float dp5 = z ? rectF.left + AndroidUtilities.dp(10.0f) : (rectF.right - AndroidUtilities.dp(10.0f)) - lerp3;
            rectF2.set(dp5, dp4, lerp3 + dp5, lerp4 + dp4);
            canvas.drawRoundRect(rectF2, min, min, this.c);
            if (yg4Var3 != yg4Var) {
                yg4Var3.b(canvas, rectF2, 1.0f - f2);
            }
            yg4Var.b(canvas, rectF2, f2);
            if (this.v != null && f2 >= 1.0f) {
                this.v = null;
            }
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), AndroidUtilities.dp(176.0f));
    }
}
