package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.Map;

public final class rj5 implements vj5 {
    public final wj5 a;
    public boolean b;
    public Bundle c;
    public final yb6 d;

    public rj5(wj5 wj5Var, ww6 ww6Var) {
        wj5Var.getClass();
        this.a = wj5Var;
        this.d = new yb6(new pv1(ww6Var, (byte) 2));
    }

    public final void a() {
        if (this.b) {
            return;
        }
        Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (a != null) {
            bundle.putAll(a);
        }
        this.c = bundle;
        this.b = true;
    }

    @Override // vj5
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((Map<?, ?>) ((sj5) this.d.a()).b).entrySet()) {
            String str = (String) entry.getKey();
            Bundle saveState = ((pj5) entry.getValue()).e.saveState();
            if (!em2.a(saveState, Bundle.EMPTY)) {
                bundle.putBundle(str, saveState);
            }
        }
        this.b = false;
        return bundle;
    }
}
