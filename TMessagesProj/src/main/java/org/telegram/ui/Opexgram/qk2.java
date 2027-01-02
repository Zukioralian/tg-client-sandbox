package org.telegram.ui.Opexgram;

public final class qk2 extends bt0 {
    public final l50 p;
    public ni3 r;
    public long s;
    public volatile boolean t;

    public qk2(s81 s81Var, y81 y81Var, t02 t02Var, int i, Object obj, l50 l50Var) {
        super(s81Var, y81Var, 2, t02Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.p = l50Var;
    }

    @Override // qy2
    public final void j() {
        this.t = true;
    }

    @Override // qy2
    public final void load() {
        try {
        if (this.s == 0) {
            this.p.b(this.r, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            y81 b = this.b.b(this.s);
            y56 y56Var = this.n;
            bc1 bc1Var = new bc1(y56Var, b.e, y56Var.open(b));
            while (!this.t) {
                try {
                    int read = this.p.a.read(bc1Var, l50.p);
                    boolean z = false;
                    wy8.p(read != 1);
                    if (read == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.s = bc1Var.d - this.b.e;
                    this.p.a();
                }
            }
        } finally {
            q38.a(this.n);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
