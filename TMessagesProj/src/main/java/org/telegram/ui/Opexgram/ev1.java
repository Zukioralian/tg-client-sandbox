package org.telegram.ui.Opexgram;
import java.io.FileInputStream;

public final class ev1 extends k21 {
    public Object a;
    public FileInputStream b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fv1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev1(fv1 fv1Var, k21 k21Var) {
        super(k21Var);
        this.d = fv1Var;
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return fv1.a(this.d, this);
    }
}
