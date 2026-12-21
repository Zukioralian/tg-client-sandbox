package org.telegram.ui.Opexgram;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

public final class ix1 implements bt {
    public static final AtomicReference a = new AtomicReference();

    @Override // bt
    public final void a(boolean z) {
        synchronized (kx1.j) {
            ArrayList arrayList = new ArrayList(kx1.k.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kx1 kx1Var = (kx1) obj;
                if (kx1Var.e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = kx1Var.i.iterator();
                    while (it.hasNext()) {
                        kx1 kx1Var2 = ((hx1) it.next()).a;
                        if (!z) {
                            ((gc1) kx1Var2.h.get()).c();
                        }
                    }
                }
            }
        }
    }
}
