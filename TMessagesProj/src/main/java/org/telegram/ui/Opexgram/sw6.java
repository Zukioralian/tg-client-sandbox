package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public abstract class sw6 {
    public final o84 a;

    public sw6() {
        o84 o84Var = new o84();
        o84Var.b = new su0((byte) 23);
        o84Var.c = new LinkedHashMap();
        o84Var.d = new LinkedHashSet();
        this.a = o84Var;
    }

    public final void a() {
        o84 o84Var = this.a;
        if (!o84Var.a) {
            o84Var.a = true;
            synchronized (((su0) o84Var.b)) {
                Iterator it = ((LinkedHashMap) o84Var.c).values().iterator();
                while (it.hasNext()) {
                    o84.a((AutoCloseable) it.next());
                }
                Iterator it2 = ((LinkedHashSet) o84Var.d).iterator();
                while (it2.hasNext()) {
                    o84.a((AutoCloseable) it2.next());
                }
                ((LinkedHashSet) o84Var.d).clear();
            }
        }
        b();
    }

    public void b() {
    }
}
