package org.telegram.ui.Opexgram;

public final class xf7 extends fg7 {
    public final transient int n;
    public final transient int p;
    public final /* synthetic */ fg7 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf7(fg7 fg7Var, int i, int i2) {
        super((byte) 2);
        this.r = fg7Var;
        this.n = i;
        this.p = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ha9.a(i, this.p);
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

    @Override // fg7, java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final fg7 subList(int i, int i2) {
        ha9.c(i, i2, this.p);
        int i3 = this.n;
        return this.r.subList(i + i3, i2 + i3);
    }
}
