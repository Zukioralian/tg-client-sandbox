package org.telegram.ui.Opexgram;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

public final class sd1 implements Animation.AnimationListener {
    public final /* synthetic */ nx5 a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ud1 d;

    public sd1(nx5 nx5Var, ViewGroup viewGroup, View view, ud1 ud1Var) {
        this.a = nx5Var;
        this.b = viewGroup;
        this.c = view;
        this.d = ud1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.b.post(new cn2(this, (byte) 3));
        if (l22.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (l22.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has reached onAnimationStart.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }
}
