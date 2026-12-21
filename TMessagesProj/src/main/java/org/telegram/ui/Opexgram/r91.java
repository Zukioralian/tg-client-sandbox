package org.telegram.ui.Opexgram;

public final class r91 extends k21 {
    public z91 a;
    public h56 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ z91 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r91(z91 z91Var, j21 j21Var) {
        super(j21Var);
        this.e = z91Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
