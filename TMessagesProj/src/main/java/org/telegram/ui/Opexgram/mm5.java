package org.telegram.ui.Opexgram;

public final class mm5 {
    public static final mm5 c;
    public static final mm5 d;
    public static final mm5 e;
    public static final mm5 f;
    public final long a;
    public final long b;

    static {
        mm5 mm5Var = new mm5(0L, 0L);
        c = mm5Var;
        d = new mm5(Long.MAX_VALUE, Long.MAX_VALUE);
        e = new mm5(Long.MAX_VALUE, 0L);
        new mm5(0L, Long.MAX_VALUE);
        f = mm5Var;
    }

    public mm5(long j, long j2) {
        wy8.g(j >= 0);
        wy8.g(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final long a(long j, long j2, long j3) {
        long j4 = this.a;
        long j5 = this.b;
        if (j4 == 0 && j5 == 0) {
            return j;
        }
        String str = et6.a;
        long j6 = j - j4;
        long j7 = (((j4 ^ j) > 0L ? 1 : ((j4 ^ j) == 0L ? 0 : -1)) >= 0) | (((j ^ j6) > 0L ? 1 : ((j ^ j6) == 0L ? 0 : -1)) >= 0) ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
        if ((j7 == Long.MIN_VALUE && j6 != Long.MIN_VALUE) || (j7 == Long.MAX_VALUE && j6 != Long.MAX_VALUE)) {
            j7 = Long.MIN_VALUE;
        }
        long a = et6.a(j, j5);
        boolean z = j7 <= j2 && j2 <= a;
        boolean z2 = j7 <= j3 && j3 <= a;
        if (z) {
            if (!z2 || Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
        } else if (!z2) {
            return j7;
        }
        return j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mm5.class == obj.getClass()) {
            mm5 mm5Var = (mm5) obj;
            if (this.a == mm5Var.a && this.b == mm5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
