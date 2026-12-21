package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public final class j15 extends z0 implements lb0, jo5 {
    public final l40 e;

    public j15(t21 t21Var, l40 l40Var) {
        super(t21Var, true);
        this.e = l40Var;
    }

    @Override // z0
    public final void P(Throwable th, boolean z) {
        if (this.e.c(th, false) || z) {
            return;
        }
        c18.a(this.d, th);
    }

    @Override // z0
    public final void Q(Object obj) {
        this.e.c(null, false);
    }

    @Override // jo5
    public final Object a(j21 j21Var, Object obj) {
        return this.e.a(j21Var, obj);
    }

    @Override // wo2, io2
    public final void cancel(CancellationException cancellationException) {
        Object v = v();
        if (v instanceof ux0) {
            return;
        }
        if ((v instanceof po2) && ((po2) v).d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new jo2(l(), null, this);
        }
        j(cancellationException);
    }

    @Override // jo5
    public final Object d(Object obj) {
        throw null;
    }

    @Override // wo2
    public final void j(CancellationException cancellationException) {
        CancellationException M = wo2.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
