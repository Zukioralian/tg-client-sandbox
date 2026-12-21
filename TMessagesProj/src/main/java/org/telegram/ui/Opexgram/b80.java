package org.telegram.ui.Opexgram;

public final class b80 extends w2 {
    public final /* synthetic */ c80 l;

    public b80(c80 c80Var) {
        this.l = c80Var;
    }

    @Override // w2
    public final String i() {
        a80 a80Var = (a80) this.l.a.get();
        if (a80Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + a80Var.a + "]";
    }
}
