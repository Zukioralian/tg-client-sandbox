package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

public final class l67 extends p39 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n67 b;

    public /* synthetic */ l67(n67 n67Var, byte b) {
        this.a = b;
        this.b = n67Var;
    }

    @Override // nx6
    public final void onAnimationEnd() {
        View view;
        byte b = this.a;
        n67 n67Var = this.b;
        switch (b) {
            case 0:
                if (n67Var.o && (view = n67Var.g) != null) {
                    view.setTranslationY(0.0f);
                    n67Var.d.setTranslationY(0.0f);
                }
                n67Var.d.setVisibility(8);
                n67Var.d.setTransitioning(false);
                n67Var.s = null;
                ni3 ni3Var = n67Var.k;
                if (ni3Var != null) {
                    ni3Var.x(n67Var.j);
                    n67Var.j = null;
                    n67Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = n67Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = mw6.a;
                    cw6.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                n67Var.s = null;
                n67Var.d.requestLayout();
                break;
        }
    }
}
