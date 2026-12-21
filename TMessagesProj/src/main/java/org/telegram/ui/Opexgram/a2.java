package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

public class a2 extends AbstractMap {
    public final /* synthetic */ byte a;
    public transient AbstractSet b;
    public transient AbstractCollection c;
    public final transient Map d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ a2(Serializable serializable, Map map, byte b) {
        this.a = b;
        this.e = serializable;
        this.d = map;
    }

    public final nj2 a(Map.Entry entry) {
        Object key = entry.getKey();
        sx3 sx3Var = (sx3) this.e;
        List list = (List) ((Collection) entry.getValue());
        return new nj2(key, list instanceof RandomAccess ? new e2(sx3Var, key, list, null) : new i2(sx3Var, key, list, (i2) null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                sx3 sx3Var = (sx3) serializable;
                if (map != sx3Var.e) {
                    z1 z1Var = new z1(this);
                    while (z1Var.hasNext()) {
                        z1Var.next();
                        z1Var.remove();
                    }
                    break;
                } else {
                    sx3Var.b();
                    break;
                }
            case 1:
                jx0 jx0Var = (jx0) map;
                jx0 jx0Var2 = ((vr9) serializable).c;
                if (jx0Var != jx0Var2) {
                    z1 z1Var2 = new z1(this, (byte) 0);
                    while (z1Var2.hasNext()) {
                        z1Var2.next();
                        z1Var2.remove();
                    }
                    break;
                } else {
                    Iterator it = jx0Var2.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).clear();
                    }
                    jx0Var2.clear();
                    break;
                }
            default:
                jx0 jx0Var3 = (jx0) map;
                yg7 yg7Var = (yg7) serializable;
                jx0 jx0Var4 = yg7Var.c;
                if (jx0Var3 != jx0Var4) {
                    z1 z1Var3 = new z1(this, (char) 0);
                    while (z1Var3.hasNext()) {
                        z1Var3.next();
                        z1Var3.remove();
                    }
                    break;
                } else {
                    Iterator it2 = jx0Var4.values().iterator();
                    while (it2.hasNext()) {
                        ((Collection) it2.next()).clear();
                    }
                    jx0Var4.clear();
                    yg7Var.d = 0;
                    break;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        byte b = this.a;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            case 1:
                jx0 jx0Var = (jx0) map;
                jx0Var.getClass();
                try {
                    return jx0Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                jx0 jx0Var2 = (jx0) map;
                jx0Var2.getClass();
                try {
                    return jx0Var2.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    return false;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                y1 y1Var = (y1) this.b;
                if (y1Var != null) {
                    return y1Var;
                }
                y1 y1Var2 = new y1(this, (byte) 0);
                this.b = y1Var2;
                return y1Var2;
            case 1:
                p99 p99Var = (p99) this.b;
                if (p99Var != null) {
                    return p99Var;
                }
                p99 p99Var2 = new p99(this);
                this.b = p99Var2;
                return p99Var2;
            default:
                xq9 xq9Var = (xq9) this.b;
                if (xq9Var != null) {
                    return xq9Var;
                }
                xq9 xq9Var2 = new xq9(this);
                this.b = xq9Var2;
                return xq9Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this == obj || this.d.equals(obj)) {
                }
                break;
            case 1:
                if (this == obj || ((jx0) this.d).equals(obj)) {
                }
                break;
            default:
                if (this == obj || ((jx0) this.d).equals(obj)) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    obj2 = map.get(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection != null) {
                    sx3 sx3Var = (sx3) serializable;
                    List list = (List) collection;
                    break;
                }
                break;
            case 1:
                jx0 jx0Var = (jx0) map;
                jx0Var.getClass();
                try {
                    obj3 = jx0Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 != null) {
                    vr9 vr9Var = (vr9) serializable;
                    List list2 = (List) collection2;
                    break;
                }
                break;
            default:
                jx0 jx0Var2 = (jx0) map;
                jx0Var2.getClass();
                try {
                    obj4 = jx0Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 != null) {
                    yg7 yg7Var = (yg7) serializable;
                    List list3 = (List) collection3;
                    break;
                }
                break;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        switch (this.a) {
        }
        return ((jx0) this.d).hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((sx3) serializable).j();
            case 1:
                vr9 vr9Var = (vr9) serializable;
                p99 p99Var = vr9Var.a;
                if (p99Var != null) {
                    return p99Var;
                }
                p99 p99Var2 = new p99(vr9Var, vr9Var.c);
                vr9Var.a = p99Var2;
                return p99Var2;
            default:
                yg7 yg7Var = (yg7) serializable;
                ue7 ue7Var = yg7Var.a;
                if (ue7Var != null) {
                    return ue7Var;
                }
                ue7 ue7Var2 = new ue7(yg7Var, yg7Var.c);
                yg7Var.a = ue7Var2;
                return ue7Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                sx3 sx3Var = (sx3) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = sx3Var.m();
                m.addAll(collection);
                sx3Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((jx0) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                yg7 yg7Var = (yg7) serializable;
                Collection collection3 = (Collection) ((jx0) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                yg7Var.d -= collection3.size();
                collection3.clear();
                return arrayList2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.a) {
        }
        return ((jx0) this.d).size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        switch (this.a) {
        }
        return ((jx0) this.d).toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                m2 m2Var = (m2) this.c;
                if (m2Var != null) {
                    return m2Var;
                }
                m2 m2Var2 = new m2((AbstractMap) this, (byte) 3);
                this.c = m2Var2;
                return m2Var2;
            case 1:
                m2 m2Var3 = (m2) this.c;
                if (m2Var3 != null) {
                    return m2Var3;
                }
                m2 m2Var4 = new m2((AbstractMap) this, (byte) 6);
                this.c = m2Var4;
                return m2Var4;
            default:
                m2 m2Var5 = (m2) this.c;
                if (m2Var5 != null) {
                    return m2Var5;
                }
                m2 m2Var6 = new m2((AbstractMap) this, (byte) 7);
                this.c = m2Var6;
                return m2Var6;
        }
    }
}
