package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

public final class b12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c12 b;

    public /* synthetic */ b12(c12 c12Var, byte b) {
        this.a = b;
        this.b = c12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c12 c12Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = c12Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                c12Var.a();
                View view = c12Var.d;
                if (view.isEnabled() && !view.isLongClickable() && c12Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    c12Var.h = true;
                    break;
                }
                break;
        }
    }
}
