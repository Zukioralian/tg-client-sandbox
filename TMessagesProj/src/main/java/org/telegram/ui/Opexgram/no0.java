package org.telegram.ui.Opexgram;

public final /* synthetic */ class no0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;
    public final /* synthetic */ so0 c;

    public /* synthetic */ no0(uo0 uo0Var, so0 so0Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = so0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uo0 uo0Var = this.b;
                uo0Var.j.remove(this.c);
                break;
            default:
                uo0 uo0Var2 = this.b;
                so0 so0Var = this.c;
                if (!uo0Var2.j.contains(so0Var)) {
                    uo0Var2.j.add(so0Var);
                }
                so0Var.a(uo0Var2.G);
                break;
        }
    }
}
