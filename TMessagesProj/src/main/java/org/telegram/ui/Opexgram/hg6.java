package org.telegram.ui.Opexgram;
import java.util.Objects;

public final class hg6 {
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;

    static {
        String str = et6.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
        l = "5";
        m = "6";
    }

    public hg6() {
        t6 t6Var = t6.c;
    }

    public final long a(int i2, int i3) {
        r6 a = t6.c.a(i2);
        if (a.a != -1) {
            return a.e[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        r6 a;
        int i2;
        t6 t6Var = t6.c;
        long j3 = this.d;
        int i3 = t6Var.a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = 0;
            while (i4 < i3) {
                t6Var.a(i4).getClass();
                t6Var.a(i4).getClass();
                if (0 > j2 && ((i2 = (a = t6Var.a(i4)).a) == -1 || a.a(-1) < i2)) {
                    break;
                }
                i4++;
            }
            if (i4 < i3) {
                if (j3 != -9223372036854775807L) {
                    t6Var.a(i4).getClass();
                    if (0 <= j3) {
                    }
                }
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j2) {
        int i2 = 0;
        t6 t6Var = t6.c;
        int i3 = t6Var.a;
        int i4 = i3 - 1;
        if (i4 == i3 - 1) {
            t6Var.a(i4).getClass();
        }
        while (i4 >= 0 && j2 != Long.MIN_VALUE) {
            t6Var.a(i4).getClass();
            if (j2 >= 0) {
                break;
            }
            i4--;
        }
        if (i4 >= 0) {
            r6 a = t6Var.a(i4);
            int i5 = a.a;
            if (i5 != -1) {
                while (i2 < i5) {
                    int i6 = a.d[i2];
                    i2 = (i6 == 0 || i6 == 1) ? 0 : i2 + 1;
                }
            }
            return i4;
        }
        return -1;
    }

    public final long d(int i2) {
        t6.c.a(i2).getClass();
        return 0L;
    }

    public final int e(int i2) {
        return t6.c.a(i2).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !hg6.class.equals(obj.getClass())) {
            return false;
        }
        hg6 hg6Var = (hg6) obj;
        if (!Objects.equals(this.a, hg6Var.a) || !Objects.equals(this.b, hg6Var.b) || this.c != hg6Var.c || this.d != hg6Var.d || this.e != hg6Var.e || this.f != hg6Var.f) {
            return false;
        }
        t6 t6Var = t6.c;
        return t6Var.equals(t6Var);
    }

    public final boolean f(int i2) {
        t6 t6Var = t6.c;
        int i3 = t6Var.a;
        if (i2 != i3 - 1 || i2 != i3 - 1) {
            return false;
        }
        t6Var.a(i2).getClass();
        return false;
    }

    public final boolean g(int i2) {
        t6.c.a(i2).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i2, long j2, long j3, boolean z) {
        t6 t6Var = t6.c;
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return t6.c.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
