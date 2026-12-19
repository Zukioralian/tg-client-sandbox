package org.telegram.ui.Opexgram;
import java.util.Iterator;
import java.util.LinkedHashMap;

public final class vw6 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((sw6) it.next()).a();
        }
        linkedHashMap.clear();
    }
}
