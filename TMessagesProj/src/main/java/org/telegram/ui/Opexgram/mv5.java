package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

public final class mv5 extends qb6 implements j42 {
    public f81 a;
    public byte b;
    public final /* synthetic */ ir5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv5(ir5 ir5Var, j21 j21Var) {
        super(2, j21Var);
        this.c = ir5Var;
    }

    @Override // ju
    public final j21 create(Object obj, j21 j21Var) {
        return new mv5(this.c, j21Var);
    }

    @Override // j42
    public final Object invoke(Object obj, Object obj2) {
        return ((mv5) create((b31) obj, (j21) obj2)).invokeSuspend(kr6.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0128, code lost:

        if (r2 == n40.n) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012a, code lost:

        r5.b();
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0134, code lost:

        throw new java.lang.IllegalStateException("unexpected");
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0169  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0159 -> B:6:0x015b). Please report as a decompilation issue!!! */
    @Override // ju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        try {
        ir5 ir5Var;
        f81 f81Var;
        Object obj2;
        f81 f81Var2;
        l40 l40Var;
        Object obj3 = null;
        l42 l42Var = null;
        ud0 ud0Var;
        byte b = this.b;
        byte b2 = 1;
        ir5 ir5Var2 = this.c;
        c31 c31Var = c31.a;
        if (b == 0) {
            a09.b(obj);
            if (((AtomicInteger) ((vg5) ir5Var2.e).b).get() <= 0) {
                le6.f("Check failed.");
                return null;
            }
            ns8.a(((b31) ir5Var2.b).c());
            f81Var2 = (f81) ir5Var2.c;
            l40Var = (l40) ir5Var2.d;
            this.a = f81Var2;
            this.b = b2;
            l40Var.getClass();
            AtomicLongFieldUpdater atomicLongFieldUpdater = l40.c;
            Unsafe unsafe = ak.a;
            long j = l40.s;
            ud0 ud0Var2 = (ud0) unsafe.getObjectVolatile(l40Var, j);
            while (!l40Var.s()) {
            }
            Throwable l = l40Var.l();
            int i = uy5.a;
            throw l;
        }
        if (b == 1) {
            f81Var2 = this.a;
            a09.b(obj);
            ir5Var = ir5Var2;
            f81Var = null;
            obj2 = obj;
            this.a = f81Var;
            this.b = (byte) 2;
            if (f81Var2.invoke(obj2, this) != c31Var) {
            }
            return c31Var;
        }
        if (b != 2) {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        a09.b(obj);
        ir5 ir5Var3 = ir5Var2;
        if (((AtomicInteger) ((vg5) ir5Var3.e).b).decrementAndGet() != 0) {
            return kr6.a;
        }
        ir5Var2 = ir5Var3;
        b2 = 1;
        ns8.a(((b31) ir5Var2.b).c());
        f81Var2 = (f81) ir5Var2.c;
        l40Var = (l40) ir5Var2.d;
        this.a = f81Var2;
        this.b = b2;
        l40Var.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = l40.c;
        Unsafe unsafe2 = ak.a;
        long j2 = l40.s;
        ud0 ud0Var22 = (ud0) unsafe2.getObjectVolatile(l40Var, j2);
        while (!l40Var.s()) {
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(l40Var);
            ir5Var = ir5Var2;
            long j3 = n40.b;
            long j4 = andIncrement / j3;
            int i2 = (int) (andIncrement % j3);
            if (ud0Var22.d != j4) {
                ud0 h = l40Var.h(j4, ud0Var22);
                if (h != null) {
                    ud0Var22 = h;
                } else {
                    ir5Var2 = ir5Var;
                    continue;
                }
            }
            obj2 = l40Var.C(ud0Var22, i2, andIncrement, null);
            j01 j01Var = n40.m;
            if (obj2 == j01Var) {
                le6.f("unexpected");
                return null;
            }
            j01 j01Var2 = n40.o;
            if (obj2 != j01Var2) {
                if (obj2 == n40.n) {
                    c90 a = vx7.a(tr8.a(this));
                    try {
                        Object C = l40Var.C(ud0Var22, i2, andIncrement, a);
                        if (C != j01Var) {
                            if (C == j01Var2) {
                                if (andIncrement < l40Var.o()) {
                                    ud0Var22.b();
                                }
                                ud0 ud0Var3 = (ud0) ak.a.getObjectVolatile(l40Var, j2);
                                while (true) {
                                    if (!l40Var.s()) {
                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(l40Var);
                                        long j5 = n40.b;
                                        long j6 = andIncrement2 / j5;
                                        int i3 = (int) (andIncrement2 % j5);
                                        if (ud0Var3.d == j6) {
                                            ud0Var = ud0Var3;
                                        } else {
                                            ud0 h2 = l40Var.h(j6, ud0Var3);
                                            if (h2 != null) {
                                                ud0Var = h2;
                                            } else {
                                                continue;
                                            }
                                        }
                                        obj3 = l40Var.C(ud0Var, i3, andIncrement2, a);
                                        ud0 ud0Var4 = ud0Var;
                                        if (obj3 == n40.m) {
                                            a.a(ud0Var4, i3);
                                            break;
                                        }
                                        if (obj3 != n40.o) {
                                            break;
                                        }
                                        if (andIncrement2 < l40Var.o()) {
                                            ud0Var4.b();
                                        }
                                        ud0Var3 = ud0Var4;
                                    } else {
                                        a.resumeWith(new me5(l40Var.l()));
                                        break;
                                    }
                                }
                            } else {
                                obj3 = C;
                                ud0Var22.b();
                                l42Var = null;
                            }
                            a.A(obj3, l42Var);
                        } else {
                            a.a(ud0Var22, i2);
                        }
                        obj2 = a.q();
                    } catch (Throwable th) {
                        a.z();
                        throw th;
                    }
                } else {
                    ud0Var22.b();
                }
                if (obj2 != c31Var) {
                    f81Var = null;
                    this.a = f81Var;
                    this.b = (byte) 2;
                    if (f81Var2.invoke(obj2, this) != c31Var) {
                        ir5Var3 = ir5Var;
                        if (((AtomicInteger) ((vg5) ir5Var3.e).b).decrementAndGet() != 0) {
                        }
                    }
                }
                return c31Var;
            }
            if (andIncrement < l40Var.o()) {
                ud0Var22.b();
            }
            ir5Var2 = ir5Var;
        }
        Throwable l2 = l40Var.l();
        int i4 = uy5.a;
        throw l2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
