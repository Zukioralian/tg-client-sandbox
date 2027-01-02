package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

public final class c87 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(ConnectionsManager.RequestFlagNeedQuickAck);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        try {
        Unsafe unsafe = ak.a;
        f = unsafe.objectFieldOffset(c87.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(c87.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(c87.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(c87.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(c87.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(c87.class.getDeclaredField("blockingTasksInBuffer$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final int a() {
        return ak.a.getIntVolatile(this, g) - ak.a.getIntVolatile(this, e);
    }

    public final qd6 b() {
        qd6 qd6Var;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            c87 c87Var = this;
            if (unsafe.compareAndSwapInt(c87Var, j, intVolatile, intVolatile + 1) && (qd6Var = (qd6) c87Var.a.getAndSet(i, null)) != null) {
                if (qd6Var.b) {
                    c.decrementAndGet(c87Var);
                }
                return qd6Var;
            }
        }
    }

    public final qd6 c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        qd6 qd6Var = (qd6) atomicReferenceArray.get(i2);
        if (qd6Var != null && qd6Var.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, qd6Var, null)) {
                if (atomicReferenceArray.get(i2) != qd6Var) {
                }
            }
            if (z) {
                c.decrementAndGet(this);
            }
            return qd6Var;
        }
        return null;
    }
}
