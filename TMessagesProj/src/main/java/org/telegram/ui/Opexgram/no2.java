package org.telegram.ui.Opexgram;

public final class no2 extends c90 {
    public final wo2 n;

    public no2(j21 j21Var, wo2 wo2Var) {
        super(1, j21Var);
        this.n = wo2Var;
    }

    @Override // c90
    public final Throwable p(wo2 wo2Var) {
        Throwable c;
        Object v = this.n.v();
        return (!(v instanceof po2) || (c = ((po2) v).c()) == null) ? v instanceof ux0 ? ((ux0) v).a : wo2Var.getCancellationException() : c;
    }

    @Override // c90
    public final String y() {
        return "AwaitContinuation";
    }
}
