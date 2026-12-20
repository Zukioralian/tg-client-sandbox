package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.spoilers.SpoilerEffect;

public final class c75 {
    public final Matrix a = new Matrix();
    public final RectF b = new RectF();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public static void c(Canvas canvas, Bitmap bitmap, RectF rectF, boolean z, int i) {
        int max = Math.max(0, (int) Math.floor(rectF.left));
        int max2 = Math.max(0, (int) Math.floor(rectF.top));
        int min = Math.min(bitmap.getWidth(), (int) Math.ceil(rectF.right));
        int min2 = Math.min(bitmap.getHeight(), (int) Math.ceil(rectF.bottom));
        int i2 = min - max;
        int i3 = min2 - max2;
        if (i2 < 2 || i3 < 2) {
            return;
        }
        RectF rectF2 = new RectF(max, max2, min, min2);
        Path path = new Path();
        if (z) {
            path.addOval(rectF2, Path.Direction.CW);
        } else {
            float min3 = Math.min(AndroidUtilities.dp(6.0f), i3 / 2.0f);
            path.addRoundRect(rectF2, min3, min3, Path.Direction.CW);
        }
        int width = bitmap.getWidth() - 1;
        int height = bitmap.getHeight() - 1;
        int i4 = (max + min) / 2;
        int i5 = (max2 + min2) / 2;
        int i6 = max - 2;
        int i7 = 0;
        int i8 = max2 - 2;
        int i9 = min + 2;
        int i10 = min2 + 2;
        int[][] iArr = {new int[]{i6, i8}, new int[]{i9, i8}, new int[]{i6, i10}, new int[]{i9, i10}, new int[]{i4, i8}, new int[]{i4, i10}, new int[]{i6, i5}, new int[]{i9, i5}};
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i11 < 8) {
            int[] iArr2 = iArr[i11];
            int i16 = i11;
            int i17 = i7;
            int i18 = i12;
            int pixel = bitmap.getPixel(Utilities.clamp(iArr2[i7], width, i17), Utilities.clamp(iArr2[1], height, i17));
            if (Color.alpha(pixel) < 16) {
                i12 = i18;
            } else {
                int red = Color.red(pixel) + i13;
                int green = Color.green(pixel) + i14;
                i15 = Color.blue(pixel) + i15;
                i14 = green;
                i13 = red;
                i12 = i18 + 1;
            }
            i11 = i16 + 1;
            i7 = 0;
        }
        int i19 = i12;
        int rgb = i19 == 0 ? -13948117 : Color.rgb(i13 / i19, i14 / i19, i15 / i19);
        canvas.save();
        canvas.clipPath(path);
        if (i == 1) {
            int max3 = Math.max(2, z ? i2 / 6 : Math.min(AndroidUtilities.dp(6.0f), i3 / 2));
            int max4 = Math.max(1, i2 / max3);
            int max5 = Math.max(1, i3 / max3);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, max, max2, i2, i3);
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, max4, max5, true);
            Paint paint = new Paint();
            paint.setFilterBitmap(false);
            canvas.drawBitmap(createScaledBitmap, new Rect(0, 0, max4, max5), new Rect(max, max2, i2 + max, i3 + max2), paint);
            createBitmap.recycle();
            createScaledBitmap.recycle();
        } else if (i == 2) {
            canvas.drawColor(rgb);
            SpoilerEffect spoilerEffect = new SpoilerEffect();
            spoilerEffect.setColor((((double) Color.blue(rgb)) * 0.114d) + ((((double) Color.green(rgb)) * 0.587d) + (((double) Color.red(rgb)) * 0.299d)) > 160.0d ? -1728053248 : -1711276033);
            spoilerEffect.setBounds(max, max2, min, min2);
            spoilerEffect.draw(canvas);
        } else if (i != 3) {
            int max6 = Math.max(1, i2 / 8);
            int max7 = Math.max(1, i3 / 8);
            Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, max, max2, i2, i3);
            Bitmap copy = Bitmap.createScaledBitmap(createBitmap2, max6, max7, true).copy(Bitmap.Config.ARGB_8888, true);
            Utilities.stackBlurBitmap(copy, Math.max(2, Math.min(max6, max7) / 2));
            canvas.drawColor(rgb);
            canvas.drawBitmap(copy, new Rect(0, 0, max6, max7), new Rect(max, max2, i2 + max, i3 + max2), new Paint(2));
            createBitmap2.recycle();
            copy.recycle();
        } else {
            canvas.drawColor(rgb);
        }
        canvas.restore();
    }

    public final void a(ArrayList arrayList, Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f3 - f < 1.0f || f4 - f2 < 1.0f) {
            return;
        }
        Matrix matrix = this.a;
        canvas.getMatrix(matrix);
        RectF rectF = this.b;
        rectF.set(f - f5, f2 - f5, f3 + f5, f4 + f5);
        matrix.mapRect(rectF);
        arrayList.add(new RectF(rectF));
    }

    public final void b(Canvas canvas, ImageReceiver imageReceiver) {
        if (imageReceiver == null || !imageReceiver.getVisible() || imageReceiver.getImageWidth() <= 0.0f) {
            return;
        }
        a(this.d, canvas, imageReceiver.getImageX(), imageReceiver.getImageY(), imageReceiver.getImageX2(), imageReceiver.getImageY2(), 0.0f);
    }

    public final void d(Canvas canvas, RectF rectF) {
        if (rectF != null) {
            a(this.c, canvas, rectF.left, rectF.top, rectF.right, rectF.bottom, 0.0f);
        }
    }

    public final void e(Canvas canvas, Drawable drawable, Drawable drawable2) {
        c75 c75Var;
        Canvas canvas2;
        ArrayList arrayList = this.c;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            c75Var = this;
            canvas2 = canvas;
            c75Var.a(arrayList, canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, 0.0f);
        } else {
            c75Var = this;
            canvas2 = canvas;
        }
        if (drawable2 != null) {
            Rect bounds2 = drawable2.getBounds();
            c75Var.a(arrayList, canvas2, bounds2.left, bounds2.top, bounds2.right, bounds2.bottom, 0.0f);
        }
    }

    public final void f(Canvas canvas, Layout layout) {
        if (layout == null || layout.getLineCount() == 0) {
            return;
        }
        float f = Float.MAX_VALUE;
        float f2 = -3.4028235E38f;
        for (int i = 0; i < layout.getLineCount(); i++) {
            f = Math.min(f, layout.getLineLeft(i));
            f2 = Math.max(f2, layout.getLineRight(i));
        }
        a(this.c, canvas, f, layout.getLineTop(0), f2, layout.getLineBottom(layout.getLineCount() - 1), AndroidUtilities.dp(2.0f));
    }
}
