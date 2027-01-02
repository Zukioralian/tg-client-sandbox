package org.telegram.ui.Opexgram;

public final class wf6 implements cz1 {
    public final Throwable a;

    public wf6(Throwable th) {
        this.a = th;
    }

    @Override // cz1
    public final Object c(Object obj, j21 j21Var) {
        try {
        throw this.a;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
