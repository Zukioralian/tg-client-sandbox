package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;


import androidx.recyclerview.widget.RecyclerView;
public final /* synthetic */ class qc1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc1 b;
    public final /* synthetic */ RecyclerView.ViewHolder c;

    public /* synthetic */ qc1(yc1 yc1Var, RecyclerView.ViewHolder qVar, byte b) {
        this.a = b;
        this.b = yc1Var;
        this.c = qVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        RecyclerView.ViewHolder qVar = this.c;
        yc1 yc1Var = this.b;
        switch (b) {
            case 0:
                yc1Var.g(qVar);
                break;
            case 1:
                yc1Var.f(qVar);
                break;
            default:
                yc1Var.c(qVar);
                break;
        }
    }
}
