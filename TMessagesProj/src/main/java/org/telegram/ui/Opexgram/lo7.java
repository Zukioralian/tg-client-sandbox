package org.telegram.ui.Opexgram;

public final class lo7 extends qo7 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ qo7 e;

    public lo7(qo7 qo7Var, int i, int i2) {
        this.e = qo7Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x49.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // zn7
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override // zn7
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override // zn7
    public final boolean l() {
        return true;
    }

    @Override // zn7
    public final Object[] m() {
        return this.e.m();
    }

    @Override // qo7, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final qo7 subList(int i, int i2) {
        x49.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
