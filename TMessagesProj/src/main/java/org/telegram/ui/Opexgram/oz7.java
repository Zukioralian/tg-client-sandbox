package org.telegram.ui.Opexgram;
import java.io.Closeable;

public abstract class oz7 {
    public static final void a(Closeable closeable, Throwable th) {
        try {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                bn8.a(th, th2);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
