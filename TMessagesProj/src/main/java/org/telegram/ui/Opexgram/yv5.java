package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicInteger;

public final class yv5 {
    public final fy3 a = new fy3();
    public final vg5 b = new vg5((byte) 5);
    public final w72 c = new w72((Object) new xv5(2, null), (byte) 27);

    public yv5(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:

        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:

        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:

        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [yv5] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [fy3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(v32 v32Var, j21 j21Var) {
        vv5 continuation = j21Var instanceof vv5 ? (vv5) j21Var : new vv5(this, j21Var);
        if ((continuation.e & Integer.MIN_VALUE) != 0) {
            continuation.e -= Integer.MIN_VALUE;
        }
        Object result = continuation.c;
        int state = continuation.e;
        fy3 mutex;
        if (state == 0) {
            a09.b(result);
            continuation.a = v32Var;
            mutex = this.a;
            continuation.b = mutex;
            continuation.e = 1;
            if (mutex.c(continuation) == c31.a) {
                return c31.a;
            }
        } else if (state == 1) {
            v32Var = (v32) continuation.a;
            mutex = (fy3) continuation.b;
            a09.b(result);
        } else if (state == 2) {
            mutex = (fy3) continuation.a;
            try {
                a09.b(result);
            } catch (Throwable th) {
                mutex.e(null);
                throw th;
            }
            mutex.e(null);
            return result;
        } else {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        continuation.a = mutex;
        continuation.b = null;
        continuation.e = 2;
        try {
            result = v32Var.invoke(continuation);
        } catch (Throwable th) {
            mutex.e(null);
            throw th;
        }
        if (result == c31.a) {
            return result;
        }
        mutex.e(null);
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(j42 j42Var, j21 j21Var) {
        wv5 continuation = j21Var instanceof wv5 ? (wv5) j21Var : new wv5(this, j21Var);
        if ((continuation.e & Integer.MIN_VALUE) != 0) {
            continuation.e -= Integer.MIN_VALUE;
        }
        Object result = continuation.c;
        int state = continuation.e;
        fy3 mutex;
        boolean unlock;
        if (state == 0) {
            a09.b(result);
            mutex = this.a;
            unlock = mutex.d();
            continuation.a = mutex;
            continuation.b = unlock;
            continuation.e = 1;
            try {
                result = j42Var.invoke(Boolean.valueOf(unlock), continuation);
            } catch (Throwable th) {
                if (unlock) {
                    mutex.e(null);
                }
                throw th;
            }
            if (result == c31.a) {
                return result;
            }
        } else if (state == 1) {
            mutex = (fy3) continuation.a;
            unlock = continuation.b;
            try {
                a09.b(result);
            } catch (Throwable th) {
                if (unlock) {
                    mutex.e(null);
                }
                throw th;
            }
        } else {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        if (unlock) {
            mutex.e(null);
        }
        return result;
    }
}
