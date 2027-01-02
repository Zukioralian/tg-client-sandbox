package org.telegram.ui.Opexgram;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

public final class of extends p39 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ of(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p39, nx6
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nf) obj).b.v.setVisibility(0);
                break;
            case 1:
                xf xfVar = (xf) obj;
                xfVar.v.setVisibility(0);
                if (xfVar.v.getParent() instanceof View) {
                    View view = (View) xfVar.v.getParent();
                    WeakHashMap weakHashMap = mw6.a;
                    cw6.c(view);
                    break;
                }
                break;
        }
    }

    @Override // nx6
    public final void onAnimationEnd() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xf xfVar = ((nf) obj).b;
                xfVar.v.setAlpha(1.0f);
                xfVar.y.d(null);
                xfVar.y = null;
                break;
            case 1:
                xf xfVar2 = (xf) obj;
                xfVar2.v.setAlpha(1.0f);
                xfVar2.y.d(null);
                xfVar2.y = null;
                break;
            default:
                xf xfVar3 = (xf) ((ni3) obj).c;
                xfVar3.v.setVisibility(8);
                PopupWindow popupWindow = xfVar3.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (xfVar3.v.getParent() instanceof View) {
                    View view = (View) xfVar3.v.getParent();
                    WeakHashMap weakHashMap = mw6.a;
                    cw6.c(view);
                }
                xfVar3.v.killMode();
                xfVar3.y.d(null);
                xfVar3.y = null;
                ViewGroup viewGroup = xfVar3.F;
                WeakHashMap weakHashMap2 = mw6.a;
                cw6.c(viewGroup);
                break;
        }
    }
}
