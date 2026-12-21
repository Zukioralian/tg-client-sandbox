package org.telegram.ui.Opexgram;

public final class lz1 extends k21 {
    public mz1 a;
    public /* synthetic */ Object b;
    public int c;
    public final /* synthetic */ mz1 d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(mz1 mz1Var, j21 j21Var) {
        super(j21Var);
        this.d = mz1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
