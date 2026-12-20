package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;

public abstract class mf {
    public static final int a = -100;
    public static final ri b = new ri(0);
    public static final Object c = new Object();

    public static void c(xf xfVar) {
        synchronized (c) {
            ri riVar = b;
            riVar.getClass();
            ni niVar = new ni(riVar);
            while (niVar.hasNext()) {
                mf mfVar = (mf) ((WeakReference) niVar.next()).get();
                if (mfVar == xfVar || mfVar == null) {
                    niVar.remove();
                }
            }
        }
    }

    public abstract void b();

    public abstract boolean d(int i);
}
