package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class a80 {
    public Serializable a;
    public c80 b;
    public zd5 c;
    public boolean d;

    public final void a() {
        this.d = true;
        c80 c80Var = this.b;
        if (c80Var == null || !c80Var.b.k(null)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        zd5 zd5Var;
        c80 c80Var = this.b;
        if (c80Var != null) {
            b80 b80Var = c80Var.b;
            if (!b80Var.isDone()) {
                b80Var.l(new f1("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
            }
        }
        if (this.d || (zd5Var = this.c) == null) {
            return;
        }
        zd5Var.k(null);
    }
}
