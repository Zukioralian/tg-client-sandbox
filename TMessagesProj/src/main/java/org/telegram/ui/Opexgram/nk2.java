package org.telegram.ui.Opexgram;

public final class nk2 extends sj2 {
    public final /* synthetic */ bk2 c;

    public nk2(bk2 bk2Var) {
        this.c = bk2Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bk2 bk2Var = this.c;
        switch (bk2Var.d) {
            case 0:
                i44 i44Var = ((mb5) bk2Var.e).e;
                wy8.j(i, i44Var.c);
                return new h44(i44Var, i);
            default:
                i44 i44Var2 = ((mb5) bk2Var.e).e;
                wy8.j(i, i44Var2.c);
                return i44Var2.a[i];
        }
    }

    @Override // mj2
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}
