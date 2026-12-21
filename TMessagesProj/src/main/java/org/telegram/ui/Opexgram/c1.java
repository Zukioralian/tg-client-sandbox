package org.telegram.ui.Opexgram;

public final class c1 extends k21 {
    public pi5 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ w72 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(w72 w72Var, j21 j21Var) {
        super(j21Var);
        this.c = w72Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
