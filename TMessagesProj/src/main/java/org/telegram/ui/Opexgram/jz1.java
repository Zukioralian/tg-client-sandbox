package org.telegram.ui.Opexgram;

public final class jz1 implements cz1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final qb6 d;

    public jz1(cz1 cz1Var, t21 t21Var) {
        this.b = t21Var;
        this.c = qm7.b(t21Var);
        this.d = new f81(cz1Var, null, (byte) 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:

        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // cz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, j21 j21Var) {
        iz1 iz1Var;
        Object obj2;
        int i;
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        c31 c31Var = c31.a;
        qb6 qb6Var = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (j21Var instanceof iz1) {
                    iz1Var = (iz1) j21Var;
                    int i2 = iz1Var.e;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        iz1Var.e = i2 - Integer.MIN_VALUE;
                        obj2 = iz1Var.c;
                        i = iz1Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = iz1Var.b;
                                    this = iz1Var.a;
                                    a09.b(obj2);
                                } else if (i != 3) {
                                    le6.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            a09.b(obj2);
                            return kr6Var;
                        }
                        a09.b(obj2);
                        if (!((z95) obj4).a) {
                            iz1Var.a = this;
                            iz1Var.b = obj;
                            iz1Var.e = 2;
                            obj2 = ((h91) qb6Var).invoke(obj, iz1Var);
                            break;
                        } else {
                            iz1Var.e = 1;
                            if (((cz1) obj3).c(obj, iz1Var) != c31Var) {
                                return kr6Var;
                            }
                        }
                        return c31Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return kr6Var;
                        }
                        ((z95) this.b).a = true;
                        cz1 cz1Var = (cz1) this.c;
                        iz1Var.a = null;
                        iz1Var.b = null;
                        iz1Var.e = 3;
                        if (cz1Var.c(obj, iz1Var) != c31Var) {
                            return kr6Var;
                        }
                        return c31Var;
                    }
                }
                iz1Var = new iz1(this, j21Var);
                obj2 = iz1Var.c;
                i = iz1Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = jy7.a((t21) obj4, obj, obj3, (f81) qb6Var, j21Var);
                return a == c31Var ? a : kr6Var;
        }
    }

    public jz1(z95 z95Var, cz1 cz1Var, h91 h91Var) {
        this.b = z95Var;
        this.c = cz1Var;
        this.d = h91Var;
    }
}
