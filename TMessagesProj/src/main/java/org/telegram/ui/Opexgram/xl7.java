package org.telegram.ui.Opexgram;

public final class xl7 extends am7 {
    public final transient int h;
    public final transient int l;
    public final /* synthetic */ am7 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl7(am7 am7Var, int i, int i2) {
        super((byte) 1);
        this.n = am7Var;
        this.h = i;
        this.l = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ga9.a(i, this.l);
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

    @Override // am7, java.util.List
    /* renamed from: l */
    public final am7 subList(int i, int i2) {
        ga9.b(i, i2, this.l);
        int i3 = this.h;
        return this.n.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.l;
    }
}
