package org.telegram.ui.Opexgram;

public final class x91 extends k21 {
    public aa5 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ z91 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x91(z91 z91Var, k21 k21Var) {
        super(k21Var);
        this.c = z91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
