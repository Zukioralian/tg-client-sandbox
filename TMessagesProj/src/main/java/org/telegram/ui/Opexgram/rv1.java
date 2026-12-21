package org.telegram.ui.Opexgram;

public final class rv1 extends k21 {
    public tv1 a;
    public fv1 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ tv1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv1(tv1 tv1Var, k21 k21Var) {
        super(k21Var);
        this.e = tv1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
