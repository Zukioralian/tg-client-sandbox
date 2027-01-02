package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

public final class o03 {
    public static final j01 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        try {
        Unsafe unsafe = ak.a;
        f = unsafe.objectFieldOffset(o03.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(o03.class.getDeclaredField("_state$volatile"));
        e = new j01("REMOVE_FROZEN", (byte) 1);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public o03(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            le6.f("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        le6.f("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        o03 o03Var = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(o03Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (longVolatile & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = o03Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = o03Var.b;
            AtomicReferenceArray atomicReferenceArray = o03Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(o03Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i3 & i2, runnable);
                    o03 o03Var2 = this;
                    while ((ak.a.getLongVolatile(o03Var2, j) & 1152921504606846976L) != 0) {
                        o03Var2 = o03Var2.c();
                        AtomicReferenceArray atomicReferenceArray2 = o03Var2.d;
                        int i4 = o03Var2.c & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof n03) && ((n03) obj).a == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            o03Var2 = null;
                        }
                        if (o03Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                o03Var = this;
            } else {
                int i5 = o03Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = ak.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            o03 o03Var = this;
            if (ak.a.compareAndSwapLong(o03Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
        }
    }

    public final o03 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ak.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = ak.a;
            long j3 = f;
            o03 o03Var = (o03) unsafe3.getObjectVolatile(this, j3);
            if (o03Var != null) {
                return o03Var;
            }
            o03 o03Var2 = new o03(this.a << 1, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new n03(i);
                }
                o03Var2.d.set(o03Var2.c & i, obj);
                i++;
            }
            ak.a.putLongVolatile(o03Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = ak.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, o03Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:

        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d() {
        o03 o03Var = this;
        while (true) {
            Unsafe unsafe = ak.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(o03Var, j);
            if ((longVolatile & 1152921504606846976L) == 0) {
                int i = (int) (longVolatile & 1073741823);
                int i2 = o03Var.c;
                int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
                int i4 = i2 & i;
                if (i3 == i4) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = o03Var.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = o03Var.b;
                if (obj == null) {
                    if (z) {
                        break;
                    }
                } else {
                    if (obj instanceof n03) {
                        break;
                    }
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(o03Var, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    o03Var = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = ak.a;
                            long j3 = g;
                            long longVolatile2 = unsafe2.getLongVolatile(o03Var, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                o03Var = o03Var.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(o03Var, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    o03Var.d.set(i5 & o03Var.c, null);
                                    o03Var = null;
                                } else {
                                    continue;
                                }
                            }
                            if (o03Var == null) {
                                return obj;
                            }
                        }
                    }
                }
            } else {
                return e;
            }
        }

        return null;
}
}
