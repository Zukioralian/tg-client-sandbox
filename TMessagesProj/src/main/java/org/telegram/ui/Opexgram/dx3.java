package org.telegram.ui.Opexgram;

public final class dx3 implements lm5 {
    public final long a;
    public final ex3[] b;
    public final int c;

    public dx3(long j, ex3[] ex3VarArr, int i) {
        this.a = j;
        this.b = ex3VarArr;
        this.c = i;
    }

    @Override // lm5
    public final boolean d() {
        return true;
    }

    @Override // lm5
    public final boolean e() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab  */
    @Override // lm5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final km5 f(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i = 0;
        int b;
        ex3[] ex3VarArr = this.b;
        int length = ex3VarArr.length;
        nm5 nm5Var = nm5.c;
        if (length == 0) {
            return new km5(nm5Var, nm5Var);
        }
        int i2 = this.c;
        if (i2 != -1) {
            gm6 gm6Var = ex3VarArr[i2].b;
            int a = gm6Var.a(j);
            if (a == -1) {
                a = gm6Var.b(j);
            }
            long[] jArr = gm6Var.c;
            long[] jArr2 = gm6Var.f;
            if (a == -1) {
                return new km5(nm5Var, nm5Var);
            }
            j3 = jArr2[a];
            j2 = jArr[a];
            if (j3 < j && a < gm6Var.b - 1 && (b = gm6Var.b(j)) != -1 && b != a) {
                j5 = jArr2[b];
                j4 = jArr[b];
                long j6 = j2;
                for (i = 0; i < ex3VarArr.length; i++) {
                    if (i != i2) {
                        gm6 gm6Var2 = ex3VarArr[i].b;
                        long[] jArr3 = gm6Var2.c;
                        int a2 = gm6Var2.a(j3);
                        if (a2 == -1) {
                            a2 = gm6Var2.b(j3);
                        }
                        if (a2 != -1) {
                            j6 = Math.min(jArr3[a2], j6);
                        }
                        if (j5 != -9223372036854775807L) {
                            int a3 = gm6Var2.a(j5);
                            if (a3 == -1) {
                                a3 = gm6Var2.b(j5);
                            }
                            if (a3 != -1) {
                                j4 = Math.min(jArr3[a3], j4);
                            }
                        }
                    }
                }
                nm5 nm5Var2 = new nm5(j3, j6);
                return j5 != -9223372036854775807L ? new km5(nm5Var2, nm5Var2) : new km5(nm5Var2, new nm5(j5, j4));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -1;
        j5 = -9223372036854775807L;
        long j62 = j2;
        while (i < ex3VarArr.length) {
        }
        nm5 nm5Var22 = new nm5(j3, j62);
        if (j5 != -9223372036854775807L) {
        }

        return null;
}

    @Override // lm5
    public final long h() {
        return this.a;
    }
}
