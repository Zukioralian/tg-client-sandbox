package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class cr5 extends er5 {
    public static List a(xq5 xq5Var) {
        xq5Var.getClass();
        Iterator it = xq5Var.iterator();
        if (!it.hasNext()) {
            return cp1.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return pv0.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
