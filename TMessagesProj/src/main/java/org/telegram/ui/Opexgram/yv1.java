package org.telegram.ui.Opexgram;
import java.io.FileOutputStream;

public final class yv1 extends k21 {
    public FileOutputStream a;
    public FileOutputStream b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zv1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv1(zv1 zv1Var, k21 k21Var) {
        super(k21Var);
        this.d = zv1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
