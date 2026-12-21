package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.Collections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

public final class pn6 {
    public static volatile h71 e;
    public final pu0 a;
    public final pu0 b;
    public final qd1 c;
    public final bp0 d;

    public pn6(pu0 pu0Var, pu0 pu0Var2, qd1 qd1Var, bp0 bp0Var, ir5 ir5Var) {
        this.a = pu0Var;
        this.b = pu0Var2;
        this.c = qd1Var;
        this.d = bp0Var;
        ((Executor) ir5Var.b).execute(new y57(ir5Var, (byte) 5));
    }

    public static pn6 a() {
        h71 h71Var = e;
        if (h71Var != null) {
            return (pn6) h71Var.f.get();
        }
        le6.f("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pn6.class) {
                if (e == null) {
                    vg5 vg5Var = new vg5((byte) 13, false);
                    context.getClass();
                    vg5Var.b = context;
                    e = vg5Var.h();
                }
            }
        }
    }

    public final nn6 c(w60 w60Var) {
        Set unmodifiableSet = yz4.z(w60Var) ? Collections.unmodifiableSet(w60.d) : Collections.singleton(new lp1("proto"));
        di a = zr.a();
        w60Var.getClass();
        a.b = "cct";
        String str = w60Var.a;
        String str2 = w60Var.b;
        if (str2 == null) {
            str2 = "";
        }
        a.c = nv1.m("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        return new nn6(unmodifiableSet, a.p(), this);
    }
}
