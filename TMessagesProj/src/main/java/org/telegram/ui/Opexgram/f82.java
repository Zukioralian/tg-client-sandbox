package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

public abstract class f82 extends uu {
    public final Set E;

    private static gj9 q(Context context) {
        synchronized (gj9.g) {
            if (gj9.h == null) {
                gj9.h = new gj9(context.getApplicationContext(), context.getMainLooper());
            }
            return gj9.h;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f82(int i, ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(context, looper, q(context), i, new j95((Object) l82Var, (byte) 9), new k95((Object) m82Var, (byte) 10), (String) ny0Var.e);
        gj9 gj9Var;
        synchronized (gj9.g) {
            gj9 gj9Var2 = gj9.h;
            if (gj9Var2 == null) {
                gj9Var2 = new gj9(context.getApplicationContext(), context.getMainLooper());
                gj9.h = gj9Var2;
            }
            gj9Var = gj9Var2;
        }
        Object obj = j82.d;
        vy8.h(l82Var);
        vy8.h(m82Var);
        Set set = (Set) ny0Var.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                le6.f("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
