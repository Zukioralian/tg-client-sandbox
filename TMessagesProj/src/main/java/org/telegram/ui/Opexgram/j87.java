package org.telegram.ui.Opexgram;

public final class j87 {
    public int a;
    public long b;
    public int c;
    public Object d;

    public final long a() {
        int i;
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        jx3 jx3Var = (jx3) this.d;
        long j2 = j * jx3Var.g;
        if (this.a != -1 && (i = this.c) != -1) {
            j2 -= this.a + i;
        }
        if (j2 > 0) {
            return et6.Z(jx3Var.d, j2 - 1);
        }
        return -9223372036854775807L;
    }
}
