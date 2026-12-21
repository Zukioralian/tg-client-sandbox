package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import java.lang.ref.WeakReference;

public final class bs4 extends Drawable {
    public final cs4 a;
    public final int[] b = new int[2];
    public final as4 c = new as4(this, (byte) 0);
    public WeakReference d;
    public long e;

    public bs4(cs4 cs4Var) {
        this.a = cs4Var;
    }

    public final void a() {
        WeakReference weakReference = this.d;
        ViewGroup viewGroup = weakReference == null ? null : (ViewGroup) weakReference.get();
        this.d = null;
        if (viewGroup != null) {
            viewGroup.removeCallbacks(this.c);
            viewGroup.getOverlay().remove(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        int[] iArr = this.b;
        cs4 cs4Var = this.a;
        WeakReference weakReference = this.d;
        ViewGroup viewGroup = weakReference == null ? null : (ViewGroup) weakReference.get();
        if (viewGroup != null) {
            int save = canvas.save();
            try {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                long j = this.e;
                if (j != 0) {
                    cs4Var.f(currentAnimationTimeMillis - j);
                }
                this.e = currentAnimationTimeMillis;
                Rect bounds = getBounds();
                if (bounds.right != viewGroup.getWidth() || bounds.bottom != viewGroup.getHeight()) {
                    setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
                }
                viewGroup.getLocationInWindow(iArr);
                canvas.translate(-iArr[0], -iArr[1]);
                cs4Var.c(canvas);
            } finally {
                try {
                    canvas.restoreToCount(save);
                    if (cs4Var.p != 0) {
                    }
                } catch (Throwable th) {
                }
            }
            canvas.restoreToCount(save);
            if (cs4Var.p != 0) {
                viewGroup.post(this.c);
            } else {
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
