package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

public final class rm3 extends cx2 implements dm3 {
    public static final Method P;
    public vg5 O;

    public rm3(Context context, android.util.AttributeSet attributes, int style) {
        super(context, attributes, style);
    }

    static {
        Method touchModal = null;
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                touchModal = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
        P = touchModal;
    }

    @Override // dm3
    public final void g(zl3 zl3Var, em3 em3Var) {
        vg5 vg5Var = this.O;
        if (vg5Var != null) {
            vg5Var.g(zl3Var, em3Var);
        }
    }

    @Override // dm3
    public final void k(zl3 zl3Var, em3 em3Var) {
        vg5 vg5Var = this.O;
        if (vg5Var != null) {
            vg5Var.k(zl3Var, em3Var);
        }
    }

    @Override // cx2
    public final pl1 p(Context context, boolean z) {
        qm3 qm3Var = new qm3(context, z);
        qm3Var.setHoverListener(this);
        return qm3Var;
    }
}
