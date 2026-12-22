package org.telegram.ui.Opexgram;

public final class y08 extends f18 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ f18 e;

    public y08(f18 f18Var, int i, int i2) {
        this.e = f18Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        c79.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // s08
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // s08
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // s08
    public final Object[] l() {
        return this.e.l();
    }

    @Override // f18, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final f18 subList(int i, int i2) {
        c79.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
