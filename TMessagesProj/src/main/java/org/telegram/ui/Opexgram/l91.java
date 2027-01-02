package org.telegram.ui.Opexgram;

public final class l91 extends qb6 implements j42 {
    public u71 a;
    public byte b;
    public /* synthetic */ Object c;
    public final /* synthetic */ z91 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l91(z91 z91Var, j21 j21Var) {
        super(2, j21Var);
        this.d = z91Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        l91 l91Var = new l91(this.d, j21Var);
        l91Var.c = obj;
        return l91Var;
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((l91) create((cz1) obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:

        if (r2.c(r8, r12) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:

        if ((r0 instanceof xw1) == false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        try {
        cz1 cz1Var;
        Object obj2;
        byte b = this.b;
        byte b2 = 1;
        kr6 kr6Var = kr6.a;
        z91 z91Var = this.d;
        j21 j21Var = null;
        c31 c31Var = c31.a;
        if (b == 0) {
            a09.b(obj);
            cz1 cz1Var2 = (cz1) this.c;
            this.c = cz1Var2;
            this.b = (byte) 1;
            Object c = nw7.c(z91Var.c.c(), new p91(z91Var, j21Var, b2), this);
            if (c != c31Var) {
                cz1Var = cz1Var2;
                obj = c;
            }
        }
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    a09.b(obj);
                    return kr6Var;
                }
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.a;
            cz1Var = (cz1) this.c;
            a09.b(obj);
            gz1 gz1Var = new gz1(new j53(new pr1(new pr1(new pr1(new f91(z91Var, j21Var, (byte) 0), (j56) z91Var.l.a, (byte) 5), new g91(2, null), (byte) 7), new h91(obj2, null, (byte) 0), (byte) 6), (byte) 10), new i91(z91Var, (j21) null));
            this.c = null;
            this.a = null;
            this.b = (byte) 3;
            if (!(cz1Var instanceof wf6)) {
                throw ((wf6) cz1Var).a;
            }
            Object g = gz1Var.g(cz1Var, this);
            if (g != c31Var) {
                g = kr6Var;
            }
            return g == c31Var ? c31Var : kr6Var;
        }
        cz1 cz1Var3 = (cz1) this.c;
        a09.b(obj);
        cz1Var = cz1Var3;
        obj2 = (h56) obj;
        if (obj2 instanceof u71) {
            u71 u71Var = (u71) obj2;
            Object obj3 = u71Var.b;
            this.c = cz1Var;
            this.a = u71Var;
            this.b = (byte) 2;
        } else {
            if (obj2 instanceof xq6) {
                le6.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            if (obj2 instanceof r85) {
                throw ((r85) obj2).b;
            }
        }
        gz1 gz1Var2 = new gz1(new j53(new pr1(new pr1(new pr1(new f91(z91Var, j21Var, (byte) 0), (j56) z91Var.l.a, (byte) 5), new g91(2, null), (byte) 7), new h91(obj2, null, (byte) 0), (byte) 6), (byte) 10), new i91(z91Var, (j21) null));
        this.c = null;
        this.a = null;
        this.b = (byte) 3;
        if (!(cz1Var instanceof wf6)) {
        }

        return null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
