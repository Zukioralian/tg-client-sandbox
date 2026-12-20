package org.telegram.ui.Opexgram;
import android.view.ViewGroup;
import java.util.WeakHashMap;

public final class nf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf b;

    public /* synthetic */ nf(xf xfVar, byte b) {
        this.a = b;
        this.b = xfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        xf xfVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((xfVar.e0 & 1) != 0) {
                    xfVar.l(0);
                }
                if ((xfVar.e0 & 4096) != 0) {
                    xfVar.l(108);
                }
                xfVar.d0 = false;
                xfVar.e0 = 0;
                break;
            default:
                xfVar.w.showAtLocation(xfVar.v, 55, 0, 0);
                kx6 kx6Var = xfVar.y;
                if (kx6Var != null) {
                    kx6Var.b();
                }
                if (xfVar.E && (viewGroup = xfVar.F) != null) {
                    WeakHashMap weakHashMap = mw6.a;
                    if (viewGroup.isLaidOut()) {
                        xfVar.v.setAlpha(0.0f);
                        kx6 a = mw6.a(xfVar.v);
                        a.a(1.0f);
                        xfVar.y = a;
                        a.d(new of(this, b2));
                        break;
                    }
                }
                xfVar.v.setAlpha(1.0f);
                xfVar.v.setVisibility(0);
                break;
        }
    }
}
