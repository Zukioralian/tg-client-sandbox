package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class mq1 extends zo6 {
    public volatile zo6 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fd2 c;
    public final /* synthetic */ kq6 d;
    public final /* synthetic */ nq1 e;

    public mq1(nq1 nq1Var, boolean z, fd2 fd2Var, kq6 kq6Var) {
        this.e = nq1Var;
        this.b = z;
        this.c = fd2Var;
        this.d = kq6Var;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        if (this.b) {
            cq2Var.i();
            return;
        }
        zo6 zo6Var = this.a;
        if (zo6Var == null) {
            zo6Var = this.c.c(this.e, this.d);
            this.a = zo6Var;
        }
        zo6Var.write(cq2Var, obj);
    }
}
