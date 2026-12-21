package org.telegram.ui.Opexgram;

public final class c91 {
    public final /* synthetic */ dy3 a;
    public final /* synthetic */ z95 b;
    public final /* synthetic */ ca5 c;
    public final /* synthetic */ z91 d;

    public c91(dy3 dy3Var, z95 z95Var, ca5 ca5Var, z91 z91Var) {
        this.a = dy3Var;
        this.b = z95Var;
        this.c = ca5Var;
        this.d = z91Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0084, code lost:

        if (r10.c(r0) != r6) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #2 {all -> 0x00c9, blocks: (B:27:0x004b, B:28:0x00a1, B:30:0x00a9), top: B:26:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r4v3, types: [dy3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i81 i81Var, k21 k21Var) {
        b91 b91Var;
        int i;
        z95 z95Var;
        ca5 ca5Var;
        z91 z91Var;
        fy3 fy3Var;
        j42 j42Var;
        dy3 dy3Var;
        dy3 dy3Var2;
        ca5 ca5Var2;
        Object obj;
        try {
            if (k21Var instanceof b91) {
                b91Var = (b91) k21Var;
                int i2 = b91Var.l;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    b91Var.l = i2 - Integer.MIN_VALUE;
                    Object obj2 = b91Var.f;
                    i = b91Var.l;
                    c31 c31Var = c31.a;
                    if (i != 0) {
                        a09.b(obj2);
                        b91Var.a = i81Var;
                        dy3 dy3Var3 = this.a;
                        b91Var.b = dy3Var3;
                        z95Var = this.b;
                        b91Var.c = z95Var;
                        ca5Var = this.c;
                        b91Var.d = ca5Var;
                        z91Var = this.d;
                        b91Var.e = z91Var;
                        b91Var.l = 1;
                        fy3Var = (fy3) dy3Var3;
                        j42Var = i81Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    le6.f("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = b91Var.c;
                                ca5Var2 = (ca5) b91Var.b;
                                dy3Var = (dy3) b91Var.a;
                                try {
                                    a09.b(obj2);
                                    ca5Var2.a = obj;
                                    Object obj3 = ca5Var2.a;
                                    ((fy3) dy3Var).e(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((fy3) dy3Var).e(null);
                                    throw th;
                                }
                            }
                            z91Var = (z91) b91Var.c;
                            ca5Var2 = (ca5) b91Var.b;
                            dy3Var2 = (dy3) b91Var.a;
                            try {
                                a09.b(obj2);
                                if (!em2.a(obj2, ca5Var2.a)) {
                                    dy3Var = dy3Var2;
                                    Object obj32 = ca5Var2.a;
                                    ((fy3) dy3Var).e(null);
                                    return obj32;
                                }
                                b91Var.a = dy3Var2;
                                b91Var.b = ca5Var2;
                                b91Var.c = obj2;
                                b91Var.l = 3;
                                if (z91Var.i(obj2, false, b91Var) != c31Var) {
                                    obj = obj2;
                                    dy3Var = dy3Var2;
                                    ca5Var2.a = obj;
                                    Object obj322 = ca5Var2.a;
                                    ((fy3) dy3Var).e(null);
                                    return obj322;
                                }
                                return c31Var;
                            } catch (Throwable th2) {
                                th = th2;
                                dy3Var = dy3Var2;
                                ((fy3) dy3Var).e(null);
                                throw th;
                            }
                        }
                        z91Var = b91Var.e;
                        ca5 ca5Var3 = b91Var.d;
                        z95Var = (z95) b91Var.c;
                        dy3 r4 = (dy3) b91Var.b;
                        j42 j42Var2 = (j42) b91Var.a;
                        a09.b(obj2);
                        ca5Var = ca5Var3;
                        j42Var = j42Var2;
                        fy3Var = r4;
                    }
                    if (!z95Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ca5Var.a;
                    b91Var.a = fy3Var;
                    b91Var.b = ca5Var;
                    b91Var.c = z91Var;
                    b91Var.d = null;
                    b91Var.e = null;
                    b91Var.l = 2;
                    Object invoke = j42Var.invoke(obj4, b91Var);
                    if (invoke != c31Var) {
                        dy3Var2 = fy3Var;
                        obj2 = invoke;
                        ca5Var2 = ca5Var;
                        if (!em2.a(obj2, ca5Var2.a)) {
                        }
                    }
                    return c31Var;
                }
            }
            if (!z95Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            dy3Var = fy3Var;
            ((fy3) dy3Var).e(null);
            throw th;
        }
        b91Var = new b91(this, k21Var);
        Object obj22 = b91Var.f;
        i = b91Var.l;
        c31 c31Var2 = c31.a;
        if (i != 0) {
        }
    }
}
