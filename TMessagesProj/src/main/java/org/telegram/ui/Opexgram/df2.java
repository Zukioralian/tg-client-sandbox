package org.telegram.ui.Opexgram;
import java.util.List;

public final class df2 extends av {
    public final List d;
    public final long e;

    public df2(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // k83
    public final long a() {
        b();
        return this.e + ((qf2) this.d.get((int) this.c)).e;
    }

    @Override // k83
    public final long c() {
        b();
        qf2 qf2Var = (qf2) this.d.get((int) this.c);
        return this.e + qf2Var.e + qf2Var.c;
    }
}
