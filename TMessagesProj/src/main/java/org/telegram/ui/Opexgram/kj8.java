package org.telegram.ui.Opexgram;

public final class kj8 implements uk8 {
    public final k18 a;
    public final cp9 b;

    public kj8(cp9 cp9Var, k18 k18Var) {
        b99 b99Var = v78.a;
        this.b = cp9Var;
        this.a = k18Var;
    }

    @Override // uk8
    public final void a(Object obj, byte[] bArr, int i, int i2, j87 j87Var) {
        wb8 wb8Var = (wb8) obj;
        if (wb8Var.zzc == co8.f) {
            wb8Var.zzc = co8.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // uk8
    public final boolean b(wb8 wb8Var, wb8 wb8Var2) {
        return wb8Var.zzc.equals(wb8Var2.zzc);
    }

    @Override // uk8
    public final int c(wb8 wb8Var) {
        return wb8Var.zzc.hashCode();
    }

    @Override // uk8
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // uk8
    public final void e(Object obj, k95 k95Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // uk8
    public final int f(wb8 wb8Var) {
        co8 co8Var = wb8Var.zzc;
        int i = co8Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < co8Var.a; i3++) {
            int i4 = co8Var.b[i3] >>> 3;
            s48 s48Var = (s48) co8Var.c[i3];
            int b = v58.b(8) << 1;
            int b2 = v58.b(i4) + v58.b(16);
            int b3 = v58.b(24);
            int j = s48Var.j();
            i2 += b + b2 + s47.d(j, j, b3);
        }
        co8Var.d = i2;
        return i2;
    }

    @Override // uk8
    public final wb8 zze() {
        k18 k18Var = this.a;
        if (k18Var instanceof wb8) {
            return (wb8) ((wb8) k18Var).d(4);
        }
        x98 x98Var = (x98) ((wb8) k18Var).d(5);
        boolean m = x98Var.b.m();
        wb8 wb8Var = x98Var.b;
        if (!m) {
            return wb8Var;
        }
        wb8Var.getClass();
        ck8.c.a(wb8Var.getClass()).zzf(wb8Var);
        wb8Var.j();
        return x98Var.b;
    }

    @Override // uk8
    public final void zzf(Object obj) {
        this.b.getClass();
        co8 co8Var = ((wb8) obj).zzc;
        if (co8Var.e) {
            co8Var.e = false;
        }
        b99 b99Var = v78.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // uk8
    public final void zzg(Object obj, Object obj2) {
        il8.o(obj, obj2);
    }
}
