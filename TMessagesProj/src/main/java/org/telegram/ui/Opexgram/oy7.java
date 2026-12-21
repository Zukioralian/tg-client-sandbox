package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public abstract class oy7 {
    public static l40 a(int i, j40 j40Var, int i2) {
        int i3 = i2 & 2;
        j40 j40Var2 = j40.a;
        if (i3 != 0) {
            j40Var = j40Var2;
        }
        if (i == -2) {
            if (j40Var != j40Var2) {
                return new kz0(1, j40Var);
            }
            lb0.i.getClass();
            return new l40(kb0.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? j40Var == j40Var2 ? new l40(i) : new kz0(i, j40Var) : new l40(ConnectionsManager.DEFAULT_DATACENTER_ID) : j40Var == j40Var2 ? new l40(0) : new kz0(1, j40Var);
        }
        if (j40Var == j40Var2) {
            return new kz0(1, j40.b);
        }
        bq2.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
