package org.telegram.ui.Opexgram;

public final class ot6 implements pm5 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public ot6(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = ww8.a(j3 - j2, j);
    }

    @Override // pm5
    public final long a() {
        return this.e;
    }

    @Override // pm5
    public final long b(long j) {
        return this.a[et6.f(this.b, j, true)];
    }

    @Override // pm5
    public final long c() {
        return this.d;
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
        long[] jArr = this.a;
        int f = et6.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        nm5 nm5Var = new nm5(j2, jArr2[f]);
        if (j2 >= j || f == jArr.length - 1) {
            return new km5(nm5Var, nm5Var);
        }
        int i = f + 1;
        return new km5(nm5Var, new nm5(jArr[i], jArr2[i]));
    }

    @Override // pm5
    public final int g() {
        return this.f;
    }

    @Override // lm5
    public final long h() {
        return this.c;
    }
}
