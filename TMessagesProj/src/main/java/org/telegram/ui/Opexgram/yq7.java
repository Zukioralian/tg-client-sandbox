package org.telegram.ui.Opexgram;

public final class yq7 extends lr7 {
    public final transient lr7 n;

    public yq7(lr7 lr7Var) {
        super((byte) 4);
        this.n = lr7Var;
    }

    @Override // lr7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.n.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        lr7 lr7Var = this.n;
        d59.a(i, lr7Var.size());
        return lr7Var.get((lr7Var.size() - 1) - i);
    }

    @Override // lr7, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.n.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (this.n.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // lr7, java.util.List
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

    @Override // lr7
    public final lr7 y() {
        return this.n;
    }

    @Override // lr7, java.util.List
    /* renamed from: z */
    public final lr7 subList(int i, int i2) {
        lr7 lr7Var = this.n;
        d59.b(i, i2, lr7Var.size());
        return lr7Var.subList(lr7Var.size() - i2, lr7Var.size() - i).y();
    }
}
