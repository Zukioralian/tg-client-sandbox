package org.telegram.ui.Opexgram;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public abstract class lo8 {
    public static Object a(Future future) throws ExecutionException {
        Object obj;
        boolean z = false;
        if (!future.isDone()) {
            le6.f(e19.a("Future was expected to be done: %s", future));
            return null;
        }
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static gj2 b(RuntimeException runtimeException) {
        gj2 gj2Var = new gj2();
        gj2Var.m(runtimeException);
        return gj2Var;
    }

    public static hj2 c(Object obj) {
        return obj == null ? hj2.b : new hj2(obj);
    }
}
