package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class ox2 {
    public final Thread a;
    public final cc6 b;
    public final mx2 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ox2(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, qu0 qu0Var, mx2 mx2Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = mx2Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || qu0Var == null || mx2Var == null) {
            this.b = null;
        } else {
            this.b = ((ac6) qu0Var).a(looper, new xj1(this, (byte) 2));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new nx2(obj));
        }
    }

    public final void b() {
        if (this.i) {
            wy8.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            cc6 cc6Var = this.b;
            cc6Var.getClass();
            Handler handler = cc6Var.a;
            if (!handler.hasMessages(1)) {
                bc6 a = cc6Var.a(1);
                Message message = a.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                a.a();
            }
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, lx2 lx2Var) {
        if (this.i) {
            wy8.p(Thread.currentThread() == this.a);
        }
        this.f.add(new a4(new CopyOnWriteArraySet(this.d), i, lx2Var, (byte) 27));
    }

    public final void d() {
        if (this.i) {
            wy8.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            nx2 nx2Var = (nx2) it.next();
            mx2 mx2Var = this.c;
            nx2Var.d = true;
            if (mx2Var != null && nx2Var.c) {
                nx2Var.c = false;
                mx2Var.a(nx2Var.a, nx2Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(int i, lx2 lx2Var) {
        c(i, lx2Var);
        b();
    }

    public ox2(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
