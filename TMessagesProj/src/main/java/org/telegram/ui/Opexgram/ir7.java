package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.AbstractMap;

public final class ir7 extends qo7 {
    public final /* synthetic */ pr7 c;

    public ir7(pr7 pr7Var) {
        this.c = pr7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        pr7 pr7Var = this.c;
        x49.a(i, pr7Var.e);
        Object[] objArr = pr7Var.d;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // zn7
    public final boolean l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.e;
    }
}
