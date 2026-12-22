package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class of8 extends ke8 {
    public final transient ug7 p;
    public final transient Object[] r;
    public final transient int s;

    public of8(ug7 ug7Var, Object[] objArr, int i) {
        super((byte) 5);
        this.p = ug7Var;
        this.r = objArr;
        this.s = i;
    }

    public final od8 A() {
        return new if8(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.p.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        od8 od8Var = this.l;
        if (od8Var == null) {
            od8Var = A();
            this.l = od8Var;
        }
        return od8Var.listIterator(0);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        od8 od8Var = this.l;
        if (od8Var == null) {
            od8Var = A();
            this.l = od8Var;
        }
        return od8Var.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s;
    }
}
