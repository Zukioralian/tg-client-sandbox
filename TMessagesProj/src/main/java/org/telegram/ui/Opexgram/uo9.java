package org.telegram.ui.Opexgram;

public abstract class uo9 implements Cloneable {
    public final vo9 a;
    public vo9 b;

    public uo9(vo9 vo9Var) {
        this.a = vo9Var;
        if (vo9Var.g()) {
            bq2.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (vo9) vo9Var.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:

        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vo9 a() {
        vo9 b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = rq9.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new vx0("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final vo9 b() {
        boolean g = this.b.g();
        vo9 vo9Var = this.b;
        if (!g) {
            return vo9Var;
        }
        vo9Var.getClass();
        rq9.c.a(vo9Var.getClass()).a(vo9Var);
        vo9Var.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        vo9 vo9Var = (vo9) this.a.h(4, null);
        rq9.c.a(vo9Var.getClass()).c(vo9Var, this.b);
        this.b = vo9Var;
    }

    public final Object clone() {
        uo9 uo9Var = (uo9) this.a.h(5, null);
        uo9Var.b = b();
        return uo9Var;
    }
}
