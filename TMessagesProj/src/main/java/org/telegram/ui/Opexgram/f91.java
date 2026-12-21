package org.telegram.ui.Opexgram;

public final class f91 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f91(Object obj, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new f91((z91) obj2, j21Var, (byte) 0);
            default:
                return new f91((co2) obj2, j21Var, (byte) 1);
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                return ((f91) create((cz1) obj, (j21) obj2)).invokeSuspend(kr6Var);
            default:
                return ((f91) create((b31) obj, (j21) obj2)).invokeSuspend(kr6Var);
        }
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        c31 c31Var = c31.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    this.b = true;
                    if (((z91) obj2).d(this) == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                return kr6.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a09.b(obj);
                    bz1 data = ((z81) ((co2) obj2).c.b).getData();
                    this.b = true;
                    obj = zn8.a(data, this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (!z2) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                by3 by3Var = (by3) obj;
                return by3Var != null ? by3Var.a() : dp1.a;
        }
    }
}
