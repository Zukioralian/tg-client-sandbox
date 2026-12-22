package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class ct0 implements lm5 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public ct0(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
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
        long[] jArr = this.e;
        int f = et6.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        nm5 nm5Var = new nm5(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new km5(nm5Var, nm5Var);
        }
        int i = f + 1;
        return new km5(nm5Var, new nm5(jArr[i], jArr2[i]));
    }

    @Override // lm5
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
