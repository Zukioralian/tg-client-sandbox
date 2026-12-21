package org.telegram.ui.Opexgram;

public final class kz1 extends k21 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ pr1 c;
    public mz1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz1(pr1 pr1Var, j21 j21Var) {
        super(j21Var);
        this.c = pr1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
