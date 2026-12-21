package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.io.IOException;

public final class fl3 implements zk3, hl1 {
    public final hl3 a;
    public final /* synthetic */ il3 b;

    public fl3(il3 il3Var, hl3 hl3Var) {
        this.b = il3Var;
        this.a = hl3Var;
    }

    @Override // hl1
    public final void B(int i, uk3 uk3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new el3(this, a, (byte) 0));
        }
    }

    @Override // zk3
    public final void F(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, int i2) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new r9(this, a, my2Var, de3Var, i2, (byte) 19));
        }
    }

    public final Pair a(int i, uk3 uk3Var) {
        uk3 uk3Var2;
        hl3 hl3Var = this.a;
        uk3 uk3Var3 = null;
        if (uk3Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= hl3Var.c.size()) {
                    uk3Var2 = null;
                    break;
                }
                if (((uk3) hl3Var.c.get(i2)).d == uk3Var.d) {
                    Object obj = uk3Var.a;
                    Object obj2 = hl3Var.b;
                    int i3 = my4.n;
                    uk3Var2 = uk3Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (uk3Var2 == null) {
                return null;
            }
            uk3Var3 = uk3Var2;
        }
        return Pair.create(Integer.valueOf(i + hl3Var.d), uk3Var3);
    }

    @Override // hl1
    public final void g(int i, uk3 uk3Var, Exception exc) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new mc3((Object) this, (Object) a, (Object) exc, (byte) 7));
        }
    }

    @Override // zk3
    public final void h(int i, uk3 uk3Var, de3 de3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new cl3(this, a, de3Var, (byte) 1));
        }
    }

    @Override // zk3
    public final void i(int i, uk3 uk3Var, de3 de3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new cl3(this, a, de3Var, (byte) 0));
        }
    }

    @Override // hl1
    public final void k(int i, uk3 uk3Var, int i2) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new uf1(this, a, i2, (byte) 2));
        }
    }

    @Override // hl1
    public final void m(int i, uk3 uk3Var, ke2 ke2Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new mc3((Object) this, (Object) a, (Object) ke2Var, (byte) 6));
        }
    }

    @Override // zk3
    public final void q(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new dl3(this, a, my2Var, de3Var, (byte) 0));
        }
    }

    @Override // zk3
    public final void r(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new dl3(this, a, my2Var, de3Var, (byte) 1));
        }
    }

    @Override // zk3
    public final void t(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, IOException iOException, boolean z) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new i80((Object) this, (Object) a, (Object) my2Var, (Object) de3Var, (Object) iOException, z, (byte) 8));
        }
    }

    @Override // hl1
    public final void v(int i, uk3 uk3Var) {
        Pair a = a(i, uk3Var);
        if (a != null) {
            this.b.j.e(new el3(this, a, (byte) 1));
        }
    }
}
