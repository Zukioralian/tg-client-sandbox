package org.telegram.ui.Opexgram;

public abstract class a09 {
    public static final me5 a(Throwable th) {
        th.getClass();
        return new me5(th);
    }

    public static final void b(Object obj) {
        try {
        if (obj instanceof me5) {
            throw ((me5) obj).a;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
