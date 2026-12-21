package org.telegram.ui.Opexgram;

public final class ii5 extends k21 {
    public ir5 a;
    public fy3 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ir5 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii5(ir5 ir5Var, k21 k21Var) {
        super(k21Var);
        this.d = ir5Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.D(this);
    }
}
