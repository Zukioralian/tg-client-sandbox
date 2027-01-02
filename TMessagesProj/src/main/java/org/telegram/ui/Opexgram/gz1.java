package org.telegram.ui.Opexgram;

public final class gz1 implements bz1 {
    public final /* synthetic */ j53 a;
    public final /* synthetic */ i91 b;

    public gz1(j53 j53Var, i91 i91Var) {
        this.a = j53Var;
        this.b = i91Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:

        if (r10.g(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:

        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:

        r10 = new wf6(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:

        if (yn8.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:

        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // bz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cz1 cz1Var, j21 j21Var) {
        try {
        fz1 fz1Var;
        if (j21Var instanceof fz1) {
            fz1Var = (fz1) j21Var;
            int i = fz1Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fz1Var.b = i - Integer.MIN_VALUE;
            } else {
                fz1Var = new fz1(this, j21Var);
            }
        } else {
            fz1Var = new fz1(this, j21Var);
        }
        Object obj = fz1Var.a;
        int i2 = fz1Var.b;
        c31 c31Var = c31.a;
        gz1 self = this;
        if (i2 != 0) {
            if (i2 == 1) {
                cz1Var = fz1Var.e;
                self = (gz1) fz1Var.d;
                try {
                    a09.b(obj);
                } catch (Throwable th) {
                    wf6 wf6Var = new wf6(th);
                    i91 i91Var = self.b;
                    fz1Var.d = th;
                    fz1Var.e = null;
                    fz1Var.b = 2;
                    Object obj2 = yn8.a(wf6Var, i91Var, th, fz1Var);
                    if (obj2 == c31Var) {
                        return c31Var;
                    }
                    throw th;
                }
            } else if (i2 == 2) {
                Throwable th2 = (Throwable) fz1Var.d;
                a09.b(obj);
                throw th2;
            } else if (i2 == 3) {
                pi5 pi5Var = (pi5) fz1Var.d;
                try {
                    a09.b(obj);
                    pi5Var.releaseIntercepted();
                    return kr6.a;
                } catch (Throwable th3) {
                    pi5Var.releaseIntercepted();
                    throw th3;
                }
            } else {
                le6.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            a09.b(obj);
            try {
                Object obj3 = self.a.g(cz1Var, fz1Var);
                if (obj3 == c31Var) {
                    return c31Var;
                }
            } catch (Throwable th4) {
                wf6 wf6Var2 = new wf6(th4);
                i91 i91Var2 = self.b;
                fz1Var.d = th4;
                fz1Var.e = null;
                fz1Var.b = 2;
                Object obj4 = yn8.a(wf6Var2, i91Var2, th4, fz1Var);
                if (obj4 == c31Var) {
                    return c31Var;
                }
                throw th4;
            }
        }
        pi5 pi5Var2 = new pi5(cz1Var, fz1Var.getContext());
        try {
            Object obj5 = self.b.a(pi5Var2, null, fz1Var);
            if (obj5 == c31Var) {
                return c31Var;
            }
            pi5Var2.releaseIntercepted();
            return kr6.a;
        } catch (Throwable th5) {
            pi5Var2.releaseIntercepted();
            throw th5;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
