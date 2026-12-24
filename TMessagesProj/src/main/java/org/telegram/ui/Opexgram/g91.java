package org.telegram.ui.Opexgram;

public final class g91 extends qb6 implements j42 {
    public /* synthetic */ Object a;

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        g91 g91Var = new g91(2, j21Var);
        g91Var.a = obj;
        return g91Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((g91) create((h56) obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        a09.b(obj);
        return Boolean.valueOf(!(((h56) this.a) instanceof xw1));
    }
    public g91(int i, j21 j21Var) {
        super(i, j21Var);
    }

}
