package org.telegram.ui.Opexgram;

public abstract class jq6 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];

    public static void a(int i, Object obj) {
        if (obj == null || d(i, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(x93.j(obj.getClass().getName(), " cannot be cast to ", rq5.o(i, "kotlin.jvm.functions.Function")));
        em2.b(classCastException, jq6.class.getName());
        throw classCastException;
    }

    public static final int b(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int c(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static boolean d(int i, Object obj) {
        if (obj instanceof k42) {
            if ((obj instanceof t42 ? ((t42) obj).getArity() : obj instanceof t32 ? 0 : obj instanceof v32 ? 1 : obj instanceof j42 ? 2 : obj instanceof l42 ? 3 : -1) == i) {
                return true;
            }
        }
        return false;
    }
}
