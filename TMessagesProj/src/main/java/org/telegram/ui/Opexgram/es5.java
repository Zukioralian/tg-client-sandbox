package org.telegram.ui.Opexgram;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

public final class es5 extends ds5 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.a.iterator();
        it.getClass();
        gz4 gz4Var = this.b;
        gz4Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (gz4Var.apply(next)) {
                return next;
            }
        }
        bq2.h();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new es5(((SortedSet) this.a).headSet(obj), this.b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.a;
        while (true) {
            Object last = sortedSet.last();
            if (this.b.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new es5(((SortedSet) this.a).subSet(obj, obj2), this.b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new es5(((SortedSet) this.a).tailSet(obj), this.b);
    }

    public es5(SortedSet sortedSet, gz4 gz4Var) {
        super(sortedSet, gz4Var);
    }
}
