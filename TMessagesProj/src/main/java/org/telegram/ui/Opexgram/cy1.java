package org.telegram.ui.Opexgram;

public final class cy1 {
    public boolean c;
    public int e;
    public long h;
    public final ay1 i;
    public by1 a = new by1();
    public by1 b = new by1();
    public long d = -9223372036854775807L;
    public float f = -1.0f;
    public float g = -1.0f;

    public cy1(ay1 ay1Var) {
        this.i = ay1Var;
    }

    public final long a() {
        if (!this.a.a()) {
            return -9223372036854775807L;
        }
        by1 by1Var = this.a;
        long j = by1Var.e;
        if (j == 0) {
            return 0L;
        }
        return by1Var.f / j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:

        if ((r5 == 0 ? false : r0.g[(int) ((r5 - 1) % 15)]) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j) {
        if (j == this.d) {
            return;
        }
        this.h++;
        this.a.b(j);
        if (this.a.a()) {
            this.c = false;
        } else if (this.d != -9223372036854775807L) {
            if (this.c) {
                by1 by1Var = this.b;
                long j2 = by1Var.d;
            }
            this.b.c();
            this.b.b(this.d);
            this.c = true;
            this.b.b(j);
        }
        if (this.c && this.b.a()) {
            by1 by1Var2 = this.a;
            this.a = this.b;
            this.b = by1Var2;
            this.c = false;
        }
        this.d = j;
        this.e = this.a.a() ? 0 : this.e + 1;
        c();
    }

    public final void c() {
        float f;
        boolean a = this.a.a();
        if (a) {
            long frameCount = this.a.e;
            f = (float) (1.0E9d / (frameCount != 0 ? this.a.f / frameCount : 0L));
        } else {
            f = this.f;
        }
        float f2 = this.g;
        if (f != f2) {
            if (f != -1.0f) {
                if (f2 != -1.0f) {
                    if (Math.abs(f - f2) < ((!a || this.a.f < 5000000000L) ? 1.0f : 0.1f)) {
                        return;
                    }
                }
            } else if (this.e < 30) {
                return;
            }
            this.g = f;
            this.i.d(f);
        }
    }
}
