package org.telegram.ui.Opexgram;

public final class w91 extends fr2 implements v32 {
    public final /* synthetic */ z91 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w91(z91 z91Var) {
        super(1);
        this.b = z91Var;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        z91 z91Var = this.b;
        if (th != null) {
            z91Var.l.A(new xw1(th));
        }
        if (z91Var.p.b != do9.c) {
            ((tv1) z91Var.p.a()).close();
        }
        return kr6.a;
    }
}
