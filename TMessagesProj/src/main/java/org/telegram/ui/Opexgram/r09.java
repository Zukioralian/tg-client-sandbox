package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

public abstract class r09 {
    public static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static ds5 b(Set set, gz4 gz4Var) {
        if (set instanceof SortedSet) {
            SortedSet set2 = (SortedSet) set;
            if (!(set2 instanceof ds5)) {
                return new es5(set2, gz4Var);
            }
            ds5 ds5Var = (ds5) set2;
            gz4 gz4Var2 = ds5Var.b;
            gz4Var2.getClass();
            return new es5((SortedSet) ds5Var.a, new hz4(Arrays.asList(gz4Var2, gz4Var)));
        }
        if (!(set instanceof ds5)) {
            set.getClass();
            return new ds5(set, gz4Var);
        }
        ds5 ds5Var2 = (ds5) set;
        gz4 gz4Var3 = ds5Var2.b;
        gz4Var3.getClass();
        return new ds5(ds5Var2.a, new hz4(Arrays.asList(gz4Var3, gz4Var)));
    }

    public static int c(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static cs5 d(ek2 ek2Var, ek2 ek2Var2) {
        wy8.l(ek2Var, "set1");
        wy8.l(ek2Var2, "set2");
        return new cs5(ek2Var, ek2Var2);
    }
}
