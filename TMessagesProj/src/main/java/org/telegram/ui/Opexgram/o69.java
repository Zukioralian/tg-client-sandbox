package org.telegram.ui.Opexgram;
import java.util.Iterator;

public abstract class o69 {
    public static int a(as7 as7Var) {
        Iterator it = as7Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }
}
