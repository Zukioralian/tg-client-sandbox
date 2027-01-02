package org.telegram.ui.Opexgram;
import sun.misc.Unsafe;

public abstract class l03 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        try {
        Unsafe unsafe = ak.a;
        a = unsafe.objectFieldOffset(l03.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(l03.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(l03.class.getDeclaredField("_removedRef$volatile"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final boolean c(l03 node, int permissions) {
        l03 current = this;
        while (true) {
            l03 previous = current.h();
            if (previous instanceof pw2) {
                return (((pw2) previous).d & permissions) == 0 && previous.c(node, permissions);
            }
            Unsafe unsafe = ak.a;
            unsafe.putObjectVolatile(node, b, previous);
            long nextOffset = a;
            unsafe.putObjectVolatile(node, nextOffset, current);
            while (true) {
                Unsafe retryUnsafe = ak.a;
                l03 receiver = current;
                l03 inserted = node;
                if (retryUnsafe.compareAndSwapObject(previous, a, receiver, inserted)) {
                    inserted.e(receiver);
                    return true;
                }
                current = receiver;
                node = inserted;
                if (retryUnsafe.getObjectVolatile(previous, nextOffset) != receiver) {
                    break;
                }
            }
        }
    }

    public final l03 d() {
        l03 current = this;
        restart: while (true) {
            Unsafe unsafe = ak.a;
            long previousOffset = b;
            l03 oldPrevious = (l03) unsafe.getObjectVolatile(current, previousOffset);
            l03 last = null;
            l03 previous = oldPrevious;
            while (previous != null) {
                Unsafe traversalUnsafe = ak.a;
                long nextOffset = a;
                Object next = traversalUnsafe.getObjectVolatile(previous, nextOffset);
                if (next == current) {
                    if (oldPrevious == previous) {
                        return previous;
                    }
                    while (true) {
                        Unsafe retryUnsafe = ak.a;
                        l03 receiver = current;
                        if (retryUnsafe.compareAndSwapObject(receiver, b, oldPrevious, previous)) {
                            return previous;
                        }
                        current = receiver;
                        if (retryUnsafe.getObjectVolatile(receiver, previousOffset) != oldPrevious) {
                            continue restart;
                        }
                    }
                }
                if (current.i()) {
                    return null;
                }
                if (next instanceof yb5) {
                    if (last != null) {
                        l03 successor = ((yb5) next).a;
                        while (true) {
                            Unsafe retryUnsafe = ak.a;
                            if (retryUnsafe.compareAndSwapObject(last, a, previous, successor)) {
                                previous = last;
                                last = null;
                                break;
                            }
                            if (retryUnsafe.getObjectVolatile(last, nextOffset) != previous) {
                                continue restart;
                            }
                        }
                    } else {
                        previous = (l03) traversalUnsafe.getObjectVolatile(previous, previousOffset);
                    }
                } else {
                    next.getClass();
                    last = previous;
                    previous = (l03) next;
                }
            }
            be4.c();
            return null;
        }
    }

    public final void e(l03 node) {
        l03 current = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long previousOffset = b;
            l03 previous = (l03) unsafe.getObjectVolatile(node, previousOffset);
            if (current.f() != node) {
                return;
            }
            while (true) {
                Unsafe retryUnsafe = ak.a;
                l03 receiver = current;
                l03 successor = node;
                if (retryUnsafe.compareAndSwapObject(successor, b, previous, receiver)) {
                    if (receiver.i()) {
                        successor.d();
                    }
                    return;
                }
                current = receiver;
                node = successor;
                if (retryUnsafe.getObjectVolatile(successor, previousOffset) != previous) {
                    break;
                }
            }
        }
    }

    public final Object f() {
        return ak.a.getObjectVolatile(this, a);
    }

    public final l03 g() {
        Object f = f();
        yb5 yb5Var = f instanceof yb5 ? (yb5) f : null;
        if (yb5Var != null) {
            return yb5Var.a;
        }
        f.getClass();
        return (l03) f;
    }

    public final l03 h() {
        l03 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ak.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            l03 l03Var = (l03) objectVolatile;
            if (!l03Var.i()) {
                return l03Var;
            }
            objectVolatile = ak.a.getObjectVolatile(l03Var, j);
        }
    }

    public boolean i() {
        return f() instanceof yb5;
    }

    public String toString() {
        return new StringBuilder()
                .append(new k03(this, ea1.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1))
                .append('@')
                .append(ea1.a(this))
                .toString();
    }
}
