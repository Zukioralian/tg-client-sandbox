package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public abstract class sn8 {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:

        if (r1.c(r11, r0) == r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:12:0x002f, B:14:0x0056, B:17:0x0069, B:19:0x0071, B:21:0x0077, B:23:0x007d, B:25:0x0092, B:26:0x009a, B:28:0x009b, B:29:0x00a2, B:38:0x0041, B:41:0x004c), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008b -> B:13:0x008e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(cz1 cz1Var, j15 j15Var, boolean z, k21 k21Var) {
        try {
        dz1 dz1Var;
        int i = 0;
        k40 k40Var;
        k40 k40Var2;
        cz1 cz1Var2;
        try {
            if (k21Var instanceof dz1) {
                dz1Var = (dz1) k21Var;
                int i2 = dz1Var.f;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dz1Var.f = i2 - Integer.MIN_VALUE;
                    Object obj = dz1Var.e;
                    i = dz1Var.f;
                    c31 c31Var = c31.a;
                    if (i != 0) {
                        a09.b(obj);
                        if (cz1Var instanceof wf6) {
                            throw ((wf6) cz1Var).a;
                        }
                        l40 l40Var = j15Var.e;
                        l40Var.getClass();
                        k40Var = new k40(l40Var);
                        dz1Var.a = cz1Var;
                        dz1Var.b = j15Var;
                        dz1Var.c = k40Var;
                        dz1Var.d = z;
                        dz1Var.f = 1;
                        obj = k40Var.b(dz1Var);
                        if (obj != c31Var) {
                        }
                        return c31Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = dz1Var.d;
                        k40Var2 = dz1Var.c;
                        j15Var = dz1Var.b;
                        cz1Var2 = dz1Var.a;
                        a09.b(obj);
                        cz1 cz1Var3 = cz1Var2;
                        k40Var = k40Var2;
                        cz1Var = cz1Var3;
                        dz1Var.a = cz1Var;
                        dz1Var.b = j15Var;
                        dz1Var.c = k40Var;
                        dz1Var.d = z;
                        dz1Var.f = 1;
                        obj = k40Var.b(dz1Var);
                        if (obj != c31Var) {
                            k40 k40Var3 = k40Var;
                            cz1Var2 = cz1Var;
                            k40Var2 = k40Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    j15Var.cancel(null);
                                }
                                return kr6.a;
                            }
                            Object obj2 = k40Var2.a;
                            j01 j01Var = n40.p;
                            if (obj2 == j01Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            k40Var2.a = j01Var;
                            if (obj2 == n40.l) {
                                Throwable l = k40Var2.c.l();
                                int i3 = uy5.a;
                                throw l;
                            }
                            dz1Var.a = cz1Var2;
                            dz1Var.b = j15Var;
                            dz1Var.c = k40Var2;
                            dz1Var.d = z;
                            dz1Var.f = 2;
                        }
                        return c31Var;
                    }
                    z = dz1Var.d;
                    k40Var2 = dz1Var.c;
                    j15Var = dz1Var.b;
                    cz1Var2 = dz1Var.a;
                    a09.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    j15Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        dz1Var = new dz1(k21Var);
        Object obj3 = dz1Var.e;
        i = dz1Var.f;
        c31 c31Var2 = c31.a;

        return null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
