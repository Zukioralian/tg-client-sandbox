package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class sn6 extends gr5 {
    public final wp2 a;
    public final fd2 b;
    public final kq6 c;
    public final ap6 d;
    public final vn5 e = new vn5((Object) this, (byte) 5);
    public final boolean f;
    public volatile zo6 g;

    public sn6(wp2 wp2Var, fd2 fd2Var, kq6 kq6Var, ap6 ap6Var, boolean z) {
        this.a = wp2Var;
        this.b = fd2Var;
        this.c = kq6Var;
        this.d = ap6Var;
        this.f = z;
    }

    @Override // gr5
    public final zo6 a() {
        if (this.a != null) {
            return this;
        }
        zo6 zo6Var = this.g;
        if (zo6Var != null) {
            return zo6Var;
        }
        zo6 c = this.b.c(this.d, this.c);
        this.g = c;
        return c;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        wp2 wp2Var = this.a;
        if (wp2Var == null) {
            zo6 zo6Var = this.g;
            if (zo6Var == null) {
                zo6Var = this.b.c(this.d, this.c);
                this.g = zo6Var;
            }
            zo6Var.write(cq2Var, obj);
            return;
        }
        if (this.f && obj == null) {
            cq2Var.i();
        } else {
            a19.a(wp2Var.serialize(obj, this.c.b, this.e), cq2Var);
        }
    }
}
