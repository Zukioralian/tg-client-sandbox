package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class ea9 {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, rl9 rl9Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(rl9Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(rl9Var) != obj && atomicReferenceFieldUpdater.get(rl9Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
