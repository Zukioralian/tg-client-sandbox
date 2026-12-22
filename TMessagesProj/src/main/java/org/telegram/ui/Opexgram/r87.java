package org.telegram.ui.Opexgram;

public final class r87 extends ea7 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object l;

    public /* synthetic */ r87(Object obj, byte b) {
        this.h = b;
        this.l = obj;
    }

    @Override // ea7
    public final void b() {
        switch (this.h) {
            case 0:
                t87 t87Var = (t87) ((s87) this.l).b;
                t87Var.b.b("unlinkToDeath", new Object[0]);
                t87Var.n.asBinder().unlinkToDeath(t87Var.k, 0);
                t87Var.n = null;
                t87Var.g = false;
                return;
            default:
                synchronized (((t87) this.l).f) {
                    if (((t87) this.l).l.get() > 0 && ((t87) this.l).l.decrementAndGet() > 0) {
                        ((t87) this.l).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                    t87 t87Var2 = (t87) this.l;
                    if (t87Var2.n != null) {
                        t87Var2.b.b("Unbind from service.", new Object[0]);
                        t87 t87Var3 = (t87) this.l;
                        t87Var3.a.unbindService(t87Var3.m);
                        t87Var2 = (t87) this.l;
                        t87Var2.g = false;
                        t87Var2.n = null;
                        t87Var2.m = null;
                    }
                    t87Var2.e();
                    return;
                }
        }
    }
}
