package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

public final class j56 implements bz1, x42, cz1 {
    public static final /* synthetic */ long e;
    static {
        try {
            e = ak.a.objectFieldOffset(j56.class.getDeclaredField("_state$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ Object _state$volatile;
    public k56[] a;
    public int b;
    public int c;
    public int d;

    public j56(Object obj) {
        this._state$volatile = obj;
    }

    public final void a(k56 k56Var) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            k56Var.getClass();
            k56Var.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = qk7.c;
        }
        d(null, obj);
    }

    @Override // cz1
    public final Object c(Object obj, j21 j21Var) {
        b(obj);
        return kr6.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        k56[] k56VarArr;
        j01 j01Var;
        synchronized (this) {
            Unsafe unsafe = ak.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !em2.a(objectVolatile, obj)) {
                return false;
            }
            if (em2.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) != 0) {
                this.d = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.d = i3;
            k56[] k56VarArr2 = this.a;
            while (true) {
                if (k56VarArr2 != null) {
                    for (k56 k56Var : k56VarArr2) {
                        if (k56Var != null) {
                            AtomicReference atomicReference = k56Var.a;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 != null && obj3 != (j01Var = mm7.b)) {
                                    j01 j01Var2 = mm7.a;
                                    if (obj3 != j01Var2) {
                                        while (!atomicReference.compareAndSet(obj3, j01Var2)) {
                                            if (atomicReference.get() != obj3) {
                                                break;
                                            }
                                        }
                                        ((c90) obj3).resumeWith(kr6.a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj3, j01Var)) {
                                        if (atomicReference.get() != obj3) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.d;
                    if (i == i3) {
                        this.d = i3 + 1;
                        return true;
                    }
                    k56VarArr = this.a;
                }
                k56VarArr2 = k56VarArr;
                i3 = i;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cd, code lost:

        if (r13.equals(r15) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012c, code lost:

        if (r9 == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:

        if (r15 != r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b2 A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f8 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0034, B:15:0x00b2, B:17:0x00bc, B:19:0x00c2, B:20:0x00c6, B:23:0x00c9, B:25:0x00e9, B:27:0x00f8, B:28:0x0114, B:30:0x011a, B:33:0x0120, B:34:0x0123, B:42:0x00cf, B:45:0x00d6, B:49:0x012f, B:50:0x0134, B:54:0x0049), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [k56] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [k56] */
    /* JADX WARN: Type inference failed for: r2v16, types: [k56] */
    /* JADX WARN: Type inference failed for: r2v17, types: [k56] */
    /* JADX WARN: Type inference failed for: r2v19, types: [k56] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [j56] */
    @Override // bz1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cz1 cz1Var, j21 j21Var) {
        i56 i56Var;
        if (j21Var instanceof i56) {
            i56Var = (i56) j21Var;
            int i = i56Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                i56Var.l = i - Integer.MIN_VALUE;
            } else {
                i56Var = new i56(this, j21Var);
            }
        } else {
            i56Var = new i56(this, j21Var);
        }
        Object obj = i56Var.f;
        c31 c31Var = c31.a;
        int state = i56Var.l;
        k56 k56Var = null;
        cz1 cz1Var2 = cz1Var;
        io2 io2Var = null;
        j56 j56Var = this;
        Object arg = null;
        while (true) {
            if (state == 0) {
                a09.b(obj);
                synchronized (this) {
                    k56[] k56VarArr = this.a;
                    if (k56VarArr == null) {
                        k56VarArr = new k56[2];
                        this.a = k56VarArr;
                    } else if (this.b >= k56VarArr.length) {
                        Object[] copyOf = Arrays.copyOf(k56VarArr, k56VarArr.length << 1);
                        this.a = (k56[]) copyOf;
                        k56VarArr = (k56[]) copyOf;
                    }
                    int i2 = this.c;
                    do {
                        k56Var = k56VarArr[i2];
                        if (k56Var == null) {
                            k56Var = new k56();
                            k56VarArr[i2] = k56Var;
                        }
                        i2++;
                        if (i2 >= k56VarArr.length) {
                            i2 = 0;
                        }
                    } while (k56Var.a.get() != null);
                    k56Var.a.set(mm7.a);
                    this.c = i2;
                    this.b++;
                }
                io2Var = (io2) i56Var.getContext().get(ke2.c);
                j56Var = this;
                cz1Var2 = cz1Var;
                obj = null;
                arg = null;
                state = 10;
                continue;
            }
            if (state == 1) {
                k56Var = i56Var.c;
                cz1Var2 = i56Var.b;
                j56Var = i56Var.a;
                a09.b(obj);
                io2Var = (io2) i56Var.getContext().get(ke2.c);
                obj = null;
                arg = null;
                state = 10;
                continue;
            }
            if (state == 2) {
                obj = i56Var.e;
                io2Var = i56Var.d;
                k56Var = i56Var.c;
                cz1Var2 = i56Var.b;
                j56Var = i56Var.a;
                a09.b(obj);
                arg = obj;
                state = 20;
                continue;
            }
            if (state == 3) {
                obj = i56Var.e;
                io2Var = i56Var.d;
                k56Var = i56Var.c;
                cz1Var2 = i56Var.b;
                j56Var = i56Var.a;
                a09.b(obj);
                state = 10;
                continue;
            }
            if (state == 10) {
                if (j56Var == null) {
                    throw new ClassCastException();
                }
                Object stateObj = ak.a.getObjectVolatile(j56Var, e);
                if (io2Var != null && !io2Var.isActive()) {
                    throw io2Var.getCancellationException();
                }
                if (obj != null && obj.equals(stateObj)) {
                    arg = obj;
                } else {
                    arg = stateObj == qk7.c ? null : stateObj;
                }
                i56Var.a = j56Var;
                i56Var.b = cz1Var2;
                i56Var.c = k56Var;
                i56Var.d = io2Var;
                i56Var.e = stateObj;
                i56Var.l = 2;
                Object res = cz1Var2.c(arg, i56Var);
                if (res == c31Var) {
                    return c31Var;
                }
                obj = stateObj;
                arg = obj;
                state = 20;
                continue;
            }
            if (state == 20) {
                Object andSet = k56Var.a.getAndSet(mm7.a);
                andSet.getClass();
                if (andSet != mm7.b) {
                    i56Var.a = j56Var;
                    i56Var.b = cz1Var2;
                    i56Var.c = k56Var;
                    i56Var.d = io2Var;
                    i56Var.e = arg;
                    i56Var.l = 3;
                    kr6 kr6Var = kr6.a;
                    c90 c90Var = new c90(1, tr8.a(i56Var));
                    c90Var.s();
                    AtomicReference atomicReference = k56Var.a;
                    while (!atomicReference.compareAndSet(mm7.a, c90Var)) {
                        if (atomicReference.get() != mm7.a) {
                            c90Var.resumeWith(kr6Var);
                            break;
                        }
                    }
                    Object q = c90Var.q();
                    Object p2 = andSet;
                    if (q == c31.a) {
                        p2 = q;
                    }
                    if (p2 != c31Var) {
                        obj = arg;
                        state = 10;
                        continue;
                    }
                    return c31Var;
                }
                obj = arg;
                state = 10;
                continue;
            }
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    @Override // x42
    public final bz1 k(int i, j40 j40Var) {
        return ((((i < 0 || i >= 2) && i != -2) || j40Var != j40.b) && !((i == 0 || i == -3) && j40Var == j40.a)) ? new ed0(this, zo1.a, i, j40Var) : this;
    }
}
