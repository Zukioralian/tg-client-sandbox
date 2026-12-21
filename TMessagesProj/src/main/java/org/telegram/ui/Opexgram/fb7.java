package org.telegram.ui.Opexgram;

public final class fb7 implements bt {
    public final /* synthetic */ o82 a;

    public fb7(o82 o82Var) {
        this.a = o82Var;
    }

    @Override // bt
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ya5 ya5Var = this.a.t;
        ya5Var.sendMessage(ya5Var.obtainMessage(1, valueOf));
    }
}
