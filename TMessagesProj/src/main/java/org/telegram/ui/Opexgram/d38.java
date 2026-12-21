package org.telegram.ui.Opexgram;
import android.content.Context;

public final class d38 extends x41 {
    public final ov3 b;

    public d38(ov3 ov3Var) {
        super((byte) 2);
        this.b = ov3Var;
    }

    @Override // x41
    public final Object a(Object obj) {
        zi2 zi2Var = (zi2) obj;
        Context b = this.b.b();
        k82.b.getClass();
        return new dm8(zi2Var, w82.a(b) >= 204700000 ? new h07(b, zi2Var) : new n50(b, zi2Var), hf9.b());
    }
}
