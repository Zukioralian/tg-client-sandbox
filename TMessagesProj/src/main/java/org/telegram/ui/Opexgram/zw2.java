package org.telegram.ui.Opexgram;
import java.util.WeakHashMap;

public final class zw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx2 b;

    public /* synthetic */ zw2(cx2 cx2Var, byte b) {
        this.a = b;
        this.b = cx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx2 cx2Var = this.b;
        switch (b) {
            case 0:
                pl1 pl1Var = cx2Var.c;
                if (pl1Var != null) {
                    pl1Var.setListSelectionHidden(true);
                    pl1Var.requestLayout();
                    break;
                }
                break;
            default:
                pl1 pl1Var2 = cx2Var.c;
                if (pl1Var2 != null) {
                    WeakHashMap weakHashMap = mw6.a;
                    if (pl1Var2.isAttachedToWindow() && cx2Var.c.getCount() > cx2Var.c.getChildCount() && cx2Var.c.getChildCount() <= cx2Var.t) {
                        cx2Var.K.setInputMethodMode(2);
                        cx2Var.e();
                        break;
                    }
                }
                break;
        }
    }
}
