package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public final class py0 implements zk3, hl1 {
    public final Integer a;
    public gg b;
    public gl1 c;
    public final /* synthetic */ ry0 d;

    public py0(ry0 ry0Var, Integer num) {
        this.d = ry0Var;
        this.b = ry0Var.i(null);
        this.c = new gl1(ry0Var.d.c, 0, null);
        this.a = num;
    }

    @Override // hl1
    public final void B(int i, uk3 uk3Var) {
        if (a(i, uk3Var)) {
            this.c.e();
        }
    }

    @Override // zk3
    public final void F(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, int i2) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            ggVar.f(new ez((Object) ggVar, (Object) my2Var, (Object) b(de3Var, uk3Var), i2, (byte) 3));
        }
    }

    public final boolean a(int i, uk3 uk3Var) {
        uk3 uk3Var2;
        Integer num = this.a;
        ry0 ry0Var = this.d;
        if (uk3Var != null) {
            uk3Var2 = ry0Var.u(num, uk3Var);
            if (uk3Var2 == null) {
                return false;
            }
        } else {
            uk3Var2 = null;
        }
        int w = ry0Var.w(num, i);
        gg ggVar = this.b;
        if (ggVar.b != w || !Objects.equals((uk3) ggVar.c, uk3Var2)) {
            this.b = new gg((CopyOnWriteArrayList) ry0Var.c.d, w, uk3Var2);
        }
        gl1 gl1Var = this.c;
        if (gl1Var.a == w && Objects.equals(gl1Var.b, uk3Var2)) {
            return true;
        }
        this.c = new gl1(ry0Var.d.c, w, uk3Var2);
        return true;
    }

    public final de3 b(de3 de3Var, uk3 uk3Var) {
        long j = de3Var.f;
        ry0 ry0Var = this.d;
        Integer num = this.a;
        long v = ry0Var.v(j, num);
        long j2 = de3Var.g;
        long v2 = ry0Var.v(j2, num);
        return (v == j && v2 == j2) ? de3Var : new de3(de3Var.a, de3Var.b, de3Var.c, de3Var.d, de3Var.e, v, v2);
    }

    @Override // hl1
    public final void g(int i, uk3 uk3Var, Exception exc) {
        if (a(i, uk3Var)) {
            this.c.d(exc);
        }
    }

    @Override // zk3
    public final void h(int i, uk3 uk3Var, de3 de3Var) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            ggVar.f(new os2(ggVar, b(de3Var, uk3Var), (byte) 25));
        }
    }

    @Override // zk3
    public final void i(int i, uk3 uk3Var, de3 de3Var) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            de3 b = b(de3Var, uk3Var);
            uk3 uk3Var2 = (uk3) ggVar.c;
            uk3Var2.getClass();
            ggVar.f(new pi1((Object) ggVar, (Object) uk3Var2, (Object) b, (byte) 6));
        }
    }

    @Override // hl1
    public final void k(int i, uk3 uk3Var, int i2) {
        if (a(i, uk3Var)) {
            this.c.c(i2);
        }
    }

    @Override // hl1
    public final void m(int i, uk3 uk3Var, ke2 ke2Var) {
        if (a(i, uk3Var)) {
            this.c.a(ke2Var);
        }
    }

    @Override // zk3
    public final void q(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            ggVar.f(new xk3(ggVar, my2Var, b(de3Var, uk3Var), (byte) 1));
        }
    }

    @Override // zk3
    public final void r(int i, uk3 uk3Var, my2 my2Var, de3 de3Var) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            ggVar.f(new xk3(ggVar, my2Var, b(de3Var, uk3Var), (byte) 0));
        }
    }

    @Override // zk3
    public final void t(int i, uk3 uk3Var, my2 my2Var, de3 de3Var, IOException iOException, boolean z) {
        if (a(i, uk3Var)) {
            gg ggVar = this.b;
            ggVar.f(new qa(ggVar, my2Var, b(de3Var, uk3Var), iOException, z));
        }
    }

    @Override // hl1
    public final void v(int i, uk3 uk3Var) {
        if (a(i, uk3Var)) {
            this.c.b();
        }
    }
}
