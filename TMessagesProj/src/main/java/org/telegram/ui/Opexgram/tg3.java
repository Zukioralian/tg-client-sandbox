package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class tg3 extends ug3 {
    public final Object a = new Object();
    public Executor b;
    public j53 c;
    public xf3 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(xf3 xf3Var, ArrayList arrayList) {
        if (xf3Var == null) {
            f67.j("groupRoute must not be null");
            return;
        }
        synchronized (this.a) {
            Executor executor = this.b;
            if (executor != null) {
                executor.execute(new rg3(this, this.c, xf3Var, arrayList, (byte) 1));
            } else {
                this.d = xf3Var;
                this.e = new ArrayList(arrayList);
            }
        }
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
