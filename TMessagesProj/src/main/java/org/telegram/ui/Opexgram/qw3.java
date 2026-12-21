package org.telegram.ui.Opexgram;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.util.SparseArray;

public abstract class qw3 {
    public static final SparseArray a = new SparseArray();

    public static BlurMaskFilter a(float f) {
        int max = Math.max(1, Math.round(f * 2.0f));
        SparseArray sparseArray = a;
        BlurMaskFilter blurMaskFilter = (BlurMaskFilter) sparseArray.get(max);
        if (blurMaskFilter != null) {
            return blurMaskFilter;
        }
        BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(max / 2.0f, BlurMaskFilter.Blur.NORMAL);
        sparseArray.put(max, blurMaskFilter2);
        return blurMaskFilter2;
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        return Math.min(f, 1.0f);
    }

    public static void c(Canvas canvas, ep4 ep4Var, float f, float f2, float f3) {
        boolean z = ep4Var.g;
        boolean z2 = ep4Var.h;
        if (z || z2) {
            canvas.translate(f, f2);
            if (ep4Var.g) {
                float f4 = (f3 * 1.0f) + 0.0f;
                canvas.scale(f4, f4);
            }
            if (z2) {
                canvas.rotate((1.0f - f3) * (-15.0f));
            }
            canvas.translate(-f, -f2);
        }
    }
}
