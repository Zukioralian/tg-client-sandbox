package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;

public final class bj4 {
    public ColorMatrixColorFilter f;
    public final Paint a = new Paint(3);
    public final RectF b = new RectF();
    public final PorterDuffXfermode c = new PorterDuffXfermode(PorterDuff.Mode.ADD);
    public final ColorMatrix d = new ColorMatrix();
    public final ColorMatrix e = new ColorMatrix();
    public float g = Float.NaN;
    public float h = Float.NaN;

    public final void a(Canvas canvas, Bitmap bitmap, RectF rectF, float f) {
        if (f <= 0.0f || bitmap.isRecycled()) {
            return;
        }
        int max = Math.max(0, Math.min(255, Math.round(f * 255.0f)));
        Paint paint = this.a;
        paint.setAlpha(max);
        paint.setColorFilter(this.f);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
    }

    public final void b(Canvas canvas, Bitmap bitmap, float f, float f2, float f3) {
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return;
        }
        float max = Math.max(f / bitmap.getWidth(), f2 / bitmap.getHeight()) * 1.06f;
        float width = bitmap.getWidth() * max;
        float height = bitmap.getHeight() * max;
        RectF rectF = this.b;
        rectF.set((f - width) / 2.0f, (f2 - height) / 2.0f, (f + width) / 2.0f, (f2 + height) / 2.0f);
        a(canvas, bitmap, rectF, f3);
    }

    public final void c(float f, float f2) {
        if (f == this.g && f2 == this.h) {
            return;
        }
        this.g = f;
        this.h = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.f = null;
            return;
        }
        ColorMatrix colorMatrix = this.d;
        colorMatrix.setSaturation(f);
        if (f2 != 1.0f) {
            ColorMatrix colorMatrix2 = this.e;
            colorMatrix2.setScale(f2, f2, f2, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
        }
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }
}
