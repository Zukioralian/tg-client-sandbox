package org.telegram.ui.Opexgram;

public abstract class zn8 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bz1 bz1Var, k21 k21Var) {
        Exception e = null;
        nz1 nz1Var;
        int i;
        ca5 ca5Var;
        p0 e;
        k91 k91Var;
        if (k21Var instanceof nz1) {
            nz1Var = (nz1) k21Var;
            int i2 = nz1Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nz1Var.d = i2 - Integer.MIN_VALUE;
                Object obj = nz1Var.c;
                i = nz1Var.d;
                if (i != 0) {
                    a09.b(obj);
                    ca5 ca5Var2 = new ca5();
                    k91 k91Var2 = new k91(ca5Var2, (byte) 2);
                    try {
                        nz1Var.a = ca5Var2;
                        nz1Var.b = k91Var2;
                        nz1Var.d = 1;
                        Object g = bz1Var.g(k91Var2, nz1Var);
                        Object obj2 = c31.a;
                        if (g == obj2) {
                            return obj2;
                        }
                        ca5Var = ca5Var2;
                    } catch (p0 e2) {
                        ca5Var = ca5Var2;
                        e = e2;
                        k91Var = k91Var2;
                        if (e.a != k91Var) {
                            throw e;
                        }
                        return ca5Var.a;
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k91Var = nz1Var.b;
                    ca5Var = nz1Var.a;
                    try {
                        a09.b(obj);
                    } catch (p0 e3) {
                        e = e3;
                        if (e.a != k91Var) {
                        }
                        return ca5Var.a;
                    }
                }
                return ca5Var.a;
            }
        }
        nz1Var = new nz1(k21Var);
        Object obj3 = nz1Var.c;
        i = nz1Var.d;
        if (i != 0) {
        }
        return ca5Var.a;
    }
}
