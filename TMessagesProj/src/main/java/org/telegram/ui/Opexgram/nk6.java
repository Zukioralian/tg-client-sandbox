package org.telegram.ui.Opexgram;

public final class nk6 extends p39 {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ ok6 c;

    /* JADX WARN: Multi-variable type inference failed */
    public nk6(ok6 ok6Var, int i) {
        this.c = ok6Var;
        this.b = (byte) (i);
    }

    @Override // p39, nx6
    public final void a() {
        this.a = true;
    }

    @Override // p39, nx6
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // nx6
    public final void onAnimationEnd() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
