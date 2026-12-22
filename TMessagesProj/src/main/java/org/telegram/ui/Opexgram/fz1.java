package org.telegram.ui.Opexgram;

public final class fz1 extends k21 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ gz1 c;
    public Object d;
    public cz1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz1(gz1 gz1Var, j21 j21Var) {
        super(j21Var);
        this.c = gz1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
