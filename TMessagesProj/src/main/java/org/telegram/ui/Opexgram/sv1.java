package org.telegram.ui.Opexgram;

public final class sv1 extends k21 {
    public tv1 a;
    public Object b;
    public Object c;
    public zv1 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ tv1 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv1(tv1 tv1Var, k21 k21Var) {
        super(k21Var);
        this.f = tv1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
