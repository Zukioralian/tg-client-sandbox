package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class pe1 {
    public final String a;
    public final w72 b;

    public pe1(Set set, w72 w72Var) {
        this.a = b(set);
        this.b = w72Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            mr mrVar = (mr) it.next();
            sb.append(mrVar.a);
            sb.append('/');
            sb.append(mrVar.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        w72 w72Var = this.b;
        synchronized (((HashSet) w72Var.b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) w72Var.b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(w72Var.R());
    }
}
