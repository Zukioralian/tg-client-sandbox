package org.telegram.ui.Opexgram;

public class ks implements lm5 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public ks(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        nm5 nm5Var = j2 == 0 ? nm5.c : new nm5(0L, j2);
        this.c = new km5(nm5Var, nm5Var);
    }

    @Override // lm5
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // lm5
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // lm5
    public final km5 f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                ms msVar = (ms) obj;
                km5 b2 = msVar.i[0].b(j);
                while (true) {
                    ft0[] ft0VarArr = msVar.i;
                    if (i >= ft0VarArr.length) {
                        return b2;
                    }
                    km5 b3 = ft0VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                jy1 jy1Var = (jy1) obj;
                jy1Var.k.getClass();
                pr1 pr1Var = jy1Var.k;
                long[] jArr = (long[]) pr1Var.b;
                long[] jArr2 = (long[]) pr1Var.c;
                int f = et6.f(jArr, et6.j((jy1Var.e * j) / 1000000, 0L, jy1Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = jy1Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                nm5 nm5Var = new nm5(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new km5(nm5Var, nm5Var);
                }
                int i3 = f + 1;
                return new km5(nm5Var, new nm5((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (km5) obj;
        }
    }

    @Override // lm5
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((jy1) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ks(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ ks(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
