package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class lx6 extends p39 {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ mx6 c;

    public lx6(mx6 mx6Var) {
        this.c = mx6Var;
    }

    @Override // p39, nx6
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        p39 p39Var = (p39) this.c.e;
        if (p39Var != null) {
            p39Var.b();
        }
    }

    @Override // nx6
    public final void onAnimationEnd() {
        int i = this.b + 1;
        this.b = i;
        mx6 mx6Var = this.c;
        if (i == ((ArrayList) mx6Var.c).size()) {
            p39 p39Var = (p39) mx6Var.e;
            if (p39Var != null) {
                p39Var.onAnimationEnd();
            }
            this.b = 0;
            this.a = false;
            mx6Var.b = false;
        }
    }
}
