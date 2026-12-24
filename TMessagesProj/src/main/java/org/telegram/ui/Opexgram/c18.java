package org.telegram.ui.Opexgram;

public abstract class c18 {
    public static final void a(t21 t21Var, Throwable th) {
        Throwable th = null;
        try {
            ed edVar = (ed) t21Var.get(ke2.b);
            if (edVar != null) {
                edVar.c(th);
            } else {
                b18.a(t21Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                bn8.a(runtimeException, th);
                th = runtimeException;
            }
            b18.a(t21Var, th);
        }
    }
}
