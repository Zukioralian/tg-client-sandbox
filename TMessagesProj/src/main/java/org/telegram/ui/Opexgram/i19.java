package org.telegram.ui.Opexgram;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public abstract class i19 {
    public static HashMap a(ea0 ea0Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", l19.e(ea0Var.a));
        hashMap2.put("cvc", l19.e(ea0Var.b));
        hashMap2.put("exp_month", ea0Var.c);
        hashMap2.put("exp_year", ea0Var.d);
        hashMap2.put("name", l19.e(ea0Var.e));
        hashMap2.put("currency", l19.e(ea0Var.n));
        hashMap2.put("address_line1", l19.e(ea0Var.f));
        hashMap2.put("address_line2", l19.e(ea0Var.g));
        hashMap2.put("address_city", l19.e(ea0Var.h));
        hashMap2.put("address_zip", l19.e(ea0Var.j));
        hashMap2.put("address_state", l19.e(ea0Var.i));
        hashMap2.put("address_country", l19.e(ea0Var.k));
        Iterator it = new HashSet(hashMap2.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap2.get(str) == null) {
                hashMap2.remove(str);
            }
        }
        hashMap.put("card", hashMap2);
        return hashMap;
    }
}
