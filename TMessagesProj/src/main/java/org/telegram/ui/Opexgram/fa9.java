package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class fa9 {
    public static /* synthetic */ boolean a(Unsafe unsafe, rl9 rl9Var, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rl9Var, j, obj, obj2)) {
            if (unsafe.getObject(rl9Var, j) != obj && unsafe.getObject(rl9Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
