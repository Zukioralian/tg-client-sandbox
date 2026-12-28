package org.telegram.ui.Opexgram;
import java.util.Map;

public final class ib5 extends ek2 {
    public final transient wj2 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public ib5(wj2 wj2Var, Object[] objArr, int i, int i2) {
        this.d = wj2Var;
        this.e = objArr;
        this.f = i != 0;
        this.h = i2;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        return g().i(i, objArr);
    }

    @Override // mj2
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return g().listIterator(0);
    }

    @Override // ek2
    public final sj2 r() {
        return new hb5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
