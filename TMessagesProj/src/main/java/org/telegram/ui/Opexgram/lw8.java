package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class lw8 extends t69 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public lw8(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // t69
    public final void a(q99 q99Var, q99 q99Var2) {
        this.b.lazySet(q99Var, q99Var2);
    }

    @Override // t69
    public final void b(q99 q99Var, Thread thread) {
        this.a.lazySet(q99Var, thread);
    }

    @Override // t69
    public final boolean c(ue9 ue9Var, zl8 zl8Var, zl8 zl8Var2) {
        return v89.a(this.d, ue9Var, zl8Var, zl8Var2);
    }

    @Override // t69
    public final boolean d(ue9 ue9Var, Object obj, Object obj2) {
        return v89.a(this.e, ue9Var, obj, obj2);
    }

    @Override // t69
    public final boolean e(ue9 ue9Var, q99 q99Var, q99 q99Var2) {
        return v89.a(this.c, ue9Var, q99Var, q99Var2);
    }
}
