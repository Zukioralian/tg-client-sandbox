package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

public final class rd1 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nx5 d;
    public final /* synthetic */ ud1 e;

    public rd1(ViewGroup viewGroup, View view, boolean z, nx5 nx5Var, ud1 ud1Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = nx5Var;
        this.e = ud1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        nx5 nx5Var = this.d;
        if (z) {
            rq5.h(nx5Var.a, view);
        }
        this.e.d();
        if (l22.G(2)) {
            Log.v("FragmentManager", "Animator from operation " + nx5Var + " has ended.");
        }
    }
}
