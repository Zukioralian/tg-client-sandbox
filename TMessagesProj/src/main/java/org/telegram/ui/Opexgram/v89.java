package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public abstract class v89 {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ue9 ue9Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ue9Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ue9Var) != obj && atomicReferenceFieldUpdater.get(ue9Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
