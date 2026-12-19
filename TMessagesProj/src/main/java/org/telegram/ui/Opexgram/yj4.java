package org.telegram.ui.Opexgram;
import android.view.ViewTreeObserver;

public final class yj4 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zj4 c;

    public yj4(zj4 zj4Var, ViewTreeObserver viewTreeObserver, int i) {
        this.c = zj4Var;
        this.a = viewTreeObserver;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver = this.a;
        boolean isAlive = viewTreeObserver.isAlive();
        zj4 zj4Var = this.c;
        if (isAlive) {
            viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            zj4Var.listView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        zj4Var.listView.highlightRow(new yb((Object) this, this.b, (byte) 19));
        return true;
    }
}
