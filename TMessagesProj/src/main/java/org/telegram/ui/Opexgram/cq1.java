package org.telegram.ui.Opexgram;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

public final class cq1 implements la6, v55 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public cq1(Executor executor) {
        this.c = executor;
    }

    public final void a(cn1 cn1Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(a81.class)) {
                this.a.put(a81.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(a81.class)).put(cn1Var, executor);
        }
    }
}
