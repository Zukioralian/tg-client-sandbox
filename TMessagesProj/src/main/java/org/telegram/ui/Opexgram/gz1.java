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
        fz1 fz1Var;
        int i;
        c31 c31Var;
        pi5 pi5Var;
        pi5 pi5Var2;
        i91 i91Var;
        try {
            if (j21Var instanceof fz1) {
                fz1Var = (fz1) j21Var;
                int i2 = fz1Var.b;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    fz1Var.b = i2 - Integer.MIN_VALUE;
                    Object obj = fz1Var.a;
                    i = fz1Var.b;
                    c31Var = c31.a;
                    if (i != 0) {
                        a09.b(obj);
                        j53 j53Var = this.a;
                        fz1Var.d = this;
                        fz1Var.e = cz1Var;
                        fz1Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) fz1Var.d;
                                a09.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            pi5Var2 = (pi5) fz1Var.d;
                            try {
                                a09.b(obj);
                                pi5Var2.releaseIntercepted();
                                return kr6.a;
                            } catch (Throwable th2) {
                                th = th2;
                                pi5Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        cz1Var = fz1Var.e;
                        this = (gz1) fz1Var.d;
                        a09.b(obj);
                    }
                    pi5Var = new pi5(cz1Var, fz1Var.getContext());
                    i91Var = this.b;
                    fz1Var.d = pi5Var;
                    fz1Var.e = null;
                    fz1Var.b = 3;
                    if (i91Var.a(pi5Var, null, fz1Var) != c31Var) {
                        pi5Var2 = pi5Var;
                        pi5Var2.releaseIntercepted();
                        return kr6.a;
                    }
                    return c31Var;
                }
            }
            i91Var = this.b;
            fz1Var.d = pi5Var;
            fz1Var.e = null;
            fz1Var.b = 3;
            if (i91Var.a(pi5Var, null, fz1Var) != c31Var) {
            }
            return c31Var;
        } catch (Throwable th3) {
            th = th3;
            pi5Var2 = pi5Var;
            pi5Var2.releaseIntercepted();
            throw th;
        }
        fz1Var = new fz1(this, j21Var);
        Object obj2 = fz1Var.a;
        i = fz1Var.b;
        c31Var = c31.a;
        if (i != 0) {
        }
        pi5Var = new pi5(cz1Var, fz1Var.getContext());
    }
}
