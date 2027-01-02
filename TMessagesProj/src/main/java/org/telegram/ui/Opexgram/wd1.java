package org.telegram.ui.Opexgram;
import android.content.IntentFilter;
import android.transition.Transition;

public final class wd1 extends vd1 {
    public final Object c;
    public final boolean d;
    public final Object e;

    public wd1(nx5 nx5Var, e90 e90Var, boolean z, boolean z2) {
        super(nx5Var, e90Var);
        int i = nx5Var.a;
        m12 m12Var = nx5Var.c;
        if (i == 2) {
            this.c = z ? m12Var.getReenterTransition() : m12Var.getEnterTransition();
            this.d = z ? m12Var.getAllowReturnTransitionOverlap() : m12Var.getAllowEnterTransitionOverlap();
        } else {
            this.c = z ? m12Var.getReturnTransition() : m12Var.getExitTransition();
            this.d = true;
        }
        if (!z2) {
            this.e = null;
        } else if (z) {
            this.e = m12Var.getSharedElementReturnTransition();
        } else {
            this.e = m12Var.getSharedElementEnterTransition();
        }
    }

    public final c32 k(Object obj) {
        if (obj == null) {
            return null;
        }
        c32 c32Var = x22.a;
        boolean z = obj instanceof Transition;
        if (z) {
            return c32Var;
        }
        c32 c32Var2 = x22.b;
        if (c32Var2 != null && z) {
            return c32Var2;
        }
        StringBuilder sb = new StringBuilder("Transition ");
        sb.append(obj);
        m12 m12Var = ((nx5) this.a).c;
        sb.append(" for fragment ");
        sb.append(m12Var);
        sb.append(" is not a valid framework Transition or AndroidX Transition");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // vd1
    public final android.content.IntentFilter e() {
        throw new AbstractMethodError();
    }

    @Override // vd1
    public final int f() {
        throw new AbstractMethodError();
    }

    @Override // vd1
    public final void i() {
        throw new AbstractMethodError();
    }
}
