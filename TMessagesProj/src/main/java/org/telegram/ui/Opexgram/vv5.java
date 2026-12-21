package org.telegram.ui.Opexgram;

public final class vv5 extends k21 {
    public Object a;
    public fy3 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ yv5 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv5(yv5 yv5Var, j21 j21Var) {
        super(j21Var);
        this.d = yv5Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
