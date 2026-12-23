package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;

public final class uq7 {
    public byte a;
    public Object b;
    public Object c;

    public uq7() {
        this.b = Collections.synchronizedMap(new qi(0));
        this.a = (byte) 0;
    }

    public final void a(String str, ku2 ku2Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            bq2.j(x93.k("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, ku2Var);
        if (this.a > 0) {
            new ya5(Looper.getMainLooper(), (byte) 4).post(new ad5(this, ku2Var, str, (byte) 3));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Object value : ((Map) this.b).entrySet()) {
            Map.Entry entry = (Map.Entry) value;
            ((ku2) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Object value : ((Map) this.b).entrySet()) {
                Map.Entry entry = (Map.Entry) value;
                Bundle bundle2 = new Bundle();
                ((ku2) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uq7(int i) {
        this.a = (byte) i;
    }
}
