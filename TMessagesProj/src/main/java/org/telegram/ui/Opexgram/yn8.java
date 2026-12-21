package org.telegram.ui.Opexgram;

public abstract class yn8 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(wf6 wf6Var, i91 i91Var, Throwable th, j21 j21Var) {
        ez1 ez1Var;
        int i;
        try {
            if (j21Var instanceof ez1) {
                ez1Var = (ez1) j21Var;
                int i2 = ez1Var.c;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ez1Var.c = i2 - Integer.MIN_VALUE;
                    Object obj = ez1Var.b;
                    i = ez1Var.c;
                    if (i != 0) {
                        a09.b(obj);
                        ez1Var.a = th;
                        ez1Var.c = 1;
                        Object a = i91Var.a(wf6Var, th, ez1Var);
                        Object obj2 = c31.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = ez1Var.a;
                        a09.b(obj);
                    }
                    return kr6.a;
                }
            }
            if (i != 0) {
            }
            return kr6.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                bn8.a(th2, th);
            }
            throw th2;
        }
        ez1Var = new ez1(j21Var);
        Object obj3 = ez1Var.b;
        i = ez1Var.c;
    }
}
