package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class pr7 extends kp7 {
    public final transient ug7 c;
    public final transient Object[] d;
    public final transient int e;

    public pr7(ug7 ug7Var, Object[] objArr, int i) {
        this.c = ug7Var;
        this.d = objArr;
        this.e = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // zn7
    public final int g(Object[] objArr) {
        return k().g(objArr);
    }

    @Override // zn7
    public final boolean l() {
        throw new AbstractMethodError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return k().listIterator(0);
    }

    @Override // kp7
    public final qo7 n() {
        return new ir7(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.e;
    }
}
