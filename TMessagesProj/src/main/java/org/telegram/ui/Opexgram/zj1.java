package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public final class zj1 extends mk5 {
    public static final /* synthetic */ long f;
    static {
        try {
            f = ak.a.objectFieldOffset(zj1.class.getDeclaredField("_decision$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ int _decision$volatile;

    @Override // mk5, wo2
    public final void f(Object obj) {
        g(obj);
    }

    @Override // mk5, wo2
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ak.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    wi7.a(tr8.a(this.e), l08.a(obj));
                    return;
                } else {
                    le6.f("Already resumed");
                    return;
                }
            }
            zj1 zj1Var = this;
            if (unsafe.compareAndSwapInt(zj1Var, j, 0, 2)) {
                return;
            }
        }
    }

    public zj1(j21 j21Var, t21 t21Var) {
        super(j21Var, t21Var);
    }

}
