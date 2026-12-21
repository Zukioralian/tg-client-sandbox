package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Set;

public final class jb7 implements su {
    public final f82 a;
    public final cf b;
    public gh2 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ o82 f;

    public jb7(o82 o82Var, f82 f82Var, cf cfVar) {
        Objects.requireNonNull(o82Var);
        this.f = o82Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = f82Var;
        this.b = cfVar;
    }

    @Override // su
    public final void a(sz0 sz0Var) {
        this.f.t.post(new z42(this, sz0Var, false, (byte) 12));
    }

    public final void b(sz0 sz0Var) {
        hb7 hb7Var = (hb7) this.f.p.get(this.b);
        if (hb7Var != null) {
            hb7Var.k(sz0Var);
        }
    }
}
