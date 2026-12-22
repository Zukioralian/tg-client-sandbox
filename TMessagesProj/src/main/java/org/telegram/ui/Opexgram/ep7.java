package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class ep7 extends nm7 {
    public final transient ug7 h;
    public final transient Object[] l;
    public final transient boolean n;

    public ep7(ug7 ug7Var, Object[] objArr) {
        super((byte) 1);
        this.h = ug7Var;
        this.l = objArr;
        this.n = true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // mi7
    public final int g(Object[] objArr) {
        am7 am7Var = this.f;
        if (am7Var == null) {
            am7Var = new zo7(this);
            this.f = am7Var;
        }
        return am7Var.g(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        am7 am7Var = this.f;
        if (am7Var == null) {
            am7Var = new zo7(this);
            this.f = am7Var;
        }
        return am7Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.n ? 1 : 0;
    }
}
