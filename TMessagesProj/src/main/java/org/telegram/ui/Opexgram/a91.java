package org.telegram.ui.Opexgram;

public final class a91 extends k21 {
    public ir5 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ir5 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a91(ir5 ir5Var, k21 k21Var) {
        super(k21Var);
        this.c = ir5Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.j(this);
    }
}
