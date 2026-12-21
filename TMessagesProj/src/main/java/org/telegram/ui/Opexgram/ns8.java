package org.telegram.ui.Opexgram;

public abstract class ns8 {
    public static final void a(t21 t21Var) {
        io2 io2Var = (io2) t21Var.get(ke2.c);
        if (io2Var != null && !io2Var.isActive()) {
            throw io2Var.getCancellationException();
        }
    }

    public static final ek1 b(io2 io2Var, boolean z, mo2 mo2Var) {
        return io2Var instanceof wo2 ? ((wo2) io2Var).z(z, mo2Var) : io2Var.invokeOnCompletion(mo2Var.k(), z, new lo2(1, mo2Var, mo2.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }
}
