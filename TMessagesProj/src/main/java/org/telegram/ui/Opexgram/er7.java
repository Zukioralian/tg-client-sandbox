package org.telegram.ui.Opexgram;

public final class er7 extends lr7 {
    public final transient int n;
    public final transient int p;
    public final /* synthetic */ lr7 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er7(lr7 lr7Var, int i, int i2) {
        super((byte) 4);
        this.r = lr7Var;
        this.n = i;
        this.p = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        d59.a(i, this.p);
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
    public final Object[] v() {
        return this.r.v();
    }

    @Override // lr7, java.util.List
    /* renamed from: z */
    public final lr7 subList(int i, int i2) {
        d59.b(i, i2, this.p);
        int i3 = this.n;
        return this.r.subList(i + i3, i2 + i3);
    }
}
