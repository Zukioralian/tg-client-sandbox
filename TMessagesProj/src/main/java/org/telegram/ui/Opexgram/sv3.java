package org.telegram.ui.Opexgram;
import android.util.Pair;

public final class sv3 implements pm5 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public sv3(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? et6.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = et6.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long r6 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((r6 == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // pm5
    public final long a() {
        return -1L;
    }

    @Override // pm5
    public final long b(long j) {
        return et6.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // pm5
    public final long c() {
        return 0L;
    }

    @Override // lm5
    public final boolean d() {
        return true;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        Pair i = i(et6.i0(et6.j(j, 0L, this.c)), this.b, this.a);
        nm5 nm5Var = new nm5(et6.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new km5(nm5Var, nm5Var);
    }

    @Override // pm5
    public final int g() {
        return -2147483647;
    }

    @Override // lm5
    public final long h() {
        return this.c;
    }
}
