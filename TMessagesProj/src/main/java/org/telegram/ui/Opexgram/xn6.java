package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

public final class xn6 extends AtomicReference implements Runnable {
    public static final d80 d = new d80((byte) 2);
    public static final d80 e = new d80((byte) 2);
    public static final d80 f = new d80((byte) 5);
    public static final d80 h = new d80((byte) 5);
    public final /* synthetic */ byte a = 1;
    public final Callable b;
    public final /* synthetic */ Object c;

    public xn6(dn9 dn9Var, Callable callable) {
        this.c = dn9Var;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        dm2 dm2Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof dm2;
            d80 d80Var = e;
            if (!z2) {
                if (runnable != d80Var) {
                    break;
                }
            } else {
                dm2Var = (dm2) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == d80Var || compareAndSet(runnable, d80Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(dm2Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        fm9 fm9Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof fm9;
            d80 d80Var = h;
            if (!z2) {
                if (runnable != d80Var) {
                    break;
                }
            } else {
                fm9Var = (fm9) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == d80Var || compareAndSet(runnable, d80Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(fm9Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object call;
        byte b = this.a;
        Callable callable = this.b;
        Object obj = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                yn6 yn6Var = (yn6) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = yn6Var.isDone();
                    d80 d80Var = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, d80Var)) {
                                    a(currentThread);
                                }
                                if (isDone) {
                                    return;
                                }
                                yn6Var.m(th);
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, d80Var)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    yn6Var.l(null);
                                }
                            }
                        }
                    }
                    if (isDone) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                dn9 dn9Var = (dn9) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = dn9Var.isDone();
                    d80 d80Var2 = f;
                    if (isDone2) {
                        call = null;
                    } else {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, d80Var2)) {
                                    b(currentThread2);
                                }
                                if (rl9.f.f(dn9Var, null, new kl9(th2))) {
                                    rl9.g(dn9Var);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, d80Var2)) {
                                    b(currentThread2);
                                }
                                if (rl9.f.f(dn9Var, null, rl9.h)) {
                                    rl9.g(dn9Var);
                                }
                                throw th3;
                            }
                        }
                    }
                    if (!compareAndSet(currentThread2, d80Var2)) {
                        b(currentThread2);
                    }
                    if (isDone2) {
                        return;
                    }
                    if (call == null) {
                        call = rl9.h;
                    }
                    if (rl9.f.f(dn9Var, null, call)) {
                        rl9.g(dn9Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        byte b = this.a;
        Callable callable = this.b;
        String str = "running=[NOT STARTED YET]";
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == d) {
                    str = "running=[DONE]";
                } else if (runnable instanceof dm2) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = yz4.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof fm9) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = x93.j("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return x93.j(str, ", ", callable.toString());
        }
    }

    public xn6(yn6 yn6Var, Callable callable) {
        this.c = yn6Var;
        callable.getClass();
        this.b = callable;
    }
}
