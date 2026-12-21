package org.telegram.ui.Opexgram;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public abstract class g59 {
    public static boolean a(fs5 fs5Var, Collection collection) {
        collection.getClass();
        if (collection instanceof ym7) {
            collection = ((ym7) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= fs5Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= fs5Var.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = fs5Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
