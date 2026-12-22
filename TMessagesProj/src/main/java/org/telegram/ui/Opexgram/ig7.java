package org.telegram.ui.Opexgram;

public final class ig7 extends pg7 {
    public final transient int n;
    public final transient int p;
    public final /* synthetic */ pg7 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig7(pg7 pg7Var, int i, int i2) {
        super((byte) 3);
        this.r = pg7Var;
        this.n = i;
        this.p = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        aa9.a(i, this.p);
        return this.r.get(i + this.n);
    }

    @Override // w87
    public final Object[] r() {
        return this.r.r();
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
    public final int t() {
        return this.r.s() + this.n + this.p;
    }

    @Override // pg7, java.util.List
    /* renamed from: z */
    public final pg7 subList(int i, int i2) {
        aa9.b(i, i2, this.p);
        int i3 = this.n;
        return this.r.subList(i + i3, i2 + i3);
    }
}
