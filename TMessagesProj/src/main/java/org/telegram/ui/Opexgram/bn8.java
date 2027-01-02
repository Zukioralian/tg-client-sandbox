package org.telegram.ui.Opexgram;
import java.lang.reflect.Method;

public abstract class bn8 {
    public static void a(Throwable th, Throwable th2) {
        try {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = sn2.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = bx4.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
