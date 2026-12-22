package org.telegram.ui.Opexgram;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

public final class xg implements PopupWindow.OnDismissListener {
    public final /* synthetic */ qg a;
    public final /* synthetic */ yg b;

    public xg(yg ygVar, qg qgVar) {
        this.b = ygVar;
        this.a = qgVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.b.S.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.a);
        }
    }
}
