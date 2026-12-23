package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.Iterator;

public abstract class ma5 extends zo6 {
    public final oa5 a;

    public ma5(oa5 oa5Var) {
        this.a = oa5Var;
    }

    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        if (obj == null) {
            cq2Var.i();
            return;
        }
        cq2Var.c();
        try {
            Iterator it = this.a.a.iterator();
            while (it.hasNext()) {
                ((la5) it.next()).a(cq2Var, obj);
            }
            cq2Var.f();
        } catch (IllegalAccessException e) {
            wz8 wz8Var = ka5.a;
            le6.g("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }
}
