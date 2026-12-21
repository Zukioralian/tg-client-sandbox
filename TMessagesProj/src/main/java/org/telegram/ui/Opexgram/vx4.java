package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;

public final class vx4 {
    public static final vx4 b = new ux4().b();
    public static final String c;
    public final ny1 a;

    static {
        String str = et6.a;
        c = "0";
    }

    public vx4(ny1 ny1Var) {
        this.a = ny1Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ny1 ny1Var = this.a;
            if (i >= ny1Var.a.size()) {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(ny1Var.a(i)));
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vx4) {
            return this.a.equals(((vx4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
