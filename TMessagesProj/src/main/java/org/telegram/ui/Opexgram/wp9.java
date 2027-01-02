package org.telegram.ui.Opexgram;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class wp9 extends zp9 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zp9
    public final void b(long j, Object obj, Object obj2) {
        List arrayList = null;
        List list = (List) gr9.g(obj2, j);
        int size = list.size();
        List list2 = (List) gr9.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof tp9 ? new rp9(size) : ((list2 instanceof qq9) && (list2 instanceof dp9)) ? ((dp9) list2).zzg(size) : new ArrayList(size);
            gr9.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                gr9.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof er9) {
                er9 er9Var = (er9) list2;
                rp9 rp9Var = new rp9(er9Var.size() + size);
                rp9Var.addAll(rp9Var.b.size(), er9Var);
                gr9.i(obj, j, rp9Var);
                arrayList = rp9Var;
            } else if ((list2 instanceof qq9) && (list2 instanceof dp9)) {
                dp9 dp9Var = (dp9) list2;
                if (!((kn9) dp9Var).a) {
                    list2 = dp9Var.zzg(list2.size() + size);
                    gr9.i(obj, j, list2);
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
        gr9.i(obj, j, list);
    }
}
