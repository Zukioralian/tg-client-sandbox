package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class ts7 extends as7 {
    public final /* synthetic */ bt7 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts7(bt7 bt7Var) {
        super((byte) 4);
        this.p = bt7Var;
    }

    @Override // as7
    public final lr7 B() {
        return new ns7(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.p.get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // as7, java.util.Collection, java.util.Set
    public final int hashCode() {
        return o69.a(this.p.entrySet());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.p.d.size();
    }

    @Override // w87
    public final tr6 u() {
        return A().listIterator(0);
    }
}
