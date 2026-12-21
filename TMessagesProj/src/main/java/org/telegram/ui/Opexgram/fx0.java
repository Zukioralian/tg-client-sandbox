package org.telegram.ui.Opexgram;

public final class fx0 extends hx0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ jx0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx0(jx0 jx0Var, byte b) {
        super(jx0Var);
        this.f = b;
        this.h = jx0Var;
    }

    @Override // hx0
    public final Object a(int i) {
        byte b = this.f;
        jx0 jx0Var = this.h;
        switch (b) {
            case 0:
                return jx0Var.f(i);
            case 1:
                return new ix0(jx0Var, i);
            default:
                return jx0Var.k(i);
        }
    }
}
