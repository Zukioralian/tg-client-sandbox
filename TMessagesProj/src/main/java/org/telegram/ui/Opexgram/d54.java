package org.telegram.ui.Opexgram;
import java.util.ArrayDeque;

public final class d54 implements nu2, z80 {
    public final iu2 a;
    public final e22 b;
    public e54 c;
    public final /* synthetic */ f54 d;

    public d54(f54 f54Var, iu2 iu2Var, e22 e22Var) {
        this.d = f54Var;
        this.a = iu2Var;
        this.b = e22Var;
        iu2Var.a(this);
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        if (gu2Var != gu2.ON_START) {
            if (gu2Var != gu2.ON_STOP) {
                if (gu2Var == gu2.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                e54 e54Var = this.c;
                if (e54Var != null) {
                    e54Var.cancel();
                    return;
                }
                return;
            }
        }
        f54 f54Var = this.d;
        ArrayDeque arrayDeque = f54Var.b;
        e22 e22Var = this.b;
        arrayDeque.add(e22Var);
        e54 e54Var2 = new e54(f54Var, e22Var);
        e22Var.b.add(e54Var2);
        if (o40.a()) {
            f54Var.b();
            e22Var.c = f54Var.c;
        }
        this.c = e54Var2;
    }

    @Override // z80
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        e54 e54Var = this.c;
        if (e54Var != null) {
            e54Var.cancel();
            this.c = null;
        }
    }
}
