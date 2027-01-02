package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final /* synthetic */ class u21 implements v32 {
    public final /* synthetic */ byte a = 0;

    public /* synthetic */ u21() {
    }

    @Override // v32
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                r21 r21Var = (r21) obj;
                if (r21Var instanceof w21) {
                    return (w21) r21Var;
                }
                return null;
            default:
                by3 by3Var = (by3) obj;
                Map a = by3Var.a();
                LinkedHashMap linkedHashMap = by3Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            pz4 pz4Var = (pz4) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String c = oe2.c(System.currentTimeMillis());
                            if (set.contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    by3Var.c(pz4Var, Collections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    h12.m(obj2, "duplicate element: ");
                                }
                            } else {
                                pz4Var.getClass();
                                by3Var.b();
                                linkedHashMap.remove(pz4Var);
                            }
                        }
                    } else {
                        pz4 pz4Var2 = oe2.c;
                        if (j == 0) {
                            pz4Var2.getClass();
                            by3Var.b();
                            linkedHashMap.remove(pz4Var2);
                        } else {
                            by3Var.c(pz4Var2, Long.valueOf(j));
                        }
                        break;
                    }
                }
                return null;
        }
    }

    public /* synthetic */ u21(oe2 oe2Var) {
    }
}
