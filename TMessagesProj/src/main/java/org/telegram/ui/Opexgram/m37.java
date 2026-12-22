package org.telegram.ui.Opexgram;
import java.math.RoundingMode;

public final class m37 implements lm5 {
    public final k37 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public m37(k37 k37Var, int i, long j, long j2) {
        this.a = k37Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / k37Var.c;
        this.d = j3;
        this.e = i(j3);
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
        k37 k37Var = this.a;
        long j2 = this.d - 1;
        long j3 = et6.j((k37Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = k37Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        nm5 nm5Var = new nm5(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new km5(nm5Var, nm5Var);
        }
        long j5 = j3 + 1;
        return new km5(nm5Var, new nm5(i(j5), (i * j5) + j4));
    }

    @Override // lm5
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = et6.a;
        return et6.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
