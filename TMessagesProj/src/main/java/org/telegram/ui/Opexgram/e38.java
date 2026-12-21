package org.telegram.ui.Opexgram;

public final class e38 extends x41 {
    public final ov3 b;

    public e38(ov3 ov3Var) {
        super((byte) 2);
        this.b = ov3Var;
    }

    @Override // x41
    public final Object a(Object obj) {
        so9 b = ap9.b();
        ov3 ov3Var = this.b;
        return new pw8(ov3Var, (ja6) obj, b, new t79(ov3Var.b(), (byte) 2));
    }
}
