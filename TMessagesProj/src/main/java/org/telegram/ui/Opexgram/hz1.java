package org.telegram.ui.Opexgram;

public final class hz1 extends k21 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ pr1 c;
    public pr1 d;
    public cz1 e;
    public pi5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz1(pr1 pr1Var, j21 j21Var) {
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
