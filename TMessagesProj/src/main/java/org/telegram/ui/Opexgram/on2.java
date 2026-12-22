package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class on2 extends vm6 {
    public final /* synthetic */ f42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on2(Iterator it, f42 f42Var) {
        super(it);
        this.b = f42Var;
    }

    @Override // vm6
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
