package org.telegram.ui.Opexgram;

public abstract class av implements k83 {
    public final long a;
    public final long b;
    public long c;

    public av(long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = j - 1;
    }

    public final void b() {
        long j = this.c;
        if (j < this.a || j > this.b) {
            bq2.h();
        }
    }

    @Override // k83
    public final boolean next() {
        long j = this.c + 1;
        this.c = j;
        return !(j > this.b);
    }
}
