package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Set;

public abstract class jr9 extends mi7 implements Set {
    public transient kp9 f;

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

    public final kp9 l() {
        kp9 kp9Var = this.f;
        if (kp9Var != null) {
            return kp9Var;
        }
        as9 as9Var = new as9((te7) this);
        this.f = as9Var;
        return as9Var;
    }
    protected jr9(byte b) {
        super(b);
    }

}
