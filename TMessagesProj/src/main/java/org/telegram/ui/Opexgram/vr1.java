package org.telegram.ui.Opexgram;

import java.util.function.IntConsumer;

public final class vr1 implements IntConsumer {
    public final wr1 a;

    public vr1(wr1 wr1Var) {
        this.a = wr1Var;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        xr1 xr1Var = this.a.c;
        if (xr1Var.i0) {
            return;
        }
        xr1Var.e1(1, 19, Integer.valueOf(i));
    }

    @Override // java.util.function.IntConsumer
    public final IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer.super.andThen(intConsumer);
    }
}
