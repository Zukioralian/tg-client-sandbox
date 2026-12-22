package org.telegram.ui.Opexgram;

public final class bo2 extends qb6 implements j42 {
    public /* synthetic */ Object a;
    public final /* synthetic */ pz4 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo2(pz4 pz4Var, Long l, j21 j21Var) {
        super(2, j21Var);
        this.b = pz4Var;
        this.c = l;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        bo2 bo2Var = new bo2(this.b, this.c, j21Var);
        bo2Var.a = obj;
        return bo2Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        bo2 bo2Var = (bo2) create((by3) obj, (j21) obj2);
        kr6 kr6Var = kr6.a;
        bo2Var.invokeSuspend(kr6Var);
        return kr6Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        a09.b(obj);
        by3 by3Var = (by3) this.a;
        by3Var.getClass();
        by3Var.d(this.b, this.c);
        return kr6.a;
    }
}
