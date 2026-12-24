package org.telegram.ui.Opexgram;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public final class m2 extends AbstractCollection {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ m2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((n2) obj).b();
                break;
            case 1:
                ((sx3) obj).b();
                break;
            case 2:
                ((jx0) obj).clear();
                break;
            case 3:
                ((AbstractMap) obj).clear();
                break;
            case 4:
                ((jx0) obj).clear();
                break;
            case 5:
                ((jx0) obj).clear();
                break;
            case 6:
                ((a2) obj).clear();
                break;
            default:
                ((a2) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                Collection collection = (Collection) ((n2) obj2).a().get(key);
                return collection != null && collection.contains(value);
            case 1:
                return ((sx3) obj2).c(obj);
            case 2:
            case 4:
            case 5:
            default:
                return super.contains(obj);
            case 3:
                return ((AbstractMap) obj2).containsValue(obj);
            case 6:
                return ((a2) obj2).containsValue(obj);
            case 7:
                return ((a2) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.a) {
            case 3:
                return ((AbstractMap) this.b).isEmpty();
            case 4:
            case 5:
            default:
                return super.isEmpty();
            case 6:
                return ((a2) this.b).isEmpty();
            case 7:
                return ((a2) this.b).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((n2) obj).h();
            case 1:
                return new x1((sx3) obj, (byte) 0);
            case 2:
                jx0 jx0Var = (jx0) obj;
                Map c = jx0Var.c();
                return c != null ? c.values().iterator() : new fx0(jx0Var, b2);
            case 3:
                return new h63(((AbstractMap) obj).entrySet().iterator());
            case 4:
                jx0 jx0Var2 = (jx0) obj;
                Map l = jx0Var2.l();
                return l != null ? l.values().iterator() : new kf7(jx0Var2, b2);
            case 5:
                jx0 jx0Var3 = (jx0) obj;
                Map m = jx0Var3.m();
                return m != null ? m.values().iterator() : new zh7(jx0Var3, b2);
            case 6:
                return new sl7(((a2) obj).entrySet().iterator(), (byte) 0);
            default:
                return new sl7(((a2) obj).entrySet().iterator(), (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((n2) obj2).k(entry.getKey(), entry.getValue());
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry2 : ((Map<?, ?>) abstractMap).entrySet()) {
                        if (nx8.a(obj, entry2.getValue())) {
                            abstractMap.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 6:
                a2 a2Var = (a2) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused2) {
                    for (Map.Entry entry3 : ((Map<?, ?>) a2Var).entrySet()) {
                        if (j79.a(obj, entry3.getValue())) {
                            a2Var.remove(entry3.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            case 7:
                a2 a2Var2 = (a2) obj2;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused3) {
                    for (Map.Entry entry4 : ((Map<?, ?>) a2Var2).entrySet()) {
                        if (n99.a(obj, entry4.getValue())) {
                            a2Var2.remove(entry4.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : ((Map<?, ?>) abstractMap).entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            case 4:
            case 5:
            default:
                return super.removeAll(collection);
            case 6:
                a2 a2Var = (a2) obj;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : ((Map<?, ?>) a2Var).entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((vr9) a2Var.e).b().removeAll(hashSet2);
                }
            case 7:
                a2 a2Var2 = (a2) obj;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused3) {
                    HashSet hashSet3 = new HashSet();
                    for (Map.Entry entry3 : ((Map<?, ?>) a2Var2).entrySet()) {
                        if (collection.contains(entry3.getValue())) {
                            hashSet3.add(entry3.getKey());
                        }
                    }
                    return ((yg7) a2Var2.e).b().removeAll(hashSet3);
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) obj;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : ((Map<?, ?>) abstractMap).entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            case 4:
            case 5:
            default:
                return super.retainAll(collection);
            case 6:
                a2 a2Var = (a2) obj;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused2) {
                    HashSet hashSet2 = new HashSet();
                    for (Map.Entry entry2 : ((Map<?, ?>) a2Var).entrySet()) {
                        if (collection.contains(entry2.getValue())) {
                            hashSet2.add(entry2.getKey());
                        }
                    }
                    return ((vr9) a2Var.e).b().retainAll(hashSet2);
                }
            case 7:
                a2 a2Var2 = (a2) obj;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused3) {
                    HashSet hashSet3 = new HashSet();
                    for (Map.Entry entry3 : ((Map<?, ?>) a2Var2).entrySet()) {
                        if (collection.contains(entry3.getValue())) {
                            hashSet3.add(entry3.getKey());
                        }
                    }
                    return ((yg7) a2Var2.e).b().retainAll(hashSet3);
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((a2) obj).size();
    }

    public /* synthetic */ m2(AbstractMap abstractMap, byte b) {
        this.a = b;
        this.b = abstractMap;
    }
}
