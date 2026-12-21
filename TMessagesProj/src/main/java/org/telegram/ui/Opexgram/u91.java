package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class u91 extends k21 {
    public Object a;
    public Object b;
    public Serializable c;
    public ca5 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ z91 l;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(z91 z91Var, k21 k21Var) {
        super(k21Var);
        this.l = z91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.n |= Integer.MIN_VALUE;
        return this.l.h(false, this);
    }
}
