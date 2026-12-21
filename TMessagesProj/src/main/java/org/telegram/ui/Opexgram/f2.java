package org.telegram.ui.Opexgram;
import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

public class f2 extends a2 implements SortedMap {
    public SortedSet f;
    public final /* synthetic */ sx3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(sx3 sx3Var, SortedMap sortedMap) {
        super(sx3Var, sortedMap, (byte) 0);
        this.h = sx3Var;
    }

    public SortedSet b() {
        return new g2(this.h, d());
    }

    @Override // a2, java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet b = b();
        this.f = b;
        return b;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.d;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new f2(this.h, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new f2(this.h, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new f2(this.h, d().tailMap(obj));
    }
}
