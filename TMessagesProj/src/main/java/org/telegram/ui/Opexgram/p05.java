package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import java.util.HashMap;

public abstract class p05 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(o05.a, 0);
        hashMap.put(o05.b, 1);
        hashMap.put(o05.c, 2);
        for (o05 o05Var : hashMap.keySet()) {
            a.append(((Integer) b.get(o05Var)).intValue(), o05Var);
        }
    }

    public static int a(o05 o05Var) {
        Integer num = (Integer) b.get(o05Var);
        if (num != null) {
            return num.intValue();
        }
        h12.g(o05Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static o05 b(int i) {
        o05 o05Var = (o05) a.get(i);
        if (o05Var != null) {
            return o05Var;
        }
        bq2.j(rq5.o(i, "Unknown Priority for value "));
        return null;
    }
}
