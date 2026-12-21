package org.telegram.ui.Opexgram;

public final class pm2 extends mo2 {
    public final v32 e;

    public pm2(v32 v32Var) {
        this.e = v32Var;
    }

    @Override // mo2
    public final boolean k() {
        return false;
    }

    @Override // mo2
    public final void l(Throwable th) {
        this.e.invoke(th);
    }
}
