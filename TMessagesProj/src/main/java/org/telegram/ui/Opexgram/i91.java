package org.telegram.ui.Opexgram;

public final class i91 extends qb6 implements l42 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i91(z91 z91Var, j21 j21Var) {
        super(3, j21Var);
        this.c = z91Var;
    }

    @Override // l42
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        switch (b) {
            case 0:
                return new i91((z91) this.c, (j21) obj3).invokeSuspend(kr6Var);
            default:
                ((Boolean) obj2).getClass();
                i91 i91Var = new i91(3, (j21) obj3);
                i91Var.c = (fv1) obj;
                return i91Var.invokeSuspend(kr6Var);
        }
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        c31 c31Var = c31.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    a09.b(obj);
                    z91 z91Var = (z91) this.c;
                    this.b = true;
                    if (z91Var.a(this) == c31Var) {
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
                if (z2) {
                    if (z2) {
                        a09.b(obj);
                        return obj;
                    }
                    le6.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a09.b(obj);
                fv1 fv1Var = (fv1) this.c;
                this.b = true;
                fv1Var.getClass();
                Object a = fv1.a(fv1Var, this);
                return a == c31Var ? c31Var : a;
        }
    }

    public /* synthetic */ i91(int i, j21 j21Var) {
        super(i, j21Var);
    }
}
