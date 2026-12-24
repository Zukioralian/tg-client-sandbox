package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.TextView;

public final class ke implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ke() {
        this.a = (byte) 2;
    }

    public /* synthetic */ ke(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((ne) this.b).invalidateSelf();
                break;
            case 1:
                ((TextView) this.b).invalidate();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((ne) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((TextView) this.b).postDelayed(runnable, Math.max(0L, j - SystemClock.uptimeMillis()));
                break;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.a) {
            case 0:
                ((ne) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((TextView) this.b).removeCallbacks(runnable);
                break;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
        }
    }

    private final void a(Drawable drawable) {
    }
}
