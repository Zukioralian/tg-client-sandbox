package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Components.CubicBezierInterpolator;

public final class h73 extends q95 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // q95
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBar actionBar = (ActionBar) obj;
                i73 i73Var = actionBar.md3;
                if (i73Var != null && i73Var.a && i73Var.i == recyclerView) {
                    if (!i73Var.e) {
                        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
                        if (canScrollVertically != i73Var.f) {
                            i73Var.f = canScrollVertically;
                            ValueAnimator valueAnimator = i73Var.k;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(i73Var.g, canScrollVertically ? 1.0f : 0.0f);
                            ofFloat.addUpdateListener(new jd(i73Var, actionBar, (byte) 17));
                            ofFloat.setDuration(320L);
                            ofFloat.setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT);
                            i73Var.k = ofFloat;
                            ofFloat.start();
                            break;
                        }
                    } else {
                        Object parent = actionBar.getParent();
                        if (parent instanceof View) {
                            ((View) parent).invalidate();
                            break;
                        }
                    }
                }
                break;
            case 1:
                ((y84) obj).s0();
                break;
            default:
                od4 od4Var = (od4) obj;
                if ((recyclerView.getLayoutManager() instanceof LinearLayoutManager) && ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition() >= od4Var.listView.adapter.getItemCount() - 6) {
                    od4Var.i();
                    break;
                }
                break;
        }
    }
}
