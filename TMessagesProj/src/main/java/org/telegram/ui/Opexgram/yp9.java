package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class yp9 extends zp9 {
    @Override // defpackage.zp9
    public final void a(long j, Object obj) {
        kn9 kn9Var = (kn9) ((dp9) gr9.g(obj, j));
        if (kn9Var.a) {
            kn9Var.a = false;
        }
    }

    @Override // defpackage.zp9
    public final void b(long j, Object obj, Object obj2) {
        dp9 dp9Var = (dp9) gr9.g(obj, j);
        dp9 dp9Var2 = (dp9) gr9.g(obj2, j);
        int size = dp9Var.size();
        int size2 = dp9Var2.size();
        if (size > 0 && size2 > 0) {
            if (!((kn9) dp9Var).a) {
                dp9Var = dp9Var.zzg(size2 + size);
            }
            dp9Var.addAll(dp9Var2);
        }
        if (size > 0) {
            dp9Var2 = dp9Var;
        }
        gr9.i(obj, j, dp9Var2);
    }
}
