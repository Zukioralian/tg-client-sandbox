package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Set;

public abstract class gh7 extends w87 implements Set {

    public gh7(byte discriminator) {
        super(discriminator);
    }

    @Override
    public int g(Object[] values) {
        throw new AbstractMethodError();
    }

    @Override
    public Object[] k() {
        throw new AbstractMethodError();
    }

    @Override
    public int l(Object[] values) {
        throw new AbstractMethodError();
    }

    @Override
    public int m() {
        throw new AbstractMethodError();
    }

    @Override
    public Object[] o() {
        throw new AbstractMethodError();
    }

    @Override
    public tr6 u() {
        throw new AbstractMethodError();
    }

    @Override
    public int w(Object[] values) {
        throw new AbstractMethodError();
    }

    public transient fg7 l;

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
}
