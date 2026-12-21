package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.Utilities;

public final class rz1 {
    public qz1 d;
    public Bitmap e;
    public Paint f;
    public byte a = 0;
    public int b = 855640614;
    public final Paint c = new Paint();
    public final int[] g = new int[2];

    public final void a(ViewGroup viewGroup) {
        int[] iArr = this.g;
        if (this.a == 2) {
            int width = viewGroup.getWidth();
            int height = viewGroup.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            try {
                int max = Math.max(1, width / 8);
                int max2 = Math.max(1, height / 8);
                Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(max / width, max2 / height);
                viewGroup.draw(canvas);
                viewGroup.getLocationOnScreen(iArr);
                canvas.translate(-iArr[0], -iArr[1]);
                tw5.d = 0;
                tw5.a(canvas, viewGroup, 8.0f);
                Utilities.stackBlurBitmap(createBitmap, Math.max(4, Math.round((AndroidUtilities.dpf2(24.0f) * 1.2f) / 8.0f)));
                this.e = createBitmap;
                if (this.f == null) {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.8f);
                    Paint paint = new Paint(3);
                    this.f = paint;
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            } catch (Throwable th) {
                FileLog.e(th);
                this.e = null;
            }
        }
    }
}
