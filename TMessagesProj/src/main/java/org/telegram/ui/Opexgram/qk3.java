package org.telegram.ui.Opexgram;

public final class qk3 extends kg6 {
    public final kg6 e;
    public final jj2 f;
    public final jj2 g;

    public qk3(kg6 kg6Var, jj2 jj2Var, jj2 jj2Var2) {
        this.e = kg6Var;
        this.f = jj2Var;
        this.g = jj2Var2;
    }

    @Override // kg6
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // kg6
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        kg6 kg6Var = this.e;
        return (!z || (obj2 = ((fb5) this.g).l.get(obj)) == null) ? kg6Var.b(obj) : kg6Var.b(obj2);
    }

    @Override // kg6
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // kg6
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // kg6
    public final hg6 f(int i, hg6 hg6Var, boolean z) {
        String str;
        String str2;
        this.e.f(i, hg6Var, z);
        if (z) {
            Object obj = hg6Var.a;
            jj2 jj2Var = this.g;
            if (obj != null && (str2 = (String) jj2Var.get(obj)) != null) {
                hg6Var.a = str2;
            }
            Object obj2 = hg6Var.b;
            if (obj2 != null && (str = (String) jj2Var.get(obj2)) != null) {
                hg6Var.b = str;
            }
        }
        return hg6Var;
    }

    @Override // kg6
    public final int h() {
        return this.e.h();
    }

    @Override // kg6
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // kg6
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // kg6
    public final jg6 m(int i, jg6 jg6Var, long j) {
        String str;
        this.e.m(i, jg6Var, j);
        Object obj = jg6Var.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            jg6Var.a = str;
        }
        return jg6Var;
    }

    @Override // kg6
    public final int o() {
        return this.e.o();
    }
}
