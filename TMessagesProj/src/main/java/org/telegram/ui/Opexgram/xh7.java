package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.AbstractMap;

public final class xh7 extends fg7 {
    public final /* synthetic */ bi7 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh7(bi7 bi7Var) {
        super((byte) 2);
        this.n = bi7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        bi7 bi7Var = this.n;
        ha9.a(i, bi7Var.r);
        Object[] objArr = bi7Var.p;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.r;
    }
}
