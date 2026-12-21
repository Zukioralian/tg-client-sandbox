package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import java.util.ArrayList;

public final class bh3 {
    public final vg3 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final vg5 d;
    public q02 e;

    public bh3(vg3 vg3Var, boolean z) {
        this.a = vg3Var;
        this.d = (vg5) vg3Var.d;
        this.c = z;
    }

    public final ch3 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ch3 ch3Var = (ch3) obj;
            if (ch3Var.b.equals(str)) {
                return ch3Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
