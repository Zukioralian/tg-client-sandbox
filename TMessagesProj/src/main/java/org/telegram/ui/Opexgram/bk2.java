package org.telegram.ui.Opexgram;

public final class bk2 extends ek2 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ck2 e;

    public /* synthetic */ bk2(ck2 ck2Var, byte b) {
        this.d = b;
        this.e = ck2Var;
    }

    @Override // mj2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        ck2 ck2Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof h44) {
                    h44 h44Var = (h44) obj;
                    if (h44Var.a() > 0) {
                        if (((mb5) ck2Var).e.b(h44Var.a) == h44Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((mb5) ck2Var).contains(obj);
        }
    }

    @Override // ek2, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // mj2
    public final int i(int i, Object[] objArr) {
        return g().i(i, objArr);
    }

    @Override // mj2
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final tr6 iterator() {
        return n();
    }

    @Override
    public final tr6 n() {
        return g().listIterator(0);
    }

    @Override // ek2
    public final sj2 r() {
        return new nk2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        ck2 ck2Var = this.e;
        switch (b) {
            case 0:
                mb5 mb5Var = (mb5) ck2Var;
                bk2 bk2Var = mb5Var.h;
                if (bk2Var == null) {
                    bk2Var = new bk2(mb5Var, (byte) 1);
                    mb5Var.h = bk2Var;
                }
                return bk2Var.size();
            default:
                return ((mb5) ck2Var).e.c;
        }
    }
}
