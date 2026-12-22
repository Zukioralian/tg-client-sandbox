package org.telegram.ui.Opexgram;

public final class e56 extends e12 {
    public final /* synthetic */ lm5 b;
    public final /* synthetic */ ws0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e56(ws0 ws0Var, lm5 lm5Var, lm5 lm5Var2) {
        super(lm5Var);
        this.c = ws0Var;
        this.b = lm5Var2;
    }

    @Override // e12, lm5
    public final km5 f(long j) {
        km5 f = this.b.f(j);
        nm5 nm5Var = f.a;
        long j2 = nm5Var.a;
        long j3 = nm5Var.b;
        long j4 = this.c.b;
        nm5 nm5Var2 = new nm5(j2, j3 + j4);
        nm5 nm5Var3 = f.b;
        return new km5(nm5Var2, new nm5(nm5Var3.a, nm5Var3.b + j4));
    }
}
