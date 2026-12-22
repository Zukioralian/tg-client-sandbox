package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class ml9 extends ba9 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public ml9(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // ba9
    public final ll9 a(rl9 rl9Var) {
        return (ll9) this.d.getAndSet(rl9Var, ll9.d);
    }

    @Override // ba9
    public final pl9 b(rl9 rl9Var) {
        return (pl9) this.c.getAndSet(rl9Var, pl9.c);
    }

    @Override // ba9
    public final void c(pl9 pl9Var, pl9 pl9Var2) {
        this.b.lazySet(pl9Var, pl9Var2);
    }

    @Override // ba9
    public final void d(pl9 pl9Var, Thread thread) {
        this.a.lazySet(pl9Var, thread);
    }

    @Override // ba9
    public final boolean e(rl9 rl9Var, ll9 ll9Var, ll9 ll9Var2) {
        return ea9.a(this.d, rl9Var, ll9Var, ll9Var2);
    }

    @Override // ba9
    public final boolean f(rl9 rl9Var, Object obj, Object obj2) {
        return ea9.a(this.e, rl9Var, obj, obj2);
    }

    @Override // ba9
    public final boolean g(rl9 rl9Var, pl9 pl9Var, pl9 pl9Var2) {
        return ea9.a(this.c, rl9Var, pl9Var, pl9Var2);
    }
}
