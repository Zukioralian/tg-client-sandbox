package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public class ko2 extends wo2 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko2() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ak.a;
        long j = wo2.a;
        us0 us0Var = (us0) unsafe.getObjectVolatile(this, j);
        vs0 vs0Var = us0Var instanceof vs0 ? (vs0) us0Var : null;
        if (vs0Var != null) {
            wo2 j2 = vs0Var.j();
            while (!j2.s()) {
                us0 us0Var2 = (us0) ak.a.getObjectVolatile(j2, j);
                vs0 vs0Var2 = us0Var2 instanceof vs0 ? (vs0) us0Var2 : null;
                if (vs0Var2 != null) {
                    j2 = vs0Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // wo2
    public final boolean s() {
        return this.d;
    }

    @Override // wo2
    public final boolean t() {
        return true;
    }
}
