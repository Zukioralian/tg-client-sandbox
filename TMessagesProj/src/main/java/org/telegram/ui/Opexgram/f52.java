package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;

public final class f52 extends Drawable {
    public static final float[] i = {0.55f, 0.3f, 0.14f};
    public static final WeakHashMap j = new WeakHashMap();
    public final WeakReference a;
    public final ArrayList b = new ArrayList();
    public final Paint c;
    public final Matrix d;
    public final int[] e;
    public final mn1 f;
    public SweepGradient g;
    public boolean h;

    public f52(View view) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Matrix();
        this.e = new int[5];
        this.f = new mn1((Object) this, (byte) 25);
        this.a = new WeakReference(view);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        View view = (View) this.a.get();
        if (view == null || !this.h) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        float dp = AndroidUtilities.dp(10.0f);
        ArrayList arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e52 e52Var = (e52) arrayList.get(size);
            long j2 = e52Var.d;
            float f = e52Var.b;
            float f2 = e52Var.a;
            float f3 = (uptimeMillis - j2) / e52Var.e;
            if (f3 >= 1.0f) {
                arrayList.remove(size);
            } else {
                float f4 = 1.0f - f3;
                float f5 = (1.0f - ((f4 * f4) * f4)) * e52Var.c;
                float min = Math.min(1.0f, f3 / 0.05f) * 1.0f * f4 * f4;
                Matrix matrix = this.d;
                matrix.setRotate(f3 * 120.0f);
                matrix.postTranslate(f2, f);
                this.g.setLocalMatrix(matrix);
                SweepGradient sweepGradient = this.g;
                Paint paint = this.c;
                paint.setShader(sweepGradient);
                paint.setStrokeWidth(dp);
                for (int i2 = 0; i2 < 3; i2++) {
                    float f6 = f5 - (i2 * dp);
                    if (f6 > 0.0f) {
                        paint.setAlpha((int) (i[i2] * 255.0f * min));
                        canvas.drawCircle(f2, f, f6, paint);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            view.post(this.f);
        } else {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
