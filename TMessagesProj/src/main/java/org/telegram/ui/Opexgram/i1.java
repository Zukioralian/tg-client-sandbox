package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class i1 extends tt7 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public i1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // tt7
    public final boolean a(q1 q1Var, h1 h1Var, h1 h1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(q1Var, h1Var, h1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q1Var) == h1Var);
        return false;
    }

    @Override // tt7
    public final boolean b(q1 q1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(q1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q1Var) == obj);
        return false;
    }

    @Override // tt7
    public final boolean c(q1 q1Var, p1 p1Var, p1 p1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(q1Var, p1Var, p1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q1Var) == p1Var);
        return false;
    }

    @Override // tt7
    public final h1 d(q1 q1Var) {
        return (h1) this.d.getAndSet(q1Var, h1.d);
    }

    @Override // tt7
    public final p1 e(q1 q1Var) {
        return (p1) this.c.getAndSet(q1Var, p1.c);
    }

    @Override // tt7
    public final void f(p1 p1Var, p1 p1Var2) {
        this.b.lazySet(p1Var, p1Var2);
    }

    @Override // tt7
    public final void g(p1 p1Var, Thread thread) {
        this.a.lazySet(p1Var, thread);
    }
}
