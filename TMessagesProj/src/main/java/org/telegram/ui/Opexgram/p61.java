package org.telegram.ui.Opexgram;
import java.util.List;

public final class p61 {
    public final sj2 a;
    public final long b;
    public final long c;
    public final long d;

    public p61(long j, long j2, List list) {
        this.a = sj2.q(list);
        this.b = j;
        this.c = j2;
        long j3 = -9223372036854775807L;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L) {
            j3 = j + j2;
        }
        this.d = j3;
    }
}
