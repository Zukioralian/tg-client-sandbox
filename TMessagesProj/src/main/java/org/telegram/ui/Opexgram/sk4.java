package org.telegram.ui.Opexgram;
import android.view.ViewTreeObserver;

public final class sk4 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tk4 c;

    public sk4(tk4 tk4Var, ViewTreeObserver viewTreeObserver, int i) {
        this.c = tk4Var;
        this.a = viewTreeObserver;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver = this.a;
        boolean isAlive = viewTreeObserver.isAlive();
        tk4 tk4Var = this.c;
        if (isAlive) {
            viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            tk4Var.listView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        tk4Var.listView.highlightRow(new yb((Object) this, this.b, (byte) 20));
        return true;
    }
}
