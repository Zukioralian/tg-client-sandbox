package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class mo2 extends l03 implements ek1, hk2 {
    public wo2 d;

    @Override // hk2
    public final p14 b() {
        return null;
    }

    @Override // ek1
    public final void dispose() {
        mo2 current = this;
        wo2 job = current.j();
        while (true) {
            Object state = job.v();
            if (state instanceof mo2) {
                if (state != current) {
                    return;
                }
                while (true) {
                    Unsafe unsafe = ak.a;
                    long stateOffset = wo2.b;
                    if (unsafe.compareAndSwapObject(job, stateOffset, state, zj7.g)) {
                        return;
                    }
                    if (unsafe.getObjectVolatile(job, stateOffset) != state) {
                        break;
                    }
                }
            } else {
                if (!(state instanceof hk2) || ((hk2) state).b() == null) {
                    return;
                }
                while (true) {
                    Object next = current.f();
                    if (next instanceof yb5 || next == current) {
                        return;
                    }
                    next.getClass();
                    l03 successor = (l03) next;
                    Unsafe unsafe = ak.a;
                    long removedOffset = l03.c;
                    yb5 removed = (yb5) unsafe.getObjectVolatile(successor, removedOffset);
                    if (removed == null) {
                        removed = new yb5(successor);
                        unsafe.putObjectVolatile(successor, removedOffset, removed);
                    }
                    while (true) {
                        Unsafe retryUnsafe = ak.a;
                        long nextOffset = l03.a;
                        mo2 receiver = current;
                        if (retryUnsafe.compareAndSwapObject(receiver, nextOffset, next, removed)) {
                            successor.d();
                            return;
                        }
                        current = receiver;
                        if (retryUnsafe.getObjectVolatile(receiver, nextOffset) != next) {
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // hk2
    public final boolean isActive() {
        return true;
    }

    public final wo2 j() {
        wo2 wo2Var = this.d;
        if (wo2Var != null) {
            return wo2Var;
        }
        em2.c("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override // l03
    public final String toString() {
        return getClass().getSimpleName() + '@' + ea1.a(this) + "[job@" + ea1.a(j()) + ']';
    }
}
