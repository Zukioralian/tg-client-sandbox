package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

public final class cv2 extends w21 implements xe1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater l = AtomicIntegerFieldUpdater.newUpdater(cv2.class, "runningWorkers$volatile");
    public static final /* synthetic */ long n;
    static {
        try {
            n = ak.a.objectFieldOffset(cv2.class.getDeclaredField("runningWorkers$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    public final /* synthetic */ xe1 c;
    public final w21 d;
    public final int e;
    public final m03 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public cv2(w21 w21Var, int i) {
        xe1 xe1Var = w21Var instanceof xe1 ? (xe1) w21Var : null;
        this.c = xe1Var == null ? ac1.a : xe1Var;
        this.d = w21Var;
        this.e = i;
        this.f = new m03();
        this.h = new Object();
    }

    @Override // xe1
    public final ek1 a(long j, pg6 pg6Var, t21 t21Var) {
        return this.c.a(j, pg6Var, t21Var);
    }

    @Override // xe1
    public final void b(long j, c90 c90Var) {
        this.c.b(j, c90Var);
    }

    @Override // w21
    public final void c(t21 t21Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
        Unsafe unsafe = ak.a;
        long j = n;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new z42(this, f, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable f() {
        while (true) {
            Runnable runnable = (Runnable) this.f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // w21
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
