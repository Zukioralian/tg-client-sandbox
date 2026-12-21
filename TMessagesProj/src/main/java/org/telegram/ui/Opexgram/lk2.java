package org.telegram.ui.Opexgram;

public final class lk2 implements lm5 {
    public final i8 a;
    public final i8 b;
    public long c;

    public lk2(long j, long[] jArr, long[] jArr2) {
        i8 i8Var;
        i8 i8Var2;
        wy8.g(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            i8Var = new i8(length, (byte) 8);
            this.a = i8Var;
            i8Var2 = new i8(length, (byte) 8);
            this.b = i8Var2;
        } else {
            int i = length + 1;
            i8Var = new i8(i, (byte) 8);
            this.a = i8Var;
            i8Var2 = new i8(i, (byte) 8);
            this.b = i8Var2;
            i8Var.b(0L);
            i8Var2.b(0L);
        }
        i8Var.c(jArr);
        i8Var2.c(jArr2);
        this.c = j;
    }

    @Override // lm5
    public final boolean d() {
        return this.b.b > 0;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        i8 i8Var = this.b;
        if (i8Var.b == 0) {
            nm5 nm5Var = nm5.c;
            return new km5(nm5Var, nm5Var);
        }
        int c = et6.c(i8Var, j);
        long h = i8Var.h(c);
        i8 i8Var2 = this.a;
        nm5 nm5Var2 = new nm5(h, i8Var2.h(c));
        if (h == j || c == i8Var.b - 1) {
            return new km5(nm5Var2, nm5Var2);
        }
        int i = c + 1;
        return new km5(nm5Var2, new nm5(i8Var.h(i), i8Var2.h(i)));
    }

    @Override // lm5
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        i8 i8Var = this.b;
        int i = i8Var.b;
        i8 i8Var2 = this.a;
        if (i == 0 && j > 0) {
            i8Var2.b(0L);
            i8Var.b(0L);
        }
        i8Var2.b(j2);
        i8Var.b(j);
    }
}
