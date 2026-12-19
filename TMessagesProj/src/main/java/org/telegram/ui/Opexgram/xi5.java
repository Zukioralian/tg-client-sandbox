package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class xi5 implements Iterable {
    public ui5 a;
    public ui5 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((ti5) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xi5)) {
            return false;
        }
        xi5 xi5Var = (xi5) obj;
        if (this.d != xi5Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = xi5Var.iterator();
        while (true) {
            ti5 ti5Var = (ti5) it;
            if (!ti5Var.hasNext()) {
                break;
            }
            ti5 ti5Var2 = (ti5) it2;
            if (!ti5Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) ti5Var.next();
            Object next = ti5Var2.next();
            if (entry == null) {
                if (next != null) {
                    break;
                }
            } else if (!entry.equals(next)) {
                break;
            }
        }
        return false;
    }

    public ui5 g(Object obj) {
        ui5 ui5Var = this.a;
        while (ui5Var != null && !ui5Var.a.equals(obj)) {
            ui5Var = ui5Var.c;
        }
        return ui5Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ti5 ti5Var = (ti5) it;
            if (!ti5Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) ti5Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        ui5 g = g(obj);
        if (g == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((wi5) it.next()).a(g);
            }
        }
        ui5 ui5Var = g.d;
        ui5 ui5Var2 = g.c;
        if (ui5Var != null) {
            ui5Var.c = ui5Var2;
        } else {
            this.a = ui5Var2;
        }
        ui5 ui5Var3 = g.c;
        if (ui5Var3 != null) {
            ui5Var3.d = ui5Var;
        } else {
            this.b = ui5Var;
        }
        g.c = null;
        g.d = null;
        return g.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ti5 ti5Var = new ti5(this.a, this.b, (byte) 0);
        this.c.put(ti5Var, Boolean.FALSE);
        return ti5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ti5 ti5Var = (ti5) it;
            if (!ti5Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ti5Var.next()).toString());
            if (ti5Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
