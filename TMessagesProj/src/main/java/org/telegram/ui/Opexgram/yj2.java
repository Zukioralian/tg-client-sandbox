package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Map;

public final class yj2 extends mj2 {
    public final tj2 b;

    public yj2(tj2 tj2Var) {
        this.b = tj2Var;
    }

    @Override // mj2
    public final boolean m() {
        return true;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) this.b.a().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        tj2 tj2Var = this.b;
        tj2Var.getClass();
        return new xj2(tj2Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.b.f;
    }
}
