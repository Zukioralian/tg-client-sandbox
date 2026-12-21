package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class ow5 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ mw5 d;

    public ow5(mw5 mw5Var) {
        this.d = mw5Var;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.d.b.entrySet().iterator();
        this.c = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        mw5 mw5Var = this.d;
        return i < mw5Var.a.size() || (!mw5Var.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        mw5 mw5Var = this.d;
        return i < mw5Var.a.size() ? (Map.Entry) mw5Var.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            le6.f("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = mw5.f;
        mw5 mw5Var = this.d;
        mw5Var.b();
        if (this.a >= mw5Var.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        mw5Var.h(i2);
    }
}
