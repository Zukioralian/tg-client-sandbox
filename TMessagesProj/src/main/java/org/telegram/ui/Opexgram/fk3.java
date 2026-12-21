package org.telegram.ui.Opexgram;

public final /* synthetic */ class fk3 implements ok3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok3 b;

    public /* synthetic */ fk3(ok3 ok3Var, byte b) {
        this.a = b;
        this.b = ok3Var;
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        byte b = this.a;
        ok3 ok3Var = this.b;
        switch (b) {
            case 0:
                if (wi3Var != null) {
                    throw new ClassCastException();
                }
                rk3.e(null, rh3Var, i, ok3Var, new yb(rh3Var, i, (byte) 12));
                throw null;
            default:
                return rk3.e(wi3Var, rh3Var, i, ok3Var, new y9(wi3Var, rh3Var, i, (byte) 8));
        }
    }
}
