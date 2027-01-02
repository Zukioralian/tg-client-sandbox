package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class d19 extends t09 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // t09
    public final void a(hx8 hx8Var, hx8 hx8Var2, long j) {
        List arrayList = null;
        List list = (List) ca9.l(hx8Var2, j);
        int size = list.size();
        List list2 = (List) ca9.l(hx8Var, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof y09 ? new k09(size) : ((list2 instanceof r59) && (list2 instanceof fz8)) ? ((fz8) list2).zza(size) : new ArrayList(size);
            ca9.d(j, hx8Var, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ca9.d(j, hx8Var, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof m99) {
                m99 m99Var = (m99) list2;
                k09 k09Var = new k09(m99Var.a.size() + size);
                k09Var.addAll(m99Var);
                ca9.d(j, hx8Var, k09Var);
                arrayList = k09Var;
            } else if ((list2 instanceof r59) && (list2 instanceof fz8)) {
                fz8 fz8Var = (fz8) list2;
                if (!fz8Var.zza()) {
                    list2 = fz8Var.zza(list2.size() + size);
                    ca9.d(j, hx8Var, list2);
                }
            }
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        ca9.d(j, hx8Var, list);
    }
}
