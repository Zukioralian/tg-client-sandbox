package org.telegram.ui.Opexgram;

public final class xv5 extends qb6 implements j42 {
    public xv5(int arity, j21 continuation) {
        super(arity, continuation);
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        return new xv5(2, j21Var);
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        xv5 xv5Var = (xv5) create((cz1) obj, (j21) obj2);
        kr6 kr6Var = kr6.a;
        xv5Var.invokeSuspend(kr6Var);
        return kr6Var;
    }
}
