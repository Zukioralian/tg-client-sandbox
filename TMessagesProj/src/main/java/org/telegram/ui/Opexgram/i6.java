package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.HashMap;

public final class i6 implements nu2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ e6 b;
    public final /* synthetic */ f6 c;
    public final /* synthetic */ m6 d;

    public i6(m6 m6Var, String str, e6 e6Var, f6 f6Var) {
        this.d = m6Var;
        this.a = str;
        this.b = e6Var;
        this.c = f6Var;
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        m6 m6Var = this.d;
        Bundle bundle = m6Var.h;
        HashMap hashMap = m6Var.f;
        HashMap hashMap2 = m6Var.g;
        boolean equals = gu2.ON_START.equals(gu2Var);
        String str = this.a;
        if (!equals) {
            if (gu2.ON_STOP.equals(gu2Var)) {
                hashMap.remove(str);
                return;
            } else {
                if (gu2.ON_DESTROY.equals(gu2Var)) {
                    m6Var.e(str);
                    return;
                }
                return;
            }
        }
        f6 f6Var = this.c;
        e6 e6Var = this.b;
        hashMap.put(str, new k6(f6Var, e6Var));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            e6Var.e(obj);
        }
        d6 d6Var = (d6) bundle.getParcelable(str);
        if (d6Var != null) {
            bundle.remove(str);
            e6Var.e(f6Var.c(d6Var.a, d6Var.b));
        }
    }
}
