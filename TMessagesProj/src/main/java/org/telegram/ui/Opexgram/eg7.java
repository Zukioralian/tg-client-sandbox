package org.telegram.ui.Opexgram;

public final class eg7 extends pg7 {
    public final transient pg7 n;

    public eg7(pg7 pg7Var) {
        super((byte) 3);
        this.n = pg7Var;
    }

    @Override // pg7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.n.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        pg7 pg7Var = this.n;
        aa9.a(i, pg7Var.size());
        return pg7Var.get((pg7Var.size() - 1) - i);
    }

    @Override // pg7, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.n.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (this.n.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // pg7, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.n.indexOf(obj);
        if (indexOf >= 0) {
            return (this.n.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.size();
    }

    @Override // pg7
    public final pg7 y() {
        return this.n;
    }

    @Override // pg7, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final pg7 subList(int i, int i2) {
        pg7 pg7Var = this.n;
        aa9.b(i, i2, pg7Var.size());
        return pg7Var.subList(pg7Var.size() - i2, pg7Var.size() - i).y();
    }
}
