package org.telegram.ui.Opexgram;

public final class q91 extends k21 {
    public z91 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ z91 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(z91 z91Var, k21 k21Var) {
        super(k21Var);
        this.d = z91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
