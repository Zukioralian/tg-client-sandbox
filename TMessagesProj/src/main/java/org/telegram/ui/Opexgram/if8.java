package org.telegram.ui.Opexgram;
import java.util.AbstractMap;

public final class if8 extends od8 {
    public final /* synthetic */ of8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if8(of8 of8Var) {
        super((byte) 5);
        this.n = of8Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        of8 of8Var = this.n;
        o79.a(i, of8Var.s);
        Object[] objArr = of8Var.r;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.s;
    }

    @Override
    public final int w(Object[] objArr) {
        throw new AbstractMethodError();
    }
}
