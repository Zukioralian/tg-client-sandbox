package org.telegram.ui.Opexgram;

public final class te9 extends bh9 {
    public final transient int h;
    public final transient int l;
    public final /* synthetic */ bh9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te9(bh9 bh9Var, int i, int i2) {
        super((byte) 2);
        this.n = bh9Var;
        this.h = i;
        this.l = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        q79.a(i, this.l);
        return this.n.get(i + this.h);
    }

    @Override // mi7
    public final int i() {
        return this.n.j() + this.h + this.l;
    }

    @Override // mi7
    public final int j() {
        return this.n.j() + this.h;
    }

    @Override // mi7
    public final Object[] k() {
        return this.n.k();
    }

    @Override // bh9, java.util.List
    /* renamed from: l */
    public final bh9 subList(int i, int i2) {
        q79.b(i, i2, this.l);
        int i3 = this.h;
        return this.n.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.l;
    }
}
