package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicInteger;

public final class yv5 {
    public final fy3 a = new fy3();
    public final vg5 b = new vg5((byte) 5);
    public final w72 c = new w72((Object) new xv5(2, null), (byte) 27);

    public yv5(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [yv5] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [fy3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(v32 v32Var, j21 j21Var) {
        vv5 vv5Var;
        int i;
        Object obj;
        Object obj2;
        try {
            if (j21Var instanceof vv5) {
                vv5Var = (vv5) j21Var;
                int i2 = vv5Var.e;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    vv5Var.e = i2 - Integer.MIN_VALUE;
                    Object obj3 = vv5Var.c;
                    i = vv5Var.e;
                    c31 c31Var = c31.a;
                    if (i != 0) {
                        a09.b(obj3);
                        vv5Var.a = v32Var;
                        fy3 fy3Var = this.a;
                        vv5Var.b = fy3Var;
                        vv5Var.e = 1;
                        Object c = fy3Var.c(vv5Var);
                        obj = fy3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (dy3) vv5Var.a;
                            a09.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = vv5Var.b;
                        v32Var = (v32) vv5Var.a;
                        a09.b(obj3);
                        obj = obj5;
                    }
                    vv5Var.a = obj;
                    vv5Var.b = null;
                    vv5Var.e = 2;
                    obj3 = v32Var.invoke(vv5Var);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            vv5Var.a = obj;
            vv5Var.b = null;
            vv5Var.e = 2;
            obj3 = v32Var.invoke(vv5Var);
            obj2 = obj;
        } finally {
            ((fy3) this).e(null);
        }
        vv5Var = new vv5(this, j21Var);
        Object obj32 = vv5Var.c;
        i = vv5Var.e;
        c31 c31Var2 = c31.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(j42 j42Var, j21 j21Var) {
        wv5 wv5Var;
        int i;
        fy3 fy3Var;
        boolean z;
        Throwable th;
        if (j21Var instanceof wv5) {
            wv5Var = (wv5) j21Var;
            int i2 = wv5Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wv5Var.e = i2 - Integer.MIN_VALUE;
                Object obj = wv5Var.c;
                i = wv5Var.e;
                if (i != 0) {
                    a09.b(obj);
                    fy3 fy3Var2 = this.a;
                    boolean d = fy3Var2.d();
                    try {
                        Object valueOf = Boolean.valueOf(d);
                        wv5Var.a = fy3Var2;
                        wv5Var.b = d;
                        wv5Var.e = 1;
                        Object invoke = j42Var.invoke(valueOf, wv5Var);
                        Object obj2 = c31.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        fy3Var = fy3Var2;
                        z = d;
                        obj = invoke;
                    } catch (Throwable th2) {
                        fy3Var = fy3Var2;
                        z = d;
                        th = th2;
                        if (z) {
                            fy3Var.e(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = wv5Var.b;
                    fy3Var = wv5Var.a;
                    try {
                        a09.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    fy3Var.e(null);
                }
                return obj;
            }
        }
        wv5Var = new wv5(this, j21Var);
        Object obj3 = wv5Var.c;
        i = wv5Var.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
