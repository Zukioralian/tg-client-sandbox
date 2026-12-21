package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.WeakHashMap;

public final class ja0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ja0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = mw6.a;
                cw6.c(view2);
                break;
            case 2:
                eh4 eh4Var = (eh4) obj;
                eh4Var.a.removeOnAttachStateChangeListener(this);
                eh4Var.e = null;
                if (!eh4Var.h) {
                    eh4Var.a();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ma0 ma0Var = (ma0) obj;
                ViewTreeObserver viewTreeObserver = ma0Var.J;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ma0Var.J = view.getViewTreeObserver();
                    }
                    ma0Var.J.removeGlobalOnLayoutListener(ma0Var.n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
            case 2:
                break;
            default:
                az5 az5Var = (az5) obj;
                ViewTreeObserver viewTreeObserver2 = az5Var.w;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        az5Var.w = view.getViewTreeObserver();
                    }
                    az5Var.w.removeGlobalOnLayoutListener(az5Var.n);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }
}
