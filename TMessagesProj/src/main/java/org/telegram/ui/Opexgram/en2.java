package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.animation.Animator;
import android.view.View;

public final class en2 extends kn2 {
    public final /* synthetic */ int v;
    public final /* synthetic */ RecyclerView.ViewHolder w;
    public final /* synthetic */ mn2 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en2(mn2 mn2Var, RecyclerView.ViewHolder qVar, int i, float f, float f2, float f3, float f4, int i2, RecyclerView.ViewHolder qVar2) {
        super(qVar, i, f, f2, f3, f4);
        this.x = mn2Var;
        this.v = i2;
        this.w = qVar2;
    }

    @Override // kn2, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (this.r) {
            return;
        }
        int i = this.v;
        RecyclerView.ViewHolder qVar = this.w;
        mn2 mn2Var = this.x;
        if (i <= 0) {
            mn2Var.mCallback.clearView(mn2Var.mRecyclerView, qVar);
        } else {
            mn2Var.mPendingCleanup.add(qVar.itemView);
            this.l = true;
            if (i > 0) {
                mn2Var.postDispatchSwipe(this, i);
            }
        }
        View view = mn2Var.mOverdrawChild;
        View view2 = qVar.itemView;
        if (view == view2) {
            mn2Var.removeChildDrawingOrderCallbackIfNecessary(view2);
        }
    }
}
