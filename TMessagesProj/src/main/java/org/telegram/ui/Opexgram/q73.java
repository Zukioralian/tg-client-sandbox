package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class q73 extends r73 {
    public final boolean g;
    public final boolean h;
    public final int i;
    public final boolean j;
    public boolean k;
    public final AnimatedFloat l = new AnimatedFloat(new j43(this, (byte) 4), 0, 120, CubicBezierInterpolator.DEFAULT);

    public q73(int i, boolean z, boolean z2) {
        this.g = z;
        this.h = z2;
        this.i = i;
        this.j = i == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float f = this.l.set(this.k ? 1.0f : 0.0f);
        boolean z = this.j;
        RectF rectF = this.b;
        if (!z) {
            if (f > 0.0f) {
                rectF.set(AndroidUtilities.dpf2(6.0f) + bounds.left, bounds.top, bounds.right - AndroidUtilities.dpf2(6.0f), bounds.bottom);
                if (rectF.isEmpty()) {
                    return;
                }
                float min = Math.min(AndroidUtilities.dpf2(14.0f), rectF.height() / 2.0f);
                a(canvas, rectF, Theme.multAlpha(-1, f * 0.05882353f), min, min);
                return;
            }
            return;
        }
        float dpf2 = AndroidUtilities.dpf2(2.0f) / 2.0f;
        rectF.set(bounds.left, bounds.top + dpf2, bounds.right, bounds.bottom - dpf2);
        if (rectF.isEmpty()) {
            return;
        }
        float min2 = Math.min(AndroidUtilities.dpf2(20.0f), rectF.height() / 2.0f);
        float dpf22 = this.g ? min2 : AndroidUtilities.dpf2(4.0f);
        if (!this.h) {
            min2 = AndroidUtilities.dpf2(4.0f);
        }
        float f2 = min2;
        a(canvas, rectF, -14540254, dpf22, f2);
        if (f > 0.0f) {
            a(canvas, rectF, Theme.multAlpha(-1, f * 0.05882353f), dpf22, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= iArr.length) {
                z = false;
                break;
            }
            if (iArr[i] == 16842919) {
                z = true;
                break;
            }
            i++;
        }
        if (this.k == z) {
            return false;
        }
        this.k = z;
        invalidateSelf();
        return true;
    }
}
