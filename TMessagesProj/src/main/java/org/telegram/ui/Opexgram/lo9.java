package org.telegram.ui.Opexgram;

public final class lo9 extends kp9 {
    public final transient int h;
    public final transient int l;
    public final /* synthetic */ kp9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo9(kp9 kp9Var, int i, int i2) {
        super((byte) 3);
        this.n = kp9Var;
        this.h = i;
        this.l = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z89.a(i, this.l);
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

    @Override // kp9, java.util.List
    /* renamed from: l */
    public final kp9 subList(int i, int i2) {
        z89.b(i, i2, this.l);
        int i3 = this.h;
        return this.n.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.l;
    }
}
