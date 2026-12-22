package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class bq9 implements eq9 {
    public final eq9[] a;

    public bq9(eq9... eq9VarArr) {
        this.a = eq9VarArr;
    }

    @Override // defpackage.eq9
    public final tq9 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            eq9 eq9Var = this.a[i];
            if (eq9Var.zzc(cls)) {
                return eq9Var.zzb(cls);
            }
        }
        c37.b("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.eq9
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
