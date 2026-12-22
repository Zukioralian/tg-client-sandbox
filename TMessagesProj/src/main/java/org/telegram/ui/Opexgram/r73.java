package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

public abstract class r73 extends Drawable {
    public final Paint a = new Paint(1);
    public final RectF b = new RectF();
    final Path c = new Path();
    public final float[] d = new float[8];
    public int e = 255;
    public float f = 1.0f;

    public final void a(Canvas canvas, RectF rectF, int i, float f, float f2) {
        float[] fArr = this.d;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[7] = f2;
        fArr[6] = f2;
        fArr[5] = f2;
        fArr[4] = f2;
        this.c.rewind();
        this.c.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.a;
        paint.setColor(i);
        paint.setAlpha((int) ((this.e / 255.0f) * Color.alpha(i) * this.f));
        canvas.drawPath(this.c, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.e != i) {
            this.e = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
