package org.telegram.ui.Opexgram;

public final class t91 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ boolean c;
    public final /* synthetic */ z91 d;
    public final /* synthetic */ int e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t91(z91 z91Var, int i, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.d = z91Var;
        this.e = i;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        int i = this.e;
        z91 z91Var = this.d;
        switch (b) {
            case 0:
                t91 t91Var = new t91(z91Var, i, j21Var, (byte) 0);
                t91Var.c = ((Boolean) obj).booleanValue();
                return t91Var;
            default:
                t91 t91Var2 = new t91(z91Var, i, j21Var, (byte) 1);
                t91Var2.c = ((Boolean) obj).booleanValue();
                return t91Var2;
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        j21 j21Var = (j21) obj2;
        switch (b) {
        }
        return ((t91) create(bool, j21Var)).invokeSuspend(kr6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        int i = this.e;
        Object c31Var = c31.a;
        z91 z91Var = this.d;
        switch (b) {
            case 0: {
                byte state = this.b;
                boolean z3;
                if (state != 0) {
                    if (state != 1) {
                        if (state != 2) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z3 = this.c;
                        Throwable th = (Throwable) this.f;
                        a09.b(obj);
                        i = ((Number) obj).intValue();
                        return new gr4(new r85(i, th), Boolean.valueOf(z3));
                    }
                    z3 = this.c;
                    try {
                        a09.b(obj);
                    } catch (Throwable th2) {
                        if (z3) {
                            yv5 b2 = z91Var.b();
                            this.f = th2;
                            this.c = z3;
                            this.b = (byte) 2;
                            Integer a = b2.a();
                            if (a == c31Var) {
                                return c31Var;
                            }
                            i = a.intValue();
                        }
                        return new gr4(new r85(i, th2), Boolean.valueOf(z3));
                    }
                    return new gr4((h56) obj, Boolean.valueOf(z3));
                }
                a09.b(obj);
                z3 = this.c;
                try {
                    this.c = z3;
                    this.b = (byte) 1;
                    obj = z91Var.h(z3, this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                } catch (Throwable th2) {
                    if (z3) {
                        yv5 b3 = z91Var.b();
                        this.f = th2;
                        this.c = z3;
                        this.b = (byte) 2;
                        Integer a2 = b3.a();
                        if (a2 == c31Var) {
                            return c31Var;
                        }
                        i = a2.intValue();
                    }
                    return new gr4(new r85(i, th2), Boolean.valueOf(z3));
                }
                return new gr4((h56) obj, Boolean.valueOf(z3));
            }
            default: {
                byte b3 = this.b;
                boolean z2;
                if (b3 == 0) {
                    a09.b(obj);
                    z2 = this.c;
                    this.c = z2;
                    this.b = (byte) 1;
                    obj = ((tv1) z91Var.p.a()).a(new i91(3, (j21) null), this);
                    if (obj == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Object obj2 = this.f;
                        a09.b(obj);
                        i = ((Number) obj).intValue();
                        obj = obj2;
                        return new u71(obj, obj == null ? obj.hashCode() : 0, i);
                    }
                    z2 = this.c;
                    a09.b(obj);
                }
                if (z2) {
                    yv5 b4 = z91Var.b();
                    this.f = obj;
                    this.b = (byte) 2;
                    Integer a3 = b4.a();
                    if (a3 == c31Var) {
                        return c31Var;
                    }
                    Object obj3 = obj;
                    obj = a3;
                    i = ((Number) obj).intValue();
                    obj = obj3;
                }
                return new u71(obj, obj == null ? obj.hashCode() : 0, i);
            }
        }
    }
}
