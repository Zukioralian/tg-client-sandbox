package org.telegram.ui.Opexgram;

public final class b91 extends k21 {
    public Object a;
    public Object b;
    public Object c;
    public ca5 d;
    public z91 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ c91 h;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(c91 c91Var, k21 k21Var) {
        super(k21Var);
        this.h = c91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.l |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
