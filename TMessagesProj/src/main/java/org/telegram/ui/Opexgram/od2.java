package org.telegram.ui.Opexgram;

public final class od2 {
    public final fm6 a;
    public long b;
    public boolean c;
    public int d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public boolean m;

    public od2(fm6 fm6Var) {
        this.a = fm6Var;
    }

    public final void a(int i) {
        long j = this.l;
        if (j != -9223372036854775807L) {
            long j2 = this.b;
            long j3 = this.k;
            if (j2 != j3) {
                int i2 = (int) (j2 - j3);
                this.a.sampleMetadata(j, this.m ? 1 : 0, i2, i, null);
            }
        }
    }
}
