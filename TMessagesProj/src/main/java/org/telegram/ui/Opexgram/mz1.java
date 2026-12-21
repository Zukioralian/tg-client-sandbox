package org.telegram.ui.Opexgram;

public final class mz1 implements cz1 {
    public final /* synthetic */ g91 a;
    public final /* synthetic */ cz1 b;

    public mz1(g91 g91Var, cz1 cz1Var) {
        this.a = g91Var;
        this.b = cz1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:

        if (r8.c(r7, r0) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:

        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:

        if (r8 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // cz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, j21 j21Var) {
        lz1 lz1Var;
        Object obj2;
        int i;
        boolean z;
        if (j21Var instanceof lz1) {
            lz1Var = (lz1) j21Var;
            int i2 = lz1Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lz1Var.c = i2 - Integer.MIN_VALUE;
                obj2 = lz1Var.b;
                i = lz1Var.c;
                z = true;
                c31 c31Var = c31.a;
                if (i != 0) {
                    a09.b(obj2);
                    lz1Var.a = this;
                    lz1Var.e = obj;
                    lz1Var.c = 1;
                    obj2 = this.a.invoke(obj, lz1Var);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        this = lz1Var.a;
                        a09.b(obj2);
                        if (z) {
                            return kr6.a;
                        }
                        throw new p0(this);
                    }
                    obj = lz1Var.e;
                    this = lz1Var.a;
                    a09.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    z = false;
                } else {
                    cz1 cz1Var = this.b;
                    lz1Var.a = this;
                    lz1Var.e = null;
                    lz1Var.c = 2;
                }
                if (z) {
                }
            }
        }
        lz1Var = new lz1(this, j21Var);
        obj2 = lz1Var.b;
        i = lz1Var.c;
        z = true;
        c31 c31Var2 = c31.a;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
        if (z) {
        }
    }
}
