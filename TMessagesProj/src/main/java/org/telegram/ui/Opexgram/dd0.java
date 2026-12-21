package org.telegram.ui.Opexgram;

public final class dd0 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ed0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd0(ed0 ed0Var, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.d = ed0Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        ed0 ed0Var = this.d;
        switch (b) {
            case 0:
                dd0 dd0Var = new dd0(ed0Var, j21Var, (byte) 0);
                dd0Var.c = obj;
                return dd0Var;
            default:
                dd0 dd0Var2 = new dd0(ed0Var, j21Var, (byte) 1);
                dd0Var2.c = obj;
                return dd0Var2;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                return ((dd0) create((j15) obj, (j21) obj2)).invokeSuspend(kr6Var);
            default:
                return ((dd0) create((cz1) obj, (j21) obj2)).invokeSuspend(kr6Var);
        }
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ed0 ed0Var = this.d;
        c31 c31Var = c31.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    j15 j15Var = (j15) this.c;
                    this.b = true;
                    Object g = ed0Var.d.g(new wq5(j15Var), this);
                    if (g != c31Var) {
                        g = kr6Var;
                    }
                    if (g != c31Var) {
                        g = kr6Var;
                    }
                    if (g == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                return kr6Var;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a09.b(obj);
                    cz1 cz1Var = (cz1) this.c;
                    this.b = true;
                    Object g2 = ed0Var.d.g(cz1Var, this);
                    if (g2 != c31Var) {
                        g2 = kr6Var;
                    }
                    if (g2 == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z2) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                return kr6Var;
        }
    }
}
