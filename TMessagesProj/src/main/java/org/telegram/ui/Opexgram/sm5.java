package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

public abstract class sm5 extends zy0 implements r14 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(sm5.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ak.a.objectFieldOffset(sm5.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public sm5(long j, sm5 sm5Var, int i) {
        super(sm5Var);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // zy0
    public final boolean d() {
        return ak.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, t21 t21Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ak.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            sm5 sm5Var = this;
            if (unsafe.compareAndSwapInt(sm5Var, j, intVolatile, intVolatile + ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait)) {
                return true;
            }
            this = sm5Var;
        }
    }
}
