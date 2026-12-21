package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class io5 extends sm5 {
    public final /* synthetic */ AtomicReferenceArray g;

    public io5(long j, io5 io5Var, int i) {
        super(j, io5Var, i);
        this.g = new AtomicReferenceArray(ho5.f);
    }

    @Override // sm5
    public final int g() {
        return ho5.f;
    }

    @Override // sm5
    public final void h(int i, t21 t21Var) {
        this.g.set(i, ho5.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
