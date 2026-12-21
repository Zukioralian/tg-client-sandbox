package org.telegram.ui.Opexgram;
import android.widget.PopupWindow;

public final class km3 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ mm3 a;

    public km3(mm3 mm3Var) {
        this.a = mm3Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.a.c();
    }
}
