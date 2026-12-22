package org.telegram.ui.Opexgram;
import java.util.AbstractMap;

public final class ns7 extends lr7 {
    public final /* synthetic */ ts7 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns7(ts7 ts7Var) {
        super((byte) 4);
        this.n = ts7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bt7 bt7Var = this.n.p;
        return new AbstractMap.SimpleImmutableEntry(bt7Var.c.s.get(i), bt7Var.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.p.d.size();
    }
}
