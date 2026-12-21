package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;

public abstract class c49 {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l97 l97Var = (l97) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", l97Var.a);
            bundle.putLong("event_timestamp", l97Var.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
