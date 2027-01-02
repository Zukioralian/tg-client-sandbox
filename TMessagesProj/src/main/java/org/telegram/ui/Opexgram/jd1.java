package org.telegram.ui.Opexgram;
import java.math.BigInteger;

public final class jd1 implements lm5 {
    public final /* synthetic */ kd1 a;

    public jd1(kd1 kd1Var) {
        this.a = kd1Var;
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
        kd1 kd1Var = this.a;
        long j2 = kd1Var.b;
        BigInteger valueOf = BigInteger.valueOf((kd1Var.d.i * j) / 1000000);
        long j3 = kd1Var.c;
        nm5 nm5Var = new nm5(j, et6.j((valueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(kd1Var.f)).longValue() + j2) - 30000, kd1Var.b, j3 - 1));
        return new km5(nm5Var, nm5Var);
    }

    @Override // lm5
    public final long h() {
        return (this.a.f * 1000000) / this.a.d.i;
    }
}
