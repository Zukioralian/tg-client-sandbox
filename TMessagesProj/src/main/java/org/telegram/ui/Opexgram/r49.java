package org.telegram.ui.Opexgram;

public final class r49 implements q69 {
    public final jn8 a;
    public final f99 b;
    public final qu8 c;

    public r49(f99 f99Var, qu8 qu8Var, jn8 jn8Var) {
        this.b = f99Var;
        qu8Var.getClass();
        this.c = qu8Var;
        this.a = jn8Var;
    }

    @Override // q69
    public final boolean a(Object obj) {
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // q69
    public final void b(Object obj) {
        this.b.getClass();
        ((hx8) obj).zzb.e = false;
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // q69
    public final void c(Object obj, byte[] bArr, int i, int i2, hk7 hk7Var) {
        hx8 hx8Var = (hx8) obj;
        if (hx8Var.zzb == i99.f) {
            hx8Var.zzb = i99.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // q69
    public final void d(Object obj, vn5 vn5Var) {
        this.c.getClass();
        xu0.u(obj);
        throw null;
    }

    @Override // q69
    public final void e(hx8 hx8Var, hx8 hx8Var2) {
        y69.h(this.b, hx8Var, hx8Var2);
    }

    @Override // q69
    public final boolean f(hx8 hx8Var, hx8 hx8Var2) {
        this.b.getClass();
        return hx8Var.zzb.equals(hx8Var2.zzb);
    }

    @Override // q69
    public final int g(hx8 hx8Var) {
        this.b.getClass();
        return hx8Var.zzb.hashCode();
    }

    @Override // q69
    public final Object zza() {
        return ((dx8) ((hx8) this.a).d(5)).e();
    }

    @Override // q69
    public final int zzb(Object obj) {
        this.b.getClass();
        i99 i99Var = ((hx8) obj).zzb;
        int i = i99Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i99Var.a; i3++) {
            int i4 = i99Var.b[i3] >>> 3;
            i2 += ft8.i(3, (ms8) i99Var.c[i3]) + ft8.s(2, i4) + (ft8.t(8) << 1);
        }
        i99Var.d = i2;
        return i2;
    }
}
