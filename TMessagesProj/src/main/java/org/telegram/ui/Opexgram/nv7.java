package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

public final class nv7 extends jt7 {
    public static final nv7 t;
    public final transient lr7 s;

    static {
        qp7 qp7Var = lr7.l;
        t = new nv7(bv7.r, qu7.b);
    }

    public nv7(lr7 lr7Var, Comparator comparator) {
        super(comparator);
        this.s = lr7Var;
    }

    @Override // as7
    public final lr7 A() {
        return this.s;
    }

    public final int F(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.s, obj, this.p);
        return binarySearch >= 0 ? z ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    public final int G(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.s, obj, this.p);
        return binarySearch >= 0 ? z ? binarySearch : binarySearch + 1 : ~binarySearch;
    }

    public final nv7 H(int i, int i2) {
        lr7 lr7Var = this.s;
        if (i == 0) {
            if (i2 == lr7Var.size()) {
                return this;
            }
            i = 0;
        }
        Comparator comparator = this.p;
        return i < i2 ? new nv7(lr7Var.subList(i, i2), comparator) : jt7.E(comparator);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int G = G(obj, true);
        lr7 lr7Var = this.s;
        if (G == lr7Var.size()) {
            return null;
        }
        return lr7Var.get(G);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.s, obj, this.p) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof pu7) {
            collection = ((pu7) collection).zza();
        }
        Comparator comparator = this.p;
        if (!w69.a(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        qp7 listIterator = this.s.listIterator(0);
        Iterator it = collection.iterator();
        if (listIterator.hasNext()) {
            Object next = it.next();
            Object next2 = listIterator.next();
            while (true) {
                try {
                    int compare = comparator.compare(next2, next);
                    if (compare >= 0) {
                        if (compare != 0) {
                            break;
                        }
                        if (!it.hasNext()) {
                            return true;
                        }
                        next = it.next();
                    } else {
                        if (!listIterator.hasNext()) {
                            break;
                        }
                        next2 = listIterator.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.s.y().listIterator(0);
    }

    @Override // as7, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            lr7 lr7Var = this.s;
            if (lr7Var.size() == set.size()) {
                if (isEmpty()) {
                    return true;
                }
                Comparator comparator = this.p;
                if (!w69.a(comparator, set)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    qp7 listIterator = lr7Var.listIterator(0);
                    while (listIterator.hasNext()) {
                        Object next = listIterator.next();
                        Object next2 = it.next();
                        if (next2 != null && comparator.compare(next, next2) == 0) {
                        }
                    }
                    return true;
                } catch (ClassCastException | NoSuchElementException unused) {
                }
            }
        }
        return false;
    }

    @Override // jt7, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.s.get(0);
        }
        bq2.h();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int F = F(obj, true) - 1;
        if (F == -1) {
            return null;
        }
        return this.s.get(F);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int G = G(obj, false);
        lr7 lr7Var = this.s;
        if (G == lr7Var.size()) {
            return null;
        }
        return lr7Var.get(G);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override // jt7, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            bq2.h();
            return null;
        }
        return this.s.get(this.s.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int F = F(obj, false) - 1;
        if (F == -1) {
            return null;
        }
        return this.s.get(F);
    }

    @Override // w87
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override // w87
    public final int q() {
        return this.s.q();
    }

    @Override // w87
    public final int s() {
        return this.s.s();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s.size();
    }

    @Override // w87
    public final tr6 u() {
        return this.s.listIterator(0);
    }

    @Override // w87
    public final Object[] v() {
        return this.s.v();
    }
}
