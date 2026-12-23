package org.telegram.ui.Opexgram;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class vb5 {
    public final HashMap a;

    public vb5(Set set) {
        this.a = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ub5 ub5Var = (ub5) it.next();
            HashMap hashMap = this.a;
            ub5Var.getClass();
            hashMap.put(c71.class, ub5Var.a);
        }
    }

    public final void a(IBinder iBinder) {
        synchronized (this.a) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new as8();
            for (Object value : this.a.entrySet()) {
                Map.Entry entry = (Map.Entry) value;
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                throw null;
            }
        }
    }

    public vb5(byte b) {
        switch (b) {
            case 2:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }
}
