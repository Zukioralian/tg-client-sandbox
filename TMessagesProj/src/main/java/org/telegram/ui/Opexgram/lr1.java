package org.telegram.ui.Opexgram;

public final /* synthetic */ class lr1 implements lx2, m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ lr1(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // m01
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ky4 ky4Var = (ky4) obj;
        switch (b) {
            case 1:
                ky4Var.b(f);
                break;
            default:
                ky4Var.L(f);
                break;
        }
    }

    public final void invoke(Object obj) {
        ((xx4) obj).o(this.b);
    }
}
