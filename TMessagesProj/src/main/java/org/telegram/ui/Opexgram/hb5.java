package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.AbstractMap;

public final class hb5 extends sj2 {
    public final /* synthetic */ ib5 c;

    public hb5(ib5 ib5Var) {
        this.c = ib5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ib5 ib5Var = this.c;
        wy8.j(i, ib5Var.h);
        Object[] objArr = ib5Var.e;
        int i2 = i << 1;
        boolean z = ib5Var.f;
        Object obj = objArr[i2 + (z ? 1 : 0)];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (!z ? 1 : 0)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // mj2
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.h;
    }
}
