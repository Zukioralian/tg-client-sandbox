package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

public abstract class sm5 extends zy0 implements r14 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(sm5.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f;
    static {
        try {
            f = ak.a.objectFieldOffset(sm5.class.getDeclaredField("cleanedAndPointers$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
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
        sm5 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long offset = f;
            int state = unsafe.getIntVolatile(current, offset);
            if (state == current.g() && current.c() != null) {
                return false;
            }
            sm5 receiver = current;
            if (unsafe.compareAndSwapInt(receiver, offset, state, state + 65536)) {
                return true;
            }
            current = receiver;
        }
    }
}
