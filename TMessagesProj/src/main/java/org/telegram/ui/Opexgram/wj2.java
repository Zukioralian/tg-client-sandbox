package org.telegram.ui.Opexgram;
import java.util.Map;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class wj2 implements Map, Serializable, java.util.Map {
    public transient ek2 a;
    public transient ek2 b;
    public transient mj2 c;

    public static wj2 a(Map map) {
        if ((map instanceof wj2) && !(map instanceof SortedMap)) {
            return (wj2) map;
        }
        Set entrySet = map.entrySet();
        gg ggVar = new gg(entrySet != null ? entrySet.size() : 4);
        ggVar.v(entrySet);
        return ggVar.c(true);
    }

    public abstract ib5 b();

    public abstract jb5 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.super.compute(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.super.computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.super.computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public mj2 d() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public mj2 values() {
        mj2 mj2Var = this.c;
        if (mj2Var != null) {
            return mj2Var;
        }
        mj2 d = d();
        this.c = d;
        return d;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ek2 ek2Var = this.a;
        if (ek2Var != null) {
            return ek2Var;
        }
        ib5 b = b();
        this.a = b;
        return b;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return xu8.b(this, obj);
    }

    @Override // java.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.super.forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        ek2 ek2Var = this.a;
        if (ek2Var == null) {
            ek2Var = b();
            this.a = ek2Var;
        }
        return r09.c(ek2Var);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ek2 ek2Var = this.b;
        if (ek2Var != null) {
            return ek2Var;
        }
        jb5 c = c();
        this.b = c;
        return c;
    }

    @Override // java.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.super.merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.super.putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.super.replace(this, obj, obj2);
    }

    @Override // java.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.super.replaceAll(this, biFunction);
    }

    public final String toString() {
        int size = size();
        uz7.b(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size << 3, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.super.replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.super.remove(this, obj, obj2);
    }
}
