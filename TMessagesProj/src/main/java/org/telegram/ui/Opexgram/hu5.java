package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class hu5 extends qb6 implements l42 {
    public /* synthetic */ ku5 a;
    public /* synthetic */ by3 b;

    public hu5(int arity, j21 completion) {
        super(arity, completion);
    }

    @Override // l42
    public final Object a(Object obj, Object obj2, Object obj3) {
        hu5 hu5Var = new hu5(3, (j21) obj3);
        hu5Var.a = (ku5) obj;
        hu5Var.b = (by3) obj2;
        return hu5Var.invokeSuspend(kr6.a);
    }

    @Override // ju
    public final Object invokeSuspend(Object obj) {
        a09.b(obj);
        ku5 ku5Var = this.a;
        by3 by3Var = this.b;
        Set keySet = by3Var.a().keySet();
        ArrayList arrayList = new ArrayList(qv0.c(keySet));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((pz4) it.next()).a);
        }
        Map<String, ?> all = ku5Var.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = ku5Var.b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(l63.a(linkedHashMap.size()));
        for (Object element : linkedHashMap.entrySet()) {
            Map.Entry entry = (Map.Entry) element;
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = ov0.l((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object element : linkedHashMap2.entrySet()) {
            Map.Entry entry2 = (Map.Entry) element;
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        by3 by3Var2 = new by3(new LinkedHashMap(by3Var.a()), false);
        for (Object element : linkedHashMap3.entrySet()) {
            Map.Entry entry3 = (Map.Entry) element;
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                by3Var2.d(new pz4(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                by3Var2.d(new pz4(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                by3Var2.d(new pz4(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                by3Var2.d(new pz4(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                by3Var2.d(new pz4(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                by3Var2.d(new pz4(str), (Set) value2);
            }
        }
        return new by3(new LinkedHashMap(by3Var2.a()), true);
    }
}
