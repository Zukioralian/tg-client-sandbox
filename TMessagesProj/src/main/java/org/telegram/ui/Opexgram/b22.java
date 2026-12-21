package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewGroup;

public final class b22 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ t22 a;
    public final /* synthetic */ c22 b;

    public b22(c22 c22Var, t22 t22Var) {
        this.b = c22Var;
        this.a = t22Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        t22 t22Var = this.a;
        m12 m12Var = t22Var.c;
        t22Var.j();
        xd1.i((ViewGroup) m12Var.mView.getParent(), this.b.a.E()).g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
