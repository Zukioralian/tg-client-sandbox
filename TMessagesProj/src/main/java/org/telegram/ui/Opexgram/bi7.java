package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class bi7 extends gh7 {
    public final transient ug7 n;
    public final transient Object[] p;
    public final transient int r;

    public bi7(ug7 ug7Var, Object[] objArr, int i) {
        super((byte) 2);
        this.n = ug7Var;
        this.p = objArr;
        this.r = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.n.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        fg7 fg7Var = this.l;
        if (fg7Var == null) {
            fg7Var = new xh7(this);
            this.l = fg7Var;
        }
        return fg7Var.listIterator(0);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        fg7 fg7Var = this.l;
        if (fg7Var == null) {
            fg7Var = new xh7(this);
            this.l = fg7Var;
        }
        return fg7Var.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r;
    }
}
