package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class u59 {
    public static /* synthetic */ boolean a(Unsafe unsafe, ot7 ot7Var, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ot7Var, j, obj, obj2)) {
            if (unsafe.getObject(ot7Var, j) != obj && unsafe.getObject(ot7Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
