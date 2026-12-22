package org.telegram.ui.Opexgram;

public final class fu5 extends k21 {
    public gu5 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ gu5 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu5(gu5 gu5Var, k21 k21Var) {
        super(k21Var);
        this.c = gu5Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
