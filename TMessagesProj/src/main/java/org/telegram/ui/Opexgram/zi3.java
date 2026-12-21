package org.telegram.ui.Opexgram;

public final /* synthetic */ class zi3 implements oj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zi3(pj3 pj3Var, long j, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = j;
    }

    @Override // oj3
    public final void a(rh3 rh3Var) {
        byte b = this.a;
        long j = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                wi3 wi3Var = pj3Var.i;
                wi3Var.t();
                wi3Var.t.P((int) j);
                break;
            default:
                wi3 wi3Var2 = pj3Var.i;
                wi3Var2.t();
                wi3Var2.t.seekTo(j);
                break;
        }
    }
}
