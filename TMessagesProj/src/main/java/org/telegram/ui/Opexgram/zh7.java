package org.telegram.ui.Opexgram;

public final class zh7 extends hx0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ jx0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zh7(jx0 jx0Var, byte b) {
        super(jx0Var, (char) 0);
        this.f = b;
        this.h = jx0Var;
    }

    @Override // hx0
    public final Object b(int i) {
        byte b = this.f;
        jx0 jx0Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = jx0Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new xi7(jx0Var, i);
            default:
                Object[] objArr2 = jx0Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
