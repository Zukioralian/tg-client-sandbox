package org.telegram.ui.Opexgram;
import java.util.ArrayDeque;

public final class e54 implements z80 {
    public final e22 a;
    public final /* synthetic */ f54 b;

    public e54(f54 f54Var, e22 e22Var) {
        this.b = f54Var;
        this.a = e22Var;
    }

    @Override // z80
    public final void cancel() {
        f54 f54Var = this.b;
        ArrayDeque arrayDeque = f54Var.b;
        e22 e22Var = this.a;
        arrayDeque.remove(e22Var);
        e22Var.b.remove(this);
        if (o40.a()) {
            e22Var.c = null;
            f54Var.b();
        }
    }
}
