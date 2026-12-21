package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

public final class sx3 extends n2 implements Serializable {
    public final transient Map e;
    public transient int f;
    public transient rx3 h;

    public sx3(Map map) {
        wy8.g(map.isEmpty());
        this.e = map;
    }

    @Override // n2
    public final void b() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override // n2
    public final Map d() {
        Map map = this.e;
        return map instanceof NavigableMap ? new c2(this, (NavigableMap) map) : map instanceof SortedMap ? new f2(this, (SortedMap) map) : new a2(this, map, (byte) 0);
    }

    @Override // n2
    public final Set f() {
        Map map = this.e;
        return map instanceof NavigableMap ? new d2(this, (NavigableMap) map) : map instanceof SortedMap ? new g2(this, (SortedMap) map) : new b2(this, map);
    }

    @Override // n2
    public final Collection g() {
        return super.g();
    }

    @Override // n2
    public final Iterator h() {
        return new x1(this, (byte) 1);
    }

    @Override // n2
    public final Collection i(Object obj) {
        Collection collection = (Collection) this.e.get(obj);
        if (collection == null) {
            collection = m();
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new e2(this, obj, list, null) : new i2(this, obj, list, (i2) null);
    }

    @Override // n2
    public final int l() {
        return this.f;
    }

    public final Collection m() {
        return (List) this.h.get();
    }
}
