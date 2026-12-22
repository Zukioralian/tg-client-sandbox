package org.telegram.ui.Opexgram;
import java.util.AbstractMap;

public final class jn7 extends pj7 {
    public final /* synthetic */ on7 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn7(on7 on7Var) {
        super((byte) 0);
        this.h = on7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        on7 on7Var = this.h;
        u89.a(i, on7Var.n ? 1 : 0);
        Object[] objArr = on7Var.l;
        int i2 = i << 1;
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
