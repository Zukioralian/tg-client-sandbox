package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ud0 extends sm5 {
    public final l40 g;
    public final /* synthetic */ AtomicReferenceArray h;

    public ud0(long j, ud0 ud0Var, l40 l40Var, int i) {
        super(j, ud0Var, i);
        this.g = l40Var;
        this.h = new AtomicReferenceArray(n40.b << 1);
    }

    @Override // sm5
    public final int g() {
        return n40.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0042, code lost:

        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0045, code lost:

        if (r0 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0047, code lost:

        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004a, code lost:

        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:

        return;
     */
    @Override // sm5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, t21 t21Var) {
        int i2 = n40.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.h.get(i << 1);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof e07;
            l40 l40Var = this.g;
            if (z2 || (l instanceof f07)) {
                if (k(i, l, z ? n40.j : n40.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        l40Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (l == n40.j || l == n40.k) {
                    break;
                }
                if (l != n40.g && l != n40.f) {
                    if (l == n40.i || l == n40.d || l == n40.l) {
                        return;
                    }
                    h12.o(l, "unexpected state: ");
                    return;
                }
            }
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.h.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            l40 l40Var = this.g;
            l40Var.getClass();
            l40Var.F((this.d * n40.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, j01 j01Var) {
        this.h.set((i << 1) + 1, j01Var);
    }
}
