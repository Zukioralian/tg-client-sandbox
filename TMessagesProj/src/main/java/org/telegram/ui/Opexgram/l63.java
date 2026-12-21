package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public abstract class l63 {
    public static int a(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static Map b(gr4... gr4VarArr) {
        if (gr4VarArr.length <= 0) {
            return dp1.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a(gr4VarArr.length));
        c(linkedHashMap, gr4VarArr);
        return linkedHashMap;
    }

    public static final void c(LinkedHashMap linkedHashMap, gr4[] gr4VarArr) {
        for (gr4 gr4Var : gr4VarArr) {
            linkedHashMap.put(gr4Var.a, gr4Var.b);
        }
    }

    public static Map d(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return dp1.a;
        }
        int i = 0;
        if (size == 1) {
            gr4 gr4Var = (gr4) arrayList.get(0);
            gr4Var.getClass();
            Map singletonMap = Collections.singletonMap(gr4Var.a, gr4Var.b);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            gr4 gr4Var2 = (gr4) obj;
            linkedHashMap.put(gr4Var2.a, gr4Var2.b);
        }
        return linkedHashMap;
    }
}
