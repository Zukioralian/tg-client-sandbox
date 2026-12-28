package org.telegram.ui.Opexgram;
import android.os.SystemClock;

public final class t30<E extends Exception> implements z44 {
    public t30() {
        super();
    }
    public long a;
    public long b;
    public Object c;
    public Object d;

    public t30(long j, int i) {
        wy8.p(((tc) this.c) == null);
        this.a = j;
        this.b = j + i;
    }

    @Override // z44
    public final long a(ys1 ys1Var) {
        long j = this.b;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.b = -1L;
        return j2;
    }

    @SuppressWarnings("unchecked")
    public final void b(E exc) throws E {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L) {
            ((np) ((eb1) this.d).t).getClass();
            synchronized (lp.s) {
                z = lp.u > 0;
            }
            if (!z) {
                this.a = 200 + elapsedRealtime;
            }
        }
        long j = this.a;
        if (j == -9223372036854775807L || elapsedRealtime < j) {
            this.b = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        E exc3 = (E) this.c;
        this.c = null;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
        throw exc3;
    }

    @Override // z44
    public final lm5 f() {
        wy8.p(this.a != -1);
        return new ks((jy1) this.c, this.a, (byte) 1);
    }

    @Override // z44
    public final void k(long j) {
        long[] jArr = (long[]) ((pr1) this.d).b;
        this.b = jArr[et6.f(jArr, j, true)];
    }

    public t30(eb1 eb1Var) {
        this.d = eb1Var;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }

    public t30(String str, byte[] bArr, long j, long j2) {
        this.c = str;
        this.d = bArr;
        this.a = j;
        this.b = j2;
    }
}
