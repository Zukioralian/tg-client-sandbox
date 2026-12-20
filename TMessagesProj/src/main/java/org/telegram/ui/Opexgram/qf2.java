package org.telegram.ui.Opexgram;

public abstract class qf2 implements Comparable {
    public final String a;
    public final pf2 b;
    public final long c;
    public final int d;
    public final long e;
    public final bl1 f;
    public final String h;
    public final String l;
    public final long n;
    public final long p;
    public final boolean r;

    public qf2(String str, pf2 pf2Var, long j, int i, long j2, bl1 bl1Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = pf2Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = bl1Var;
        this.h = str2;
        this.l = str3;
        this.n = j3;
        this.p = j4;
        this.r = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j = this.e;
        if (j > longValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
