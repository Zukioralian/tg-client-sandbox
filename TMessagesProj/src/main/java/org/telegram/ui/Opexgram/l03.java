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
        Unsafe unsafe = ak.a;
        a = unsafe.objectFieldOffset(l03.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(l03.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(l03.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(l03 l03Var, int i) {
        l03 l03Var2;
        l03 l03Var3;
        while (true) {
            l03 h = this.h();
            if (h instanceof pw2) {
                return (((pw2) h).d & i) == 0 && h.c(l03Var, i);
            }
            Unsafe unsafe = ak.a;
            unsafe.putObjectVolatile(l03Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(l03Var, j, this);
            while (true) {
                Unsafe unsafe2 = ak.a;
                l03Var2 = this;
                l03Var3 = l03Var;
                if (unsafe2.compareAndSwapObject(h, a, l03Var2, l03Var3)) {
                    l03Var3.e(l03Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != l03Var2) {
                    break;
                }
                this = l03Var2;
                l03Var = l03Var3;
            }
            this = l03Var2;
            l03Var = l03Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:

        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l03 d() {
        l03 l03Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ak.a;
            long j = b;
            l03 l03Var2 = (l03) unsafe2.getObjectVolatile(this, j);
            l03 l03Var3 = null;
            l03 l03Var4 = l03Var2;
            while (l03Var4 != null) {
                Unsafe unsafe3 = ak.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(l03Var4, j2);
                if (objectVolatile != this) {
                    l03 l03Var5 = l03Var2;
                    l03Var = this;
                    if (l03Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof yb5)) {
                        objectVolatile.getClass();
                        l03Var3 = l03Var4;
                        l03Var4 = (l03) objectVolatile;
                    } else if (l03Var3 != null) {
                        l03 l03Var6 = ((yb5) objectVolatile).a;
                        do {
                            l03 l03Var7 = l03Var4;
                            unsafe = ak.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(l03Var3, a, l03Var7, l03Var6);
                            l03Var4 = l03Var7;
                            if (compareAndSwapObject) {
                                this = l03Var;
                                l03Var4 = l03Var3;
                                l03Var2 = l03Var5;
                                l03Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(l03Var3, j2) == l03Var4);
                    } else {
                        if (l03Var4 == null) {
                            be4.c();
                            return null;
                        }
                        l03Var4 = (l03) unsafe3.getObjectVolatile(l03Var4, j);
                    }
                    this = l03Var;
                    l03Var2 = l03Var5;
                } else {
                    if (l03Var2 == l03Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ak.a;
                        l03 l03Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(l03Var8, b, l03Var2, l03Var4);
                        l03 l03Var9 = l03Var2;
                        l03Var = l03Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(l03Var, j) == l03Var9) {
                            this = l03Var;
                            l03Var2 = l03Var9;
                        }
                    }
                }
                this = l03Var;
            }
            be4.c();
            return null;
        }
    }

    public final void e(l03 l03Var) {
        l03 l03Var2;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = b;
            l03 l03Var3 = (l03) unsafe.getObjectVolatile(l03Var, j);
            if (this.f() != l03Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ak.a;
                l03Var2 = this;
                l03 l03Var4 = l03Var;
                if (unsafe2.compareAndSwapObject(l03Var4, b, l03Var3, l03Var2)) {
                    if (l03Var2.i()) {
                        l03Var4.d();
                        return;
                    }
                    return;
                } else {
                    l03Var = l03Var4;
                    if (unsafe2.getObjectVolatile(l03Var4, j) != l03Var3) {
                        break;
                    } else {
                        this = l03Var2;
                    }
                }
            }
            this = l03Var2;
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
        return new k03(this, ea1.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ea1.a(this);
    }
}
