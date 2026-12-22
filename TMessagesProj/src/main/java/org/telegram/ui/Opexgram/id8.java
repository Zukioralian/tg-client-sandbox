package org.telegram.ui.Opexgram;

public final class id8 extends od8 {
    public final transient int n;
    public final transient int p;
    public final /* synthetic */ od8 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id8(od8 od8Var, int i, int i2) {
        super((byte) 5);
        this.r = od8Var;
        this.n = i;
        this.p = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o79.a(i, this.p);
        return this.r.get(i + this.n);
    }

    @Override // w87
    public final int q() {
        return this.r.s() + this.n + this.p;
    }

    @Override // w87
    public final int s() {
        return this.r.s() + this.n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }

    @Override // w87
    public final Object[] x() {
        return this.r.x();
    }

    @Override // od8, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final od8 subList(int i, int i2) {
        o79.c(i, i2, this.p);
        int i3 = this.n;
        return this.r.subList(i + i3, i2 + i3);
    }
}
