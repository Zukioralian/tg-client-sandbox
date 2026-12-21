package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

public final class d2 extends g2 implements NavigableSet {
    public final /* synthetic */ sx3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(sx3 sx3Var, NavigableMap navigableMap) {
        super(sx3Var, navigableMap);
        this.e = sx3Var;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return g().ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((b2) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new d2(this.e, g().descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return g().floorKey(obj);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new d2(this.e, g().headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return g().higherKey(obj);
    }

    @Override // g2
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final NavigableMap g() {
        return (NavigableMap) ((SortedMap) this.b);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return g().lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        z1 z1Var = (z1) iterator();
        if (!z1Var.hasNext()) {
            return null;
        }
        Object next = z1Var.next();
        z1Var.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (!descendingIterator.hasNext()) {
            return null;
        }
        Object next = descendingIterator.next();
        descendingIterator.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new d2(this.e, g().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new d2(this.e, g().tailMap(obj, z));
    }

    @Override // g2, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // g2, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // g2, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }
}
