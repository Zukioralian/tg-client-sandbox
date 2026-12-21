package org.telegram.ui.Opexgram;
import android.content.Context;

public final class e87 {
    public static final e87 b;
    public vx a;

    static {
        e87 e87Var = new e87();
        e87Var.a = null;
        b = e87Var;
    }

    public static vx a(Context context) {
        vx vxVar;
        e87 e87Var = b;
        synchronized (e87Var) {
            vxVar = e87Var.a;
            if (vxVar == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                vxVar = new vx(context, (byte) 1);
                e87Var.a = vxVar;
            }
        }
        return vxVar;
    }
}
