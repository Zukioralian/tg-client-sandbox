package org.telegram.ui.Opexgram;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class ot7 implements ow7 {
    public static final Object d = new Object();
    public static final vt2 e = new vt2(ky7.class, (byte) 2);
    public static final boolean f;
    public static final s59 h;
    public volatile Object a;
    public volatile at7 b;
    public volatile it7 c;

    static {
        boolean z;
        s59 gt7Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                gt7Var = new ht7();
            } catch (Error | Exception e2) {
                try {
                    gt7Var = new ft7();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    gt7Var = new gt7();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                gt7Var = new ft7();
            } catch (NoClassDefFoundError unused2) {
                gt7Var = new gt7();
            }
        }
        th = null;
        th2 = null;
        h = gt7Var;
        if (th != null) {
            vt2 vt2Var = e;
            Logger b = vt2Var.b();
            Level level = Level.SEVERE;
            b.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            vt2Var.b().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void c(it7 it7Var) {
        it7Var.a = null;
        while (true) {
            it7 it7Var2 = this.c;
            if (it7Var2 != it7.c) {
                it7 it7Var3 = null;
                while (it7Var2 != null) {
                    it7 it7Var4 = it7Var2.b;
                    if (it7Var2.a != null) {
                        it7Var3 = it7Var2;
                    } else if (it7Var3 != null) {
                        it7Var3.b = it7Var4;
                        if (it7Var3.a == null) {
                            break;
                        }
                    } else if (h.g(this, it7Var2, it7Var4)) {
                    }
                    it7Var2 = it7Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
