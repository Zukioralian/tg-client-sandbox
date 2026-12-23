package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class o44 extends zo6 {
    public static final n44 b = new n44(1);
    public final fd2 a;

    public o44(fd2 fd2Var) {
        this.a = fd2Var;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        if (obj == null) {
            cq2Var.i();
            return;
        }
        Class<?> cls = obj.getClass();
        fd2 fd2Var = this.a;
        fd2Var.getClass();
        zo6 b2 = fd2Var.b(new kq6(cls));
        if (!(b2 instanceof o44)) {
            b2.write(cq2Var, obj);
        } else {
            cq2Var.c();
            cq2Var.f();
        }
    }
}
