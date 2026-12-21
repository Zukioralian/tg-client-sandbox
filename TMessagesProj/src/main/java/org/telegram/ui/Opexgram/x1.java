package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public final class x1 implements Iterator {
    public final Iterator a;
    public Object b = null;
    public Collection c = null;
    public Iterator d = qn2.a;
    public final /* synthetic */ sx3 e;
    public final /* synthetic */ byte f;

    public x1(sx3 sx3Var, byte b) {
        this.f = b;
        this.e = sx3Var;
        this.a = sx3Var.e.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext() || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.a.next();
            this.b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.c = collection;
            this.d = collection.iterator();
        }
        Object obj = this.b;
        Object next = this.d.next();
        switch (this.f) {
            case 0:
                return next;
            default:
                return new nj2(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
        Collection collection = this.c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.a.remove();
        }
        sx3 sx3Var = this.e;
        sx3Var.f--;
    }
}
