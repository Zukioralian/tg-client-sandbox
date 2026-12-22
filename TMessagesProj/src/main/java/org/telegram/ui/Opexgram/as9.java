package org.telegram.ui.Opexgram;
import java.util.AbstractMap;

public final class as9 extends kp9 {
    public final /* synthetic */ te7 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as9(te7 te7Var) {
        super((byte) 3);
        this.h = te7Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        te7 te7Var = this.h;
        z89.a(i, te7Var.n ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = te7Var.l;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.n ? 1 : 0;
    }
}
