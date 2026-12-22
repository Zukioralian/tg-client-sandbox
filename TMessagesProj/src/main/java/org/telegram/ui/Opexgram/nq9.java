package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class nq9 implements uq9 {
    public final in9 a;
    public final dr9 b;

    public nq9(dr9 dr9Var, oo9 oo9Var, in9 in9Var) {
        this.b = dr9Var;
        this.a = in9Var;
    }

    @Override // defpackage.uq9
    public final void a(Object obj) {
        this.b.getClass();
        cr9 cr9Var = ((vo9) obj).zzc;
        if (cr9Var.d) {
            cr9Var.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.uq9
    public final boolean b(vo9 vo9Var, vo9 vo9Var2) {
        this.b.getClass();
        return vo9Var.zzc.equals(vo9Var2.zzc);
    }

    @Override // defpackage.uq9
    public final void c(Object obj, Object obj2) {
        vq9.o(this.b, obj, obj2);
    }

    @Override // defpackage.uq9
    public final int d(vo9 vo9Var) {
        this.b.getClass();
        cr9 cr9Var = vo9Var.zzc;
        int i = cr9Var.c;
        if (i != -1) {
            return i;
        }
        cr9Var.c = 0;
        return 0;
    }

    @Override // defpackage.uq9
    public final int e(vo9 vo9Var) {
        this.b.getClass();
        vo9Var.zzc.getClass();
        return 506991;
    }

    @Override // defpackage.uq9
    public final boolean f(Object obj) {
        xu0.u(obj);
        throw null;
    }

    @Override // defpackage.uq9
    public final void g(Object obj, vn5 vn5Var) {
        xu0.u(obj);
        throw null;
    }

    @Override // defpackage.uq9
    public final vo9 zzc() {
        in9 in9Var = this.a;
        return in9Var instanceof vo9 ? (vo9) ((vo9) in9Var).h(4, null) : ((uo9) ((vo9) in9Var).h(5, null)).b();
    }
}
