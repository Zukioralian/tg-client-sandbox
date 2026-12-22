package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public final class ty3 implements Iterable {
    public final HashMap a = new HashMap();
    public final ArrayList b = new ArrayList();

    public ty3(HashMap hashMap) {
        String str = (String) hashMap.get("cookie");
        if (str != null) {
            for (String str2 : str.split(";")) {
                String[] split = str2.trim().split("=");
                if (split.length == 2) {
                    this.a.put(split[0], split[1]);
                }
            }
        }
    }

    public final void g() {
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            be4.c();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.keySet().iterator();
    }
}
