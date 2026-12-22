package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class zj2 extends tr6 {
    public int b;
    public Object c;
    public final /* synthetic */ tr6 d;

    public zj2(tr6 tr6Var) {
        super((byte) 0);
        this.d = tr6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            h44 h44Var = (h44) this.d.next();
            this.c = h44Var.a;
            i = h44Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
