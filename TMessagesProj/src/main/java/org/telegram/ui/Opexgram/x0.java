package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final /* synthetic */ class x0 implements v32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x0(oe2 oe2Var, String str) {
        this.a = (byte) 4;
        this.b = str;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        kr6 kr6Var = kr6.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((v1) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                m41 m41Var = (m41) obj2;
                u31 u31Var = (u31) obj;
                u31Var.getClass();
                Executor executor = m41Var.g;
                if (executor != null) {
                    executor.execute(new i41(m41Var, u31Var, (byte) 0));
                    return kr6Var;
                }
                em2.c("executor");
                throw null;
            case 2:
                j51 j51Var = (j51) obj2;
                f62 f62Var = (f62) obj;
                f62Var.getClass();
                j51Var.f().execute(new h51(j51Var, f62Var, b2));
                return kr6Var;
            case 3:
                q51 q51Var = (q51) obj2;
                u31 u31Var2 = (u31) obj;
                u31Var2.getClass();
                Executor executor2 = q51Var.g;
                if (executor2 != null) {
                    executor2.execute(new p51(q51Var, u31Var2, b2));
                    return kr6Var;
                }
                em2.c("executor");
                throw null;
            case 4:
                String str = (String) obj2;
                by3 by3Var = (by3) obj;
                by3Var.c(oe2.d, str);
                oe2.f(by3Var, str);
                return null;
            default:
                ((fy3) obj2).e(null);
                return kr6Var;
        }
    }

    public /* synthetic */ x0(fy3 fy3Var, ey3 ey3Var) {
        this.a = (byte) 5;
        this.b = fy3Var;
    }

    public /* synthetic */ x0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
