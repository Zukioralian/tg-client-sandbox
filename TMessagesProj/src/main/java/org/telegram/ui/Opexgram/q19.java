package org.telegram.ui.Opexgram;

public final class q19 extends t09 {
    @Override // t09
    public final void a(hx8 hx8Var, hx8 hx8Var2, long j) {
        fz8 fz8Var = (fz8) ca9.l(hx8Var, j);
        fz8 fz8Var2 = (fz8) ca9.l(hx8Var2, j);
        int size = fz8Var.size();
        int size2 = fz8Var2.size();
        if (size > 0 && size2 > 0) {
            if (!fz8Var.zza()) {
                fz8Var = fz8Var.zza(size2 + size);
            }
            fz8Var.addAll(fz8Var2);
        }
        if (size > 0) {
            fz8Var2 = fz8Var;
        }
        ca9.d(j, hx8Var, fz8Var2);
    }

    @Override // t09
    public final void b(long j, Object obj) {
        ((fz8) ca9.l(obj, j)).zzb();
    }
}
