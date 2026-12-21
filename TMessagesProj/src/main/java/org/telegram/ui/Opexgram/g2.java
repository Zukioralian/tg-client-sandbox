package org.telegram.ui.Opexgram;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

public class g2 extends b2 implements SortedSet {
    public final /* synthetic */ sx3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(sx3 sx3Var, SortedMap sortedMap) {
        super(sx3Var, sortedMap);
        this.d = sx3Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return g().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return g().firstKey();
    }

    public SortedMap g() {
        return (SortedMap) this.b;
    }

    public SortedSet headSet(Object obj) {
        return new g2(this.d, g().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return g().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new g2(this.d, g().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new g2(this.d, g().tailMap(obj));
    }
}
