package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class t59 {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ot7 ot7Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ot7Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ot7Var) != obj && atomicReferenceFieldUpdater.get(ot7Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
