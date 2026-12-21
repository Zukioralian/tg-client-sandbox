package org.telegram.ui.Opexgram;

public final class wv5 extends k21 {
    public fy3 a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ yv5 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv5(yv5 yv5Var, j21 j21Var) {
        super(j21Var);
        this.d = yv5Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
