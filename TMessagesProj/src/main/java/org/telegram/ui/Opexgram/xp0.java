package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.HashMap;

public final class xp0 {
    public final HashMap a = new HashMap();
    public long b;

    static {
    }

    public final wp0 a(long j) {
        wp0 wp0Var = (wp0) this.a.get(Long.valueOf(j));
        return wp0Var != null ? wp0Var : new wp0();
    }

    public final String b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String a = a(((Long) obj).longValue()).a();
            arrayList2.add(a.isEmpty() ? "Deleted Account" : jp0.l(a));
        }
        String[] strArr = jp0.a;
        int size2 = arrayList2.size();
        if (size2 == 0) {
            return "";
        }
        if (size2 == 1) {
            return (String) arrayList2.get(0);
        }
        StringBuilder sb = new StringBuilder((String) arrayList2.get(0));
        int i2 = 1;
        while (true) {
            int i3 = size2 - 1;
            if (i2 >= i3) {
                sb.append(" and ");
                sb.append((String) arrayList2.get(i3));
                return sb.toString();
            }
            sb.append(", ");
            sb.append((String) arrayList2.get(i2));
            i2++;
        }
    }
}
