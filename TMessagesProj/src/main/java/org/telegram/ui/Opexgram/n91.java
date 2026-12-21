package org.telegram.ui.Opexgram;

public final class n91 extends k21 {
    public Object a;
    public z91 b;
    public rx0 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ z91 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(z91 z91Var, k21 k21Var) {
        super(k21Var);
        this.e = z91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
