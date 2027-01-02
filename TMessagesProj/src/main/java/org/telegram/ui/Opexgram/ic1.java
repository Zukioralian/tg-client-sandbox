package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

public final class ic1 implements bg2 {
    public final /* synthetic */ lc1 a;

    public ic1(lc1 lc1Var) {
        this.a = lc1Var;
    }

    @Override // bg2
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // bg2
    public final boolean b(Uri uri, i8 i8Var, boolean z) {
        lc1 lc1Var = this.a;
        HashMap hashMap = lc1Var.d;
        if (lc1Var.E == null) {
            hf2 hf2Var = lc1Var.t;
            boolean z2 = hf2Var != null && hf2Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kc1 kc1Var = (kc1) hashMap.get(uri);
            kc1Var.getClass();
            eg2 eg2Var = kc1Var.a;
            int size = eg2Var.b.size();
            java.util.Iterator it = ek2.q(eg2Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (lc1Var.g((Uri) it.next(), elapsedRealtime)) {
                    i++;
                }
            }
            int size2 = lc1Var.v.size();
            qj2 listIterator = lc1Var.v.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                eg2 eg2Var2 = (eg2) listIterator.next();
                if (z2 ? lc1Var.g(eg2Var2.b(), elapsedRealtime) : lc1Var.e(eg2Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            jy2 jy2Var = new jy2(size, i, size2, i2, z2);
            lc1Var.c.getClass();
            ky2 l = kf9.l(jy2Var, i8Var);
            if (l != null) {
                long j = l.b;
                if (z2 && l.a == 1) {
                    hf2 hf2Var2 = lc1Var.t;
                    hf2Var2.getClass();
                    return hf2Var2.a(j);
                }
                kc1 kc1Var2 = (kc1) hashMap.get(uri);
                if (kc1Var2 != null) {
                    return kc1Var2.a(uri, j, null);
                }
            }
        }
        return false;
    }
}
