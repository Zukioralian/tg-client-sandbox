package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.Theme;

public final class hj4 extends View {
    public final Theme.ResourcesProvider a;
    public final Paint b;
    public final RectF c;
    public final r43 d;
    public int e;
    public int f;

    public hj4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new r43();
        this.a = resourcesProvider;
        this.e = Theme.getColor(Theme.key_player_progress, resourcesProvider);
        this.f = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        int i = this.f;
        Paint paint = this.b;
        paint.setColor(i);
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f), paint);
        float measuredWidth2 = getMeasuredWidth() / 2.0f;
        float measuredHeight2 = getMeasuredHeight() / 2.0f;
        int[] iArr = g73.a;
        float dpf2 = AndroidUtilities.dpf2(Math.max(2, Math.min(8, SharedConfig.md3MediaLoaderThickness)));
        float dpf22 = AndroidUtilities.dpf2(SharedConfig.md3MediaLoaderWave ? Math.max(1, Math.min(6, SharedConfig.md3MediaLoaderWaveHeight)) : 0.0f);
        float dpf23 = AndroidUtilities.dpf2(Math.max(8, Math.min(40, SharedConfig.md3MediaLoaderWaveLength)));
        float dp = ((AndroidUtilities.dp(56.0f) / 2.0f) - (dpf2 / 2.0f)) - dpf22;
        int i2 = this.e;
        r43 r43Var = this.d;
        r43Var.d = i2;
        r43Var.e = dpf2;
        r43Var.f = 1.0f;
        r43Var.j = AndroidUtilities.dpf2(Math.max(0, Math.min(10, SharedConfig.md3MediaLoaderGap)));
        float b = wu8.b(SystemClock.elapsedRealtime(), AndroidUtilities.dpf2(Math.max(0, Math.min(60, SharedConfig.md3MediaLoaderWaveSpeed))), dpf23);
        r43Var.g = dpf22;
        r43Var.h = dpf23;
        r43Var.i = b;
        this.d.a(canvas, measuredWidth2, measuredHeight2, dp, 0.62f);
        if (SharedConfig.md3MediaLoaderDot) {
            float dpf24 = AndroidUtilities.dpf2(4.0f);
            rectF.set(measuredWidth2 - dpf24, measuredHeight2 - dpf24, measuredWidth2 + dpf24, measuredHeight2 + dpf24);
            paint.setColor(this.e);
            canvas.drawRoundRect(rectF, AndroidUtilities.dpf2(2.5f), AndroidUtilities.dpf2(2.5f), paint);
        }
        if (!SharedConfig.md3MediaLoaderWave || Math.max(0, Math.min(60, SharedConfig.md3MediaLoaderWaveSpeed)) <= 0.0f) {
            return;
        }
        postInvalidateOnAnimation();
    }
}
