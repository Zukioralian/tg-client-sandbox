package org.telegram.ui.Opexgram;

public final class iz1 extends k21 {
    public jz1 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jz1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz1(jz1 jz1Var, j21 j21Var) {
        super(j21Var);
        this.d = jz1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
