package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class p71 implements ny2 {
    public final /* synthetic */ s71 a;

    public /* synthetic */ p71(s71 s71Var) {
        this.a = s71Var;
    }

    public final void a() {
        long j;
        s71 s71Var = this.a;
        synchronized (km7.b) {
            j = km7.c ? km7.d : -9223372036854775807L;
        }
        s71Var.N = j;
        s71Var.z(true);
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        this.a.x((yr4) qy2Var, j, j2);
    }

    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        yr4 yr4Var = (yr4) qy2Var;
        s71 s71Var = this.a;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        s71Var.n.getClass();
        s71Var.r.m(my2Var, yr4Var.c);
        s71Var.N = ((Long) yr4Var.f).longValue() - j;
        s71Var.z(true);
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
    }

    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException iOException, int i) {
        yr4 yr4Var = (yr4) qy2Var;
        s71 s71Var = this.a;
        gg ggVar = s71Var.r;
        ly2 ly2Var = new ly2(yr4Var.a, yr4Var.b, j);
        y56 y56Var = yr4Var.d;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        ggVar.q(new my2(ly2Var), yr4Var.c, iOException, true);
        s71Var.n.getClass();
        s71Var.y(iOException);
        return di.n;
    }
}
