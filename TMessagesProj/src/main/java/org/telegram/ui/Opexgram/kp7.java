package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Set;

public abstract class kp7 extends zn7 implements Set {
    public transient qo7 b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // zn7
    public qo7 k() {
        qo7 qo7Var = this.b;
        if (qo7Var != null) {
            return qo7Var;
        }
        qo7 n = n();
        this.b = n;
        return n;
    }

    public qo7 n() {
        Object[] array = toArray(zn7.a);
        eo7 eo7Var = qo7.b;
        return qo7.o(array.length, array);
    }
}
