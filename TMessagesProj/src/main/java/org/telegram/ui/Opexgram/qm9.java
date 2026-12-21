package org.telegram.ui.Opexgram;

public final class qm9 extends ue9 {
    public final /* synthetic */ ho9 l;

    public qm9(ho9 ho9Var) {
        this.l = ho9Var;
    }

    @Override // ue9
    public final String c() {
        dh9 dh9Var = (dh9) this.l.a.get();
        return dh9Var == null ? "Completer object has been garbage collected, future will fail soon" : x93.j("tag=[", String.valueOf(dh9Var.a), "]");
    }
}
