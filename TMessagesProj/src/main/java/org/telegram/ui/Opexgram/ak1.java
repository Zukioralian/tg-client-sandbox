package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public abstract class ak1 extends qd6 {
    public int c;

    public ak1(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract j21 d();

    public Throwable f(Object obj) {
        ux0 ux0Var = obj instanceof ux0 ? (ux0) obj : null;
        if (ux0Var != null) {
            return ux0Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        c18.a(d().getContext(), new f31("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            j21 d = d();
            d.getClass();
            yj1 yj1Var = (yj1) d;
            k21 k21Var = yj1Var.e;
            Object obj = yj1Var.h;
            t21 context = k21Var.getContext();
            Object c = qm7.c(context, obj);
            io2 io2Var = null;
            er6 c2 = c != qm7.a ? w08.c(k21Var, context, c) : null;
            try {
                t21 context2 = k21Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        io2Var = (io2) context2.get(ke2.c);
                    }
                }
                if (io2Var != null && !io2Var.isActive()) {
                    CancellationException cancellationException = io2Var.getCancellationException();
                    c(cancellationException);
                    k21Var.resumeWith(a09.a(cancellationException));
                } else if (f != null) {
                    k21Var.resumeWith(new me5(f));
                } else {
                    k21Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    qm7.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    qm7.a(context, c);
                }
                throw th;
            }
        } catch (Throwable th2) {
            h(th2);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
