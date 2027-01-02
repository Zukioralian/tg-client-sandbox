package org.telegram.ui.Opexgram;

public final class k91 implements cz1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    @Override // cz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, j21 j21Var) {
        try {
        j91 j91Var;
        int i;
        Object g;
        byte b = this.a;
        c31 c31Var = c31.a;
        kr6 kr6Var = kr6.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (j21Var instanceof j91) {
                    j91Var = (j91) j21Var;
                    int i2 = j91Var.b;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        j91Var.b = i2 - Integer.MIN_VALUE;
                        Object obj3 = j91Var.a;
                        i = j91Var.b;
                        if (i == 0) {
                            if (i == 1) {
                                a09.b(obj3);
                                return kr6Var;
                            }
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        a09.b(obj3);
                        cz1 cz1Var = (cz1) obj2;
                        h56 h56Var = (h56) obj;
                        if (h56Var instanceof r85) {
                            throw ((r85) h56Var).b;
                        }
                        if (!(h56Var instanceof u71)) {
                            if (!(h56Var instanceof xw1 ? true : h56Var instanceof xq6)) {
                                throw new vx0();
                            }
                            le6.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            return null;
                        }
                        Object obj4 = ((u71) h56Var).b;
                        j91Var.b = 1;
                        if (cz1Var.c(obj4, j91Var) == c31Var) {
                            return c31Var;
                        }
                        return kr6Var;
                    }
                }
                j91Var = new j91(this, j21Var);
                Object obj32 = j91Var.a;
                i = j91Var.b;
                if (i == 0) {
                }
            case 1:
                z91 z91Var = (z91) obj2;
                return ((z91Var.l.l() instanceof xw1) || (g = z91Var.g(true, j21Var)) != c31Var) ? kr6Var : g;
            default:
                ((ca5) obj2).a = obj;
                throw new p0(this);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
