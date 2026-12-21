package org.telegram.ui.Opexgram;
import java.util.Iterator;

public abstract class b18 {
    public static final void a(t21 t21Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = x21.a.iterator();
        while (it.hasNext()) {
            try {
                ((ed) it.next()).c(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    bn8.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            bn8.a(th, new xf1(t21Var));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
