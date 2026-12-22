package org.telegram.ui.Opexgram;

public final class p33 extends f12 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p33(kg6 kg6Var, byte b) {
        super(kg6Var);
        this.f = b;
    }

    @Override // f12, kg6
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                kg6 kg6Var = this.e;
                int e = kg6Var.e(i, i2, z);
                return e == -1 ? kg6Var.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // f12, kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, hg6Var, z);
                hg6Var.f = true;
                return hg6Var;
            default:
                return super.f(i, hg6Var, z);
        }
    }

    @Override // f12, kg6
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                kg6 kg6Var = this.e;
                int k = kg6Var.k(i, i2, z);
                return k == -1 ? kg6Var.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // f12, kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        switch (this.f) {
            case 1:
                super.m(i, jg6Var, j);
                jg6Var.j = true;
                return jg6Var;
            default:
                return super.m(i, jg6Var, j);
        }
    }
}
