package org.telegram.ui.Opexgram;

public final class p91 extends qb6 implements j42 {
    public final /* synthetic */ byte a;
    public byte b;
    public final /* synthetic */ z91 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p91(z91 z91Var, j21 j21Var, byte b) {
        super(2, j21Var);
        this.a = b;
        this.c = z91Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        byte b = this.a;
        z91 z91Var = this.c;
        switch (b) {
            case 0:
                return new p91(z91Var, j21Var, (byte) 0);
            default:
                return new p91(z91Var, j21Var, (byte) 1);
        }
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        b31 b31Var = (b31) obj;
        j21 j21Var = (j21) obj2;
        switch (b) {
        }
        return ((p91) create(b31Var, j21Var)).invokeSuspend(kr6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:

        if (r10 == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:

        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:

        if (r5.e(r9) != r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:

        if (r10.g(r0, r9) == r4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:

        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x007c, code lost:

        if (r10 != r4) goto L36;
     */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        c31 c31Var = c31.a;
        z91 z91Var = this.c;
        switch (b) {
            case 0:
                byte b2 = this.b;
                kr6 kr6Var = kr6.a;
                if (b2 == 0) {
                    a09.b(obj);
                    ir5 ir5Var = z91Var.n;
                    this.b = (byte) 1;
                    Object h = ((rx0) ir5Var.c).h(this);
                    if (h != c31Var) {
                        h = kr6Var;
                        break;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            a09.b(obj);
                            return kr6Var;
                        }
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a09.b(obj);
                }
                bz1 bz1Var = z91Var.b().c;
                boolean z = bz1Var instanceof x42;
                j40 j40Var = j40.b;
                bz1 k = z ? ((x42) bz1Var).k(0, j40Var) : new ed0(bz1Var, zo1.a, 0, j40Var);
                k91 k91Var = new k91(z91Var, (byte) 1);
                this.b = (byte) 2;
                break;
            default:
                zd7 zd7Var = z91Var.l;
                byte b3 = this.b;
                try {
                    if (b3 == 0) {
                        a09.b(obj);
                        if (!(zd7Var.l() instanceof xw1)) {
                            this.b = (byte) 1;
                            break;
                        } else {
                            return zd7Var.l();
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                a09.b(obj);
                                return (h56) obj;
                            }
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        a09.b(obj);
                    }
                    this.b = (byte) 2;
                    obj = z91Var.g(false, this);
                    break;
                } catch (Throwable th) {
                    return new r85(-1, th);
                }
        }

        return null;
}
}
