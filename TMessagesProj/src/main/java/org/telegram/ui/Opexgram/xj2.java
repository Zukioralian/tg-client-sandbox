package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Objects;
import java.util.Map;

public final class xj2 extends tr6 {
    public final Iterator b;
    public Object c;
    public Iterator d;

    public xj2(tj2 tj2Var) {
        super((byte) 0);
        lb5 lb5Var = tj2Var.e;
        ek2 ek2Var = lb5Var.a;
        if (ek2Var == null) {
            ek2Var = lb5Var.b();
            lb5Var.a = ek2Var;
        }
        this.b = ek2Var.iterator();
        this.c = null;
        this.d = pn2.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((mj2) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new nj2(obj, this.d.next());
    }
}
