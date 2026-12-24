package org.telegram.ui.Opexgram;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class qt0 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public qt0(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : ((Map<?, ?>) hashMap).entrySet()) {
            gu2 gu2Var = (gu2) entry.getValue();
            List list = (List) this.a.get(gu2Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(gu2Var, list);
            }
            list.add((rt0) entry.getKey());
        }
    }

    public static void a(List list, qu2 qu2Var, gu2 gu2Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                rt0 rt0Var = (rt0) list.get(size);
                Method method = rt0Var.b;
                try {
                    byte b = rt0Var.a;
                    if (b == 0) {
                        method.invoke(obj, null);
                    } else if (b == 1) {
                        method.invoke(obj, qu2Var);
                    } else if (b == 2) {
                        method.invoke(obj, qu2Var, gu2Var);
                    }
                } catch (IllegalAccessException e) {
                    le6.i(e);
                    return;
                } catch (InvocationTargetException e2) {
                    le6.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
