package org.telegram.ui.Opexgram;
import android.widget.AbsListView;

public final class ax2 implements AbsListView.OnScrollListener {
    public final /* synthetic */ cx2 a;

    public ax2(cx2 cx2Var) {
        this.a = cx2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        cx2 cx2Var = this.a;
        zw2 zw2Var = cx2Var.y;
        jg jgVar = cx2Var.K;
        if (i != 1 || jgVar.getInputMethodMode() == 2 || jgVar.getContentView() == null) {
            return;
        }
        cx2Var.G.removeCallbacks(zw2Var);
        zw2Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
