package org.telegram.ui.Opexgram;

public final /* synthetic */ class xk3 implements m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg b;
    public final /* synthetic */ my2 c;
    public final /* synthetic */ de3 d;

    public /* synthetic */ xk3(gg ggVar, my2 my2Var, de3 de3Var, byte b) {
        this.a = b;
        this.b = ggVar;
        this.c = my2Var;
        this.d = de3Var;
    }

    @Override // m01
    public final void accept(Object obj) {
        byte b = this.a;
        de3 de3Var = this.d;
        my2 my2Var = this.c;
        gg ggVar = this.b;
        zk3 zk3Var = (zk3) obj;
        switch (b) {
            case 0:
                zk3Var.r(ggVar.b, (uk3) ggVar.c, my2Var, de3Var);
                break;
            default:
                zk3Var.q(ggVar.b, (uk3) ggVar.c, my2Var, de3Var);
                break;
        }
    }
}
