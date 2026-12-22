package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;

public final class b39 {
    public static t29 a(Object obj, Object obj2) {
        t29 t29Var = (t29) obj;
        t29 t29Var2 = (t29) obj2;
        if (!t29Var2.isEmpty()) {
            if (!t29Var.a) {
                if (t29Var.isEmpty()) {
                    t29Var = new t29();
                } else {
                    t29 t29Var3 = new t29(t29Var);
                    t29Var3.a = true;
                    t29Var = t29Var3;
                }
            }
            t29Var.b();
            if (!t29Var2.isEmpty()) {
                t29Var.putAll(t29Var2);
            }
        }
        return t29Var;
    }

    public static void b(Object obj, Object obj2) {
        t29 t29Var = (t29) obj;
        if (obj2 != null) {
            be4.c();
            return;
        }
        if (t29Var.isEmpty()) {
            return;
        }
        Iterator it = t29Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
