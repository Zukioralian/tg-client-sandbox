package org.telegram.ui.Opexgram;

public final class j91 extends k21 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ k91 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j91(k91 k91Var, j21 j21Var) {
        super(j21Var);
        this.c = k91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
