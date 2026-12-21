package org.telegram.ui.Opexgram;

public final class td1 implements Runnable {
    public final /* synthetic */ nx5 a;
    public final /* synthetic */ nx5 b;
    public final /* synthetic */ boolean c;

    public td1(nx5 nx5Var, nx5 nx5Var2, boolean z, qi qiVar) {
        this.a = nx5Var;
        this.b = nx5Var2;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m12 m12Var = this.a.c;
        m12 m12Var2 = this.b.c;
        c32 c32Var = x22.a;
        if (this.c) {
            m12Var2.getEnterTransitionCallback();
        } else {
            m12Var.getEnterTransitionCallback();
        }
    }
}
