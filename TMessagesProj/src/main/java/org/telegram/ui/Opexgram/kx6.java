package org.telegram.ui.Opexgram;
import android.view.View;
import java.lang.ref.WeakReference;

public final class kx6 {
    public final WeakReference a;

    public kx6(View view) {
        this.a = new WeakReference(view);
    }

    public final void a(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(nx6 nx6Var) {
        View view = (View) this.a.get();
        if (view != null) {
            if (nx6Var != null) {
                view.animate().setListener(new g52(nx6Var, view, (byte) 1));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
