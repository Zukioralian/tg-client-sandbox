package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class s2 extends eu7 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public s2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // eu7
    public final boolean a(w2 w2Var, r2 r2Var, r2 r2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(w2Var, r2Var, r2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(w2Var) == r2Var);
        return false;
    }

    @Override // eu7
    public final boolean b(w2 w2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(w2Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(w2Var) == obj);
        return false;
    }

    @Override // eu7
    public final boolean c(w2 w2Var, v2 v2Var, v2 v2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(w2Var, v2Var, v2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(w2Var) == v2Var);
        return false;
    }

    @Override // eu7
    public final void d(v2 v2Var, v2 v2Var2) {
        this.b.lazySet(v2Var, v2Var2);
    }

    @Override // eu7
    public final void e(v2 v2Var, Thread thread) {
        this.a.lazySet(v2Var, thread);
    }
}
