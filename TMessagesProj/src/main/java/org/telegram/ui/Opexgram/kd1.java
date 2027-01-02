package org.telegram.ui.Opexgram;
import java.io.EOFException;

public final class kd1 implements z44 {
    public final y44 a;
    public final long b;
    public final long c;
    public final d96 d;
    public byte e;
    public long f;
    public long h;
    public long l;
    public long n;
    public long p;
    public long r;
    public long s;

    public kd1(d96 d96Var, long j, long j2, long j3, long j4, boolean z) {
        wy8.g(j >= 0 && j2 > j);
        this.d = d96Var;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = (byte) 4;
        } else {
            this.e = (byte) 0;
        }
        this.a = new y44();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    @Override // z44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(ys1 ys1Var) {
        try {
        long j;
        long j2;
        long j3;
        long j4;
        byte b = this.e;
        long j5 = this.c;
        y44 y44Var = this.a;
        if (b == 0) {
            j = 0;
            long position = ys1Var.getPosition();
            this.h = position;
            this.e = (byte) 1;
            long j6 = j5 - 65307;
            if (j6 > position) {
                return j6;
            }
        } else if (b != 1) {
            if (b == 2) {
                if (this.n == this.p) {
                    j4 = -1;
                } else {
                    long position2 = ys1Var.getPosition();
                    if (y44Var.b(ys1Var, this.p)) {
                        y44Var.a(ys1Var, false);
                        ys1Var.j();
                        long j7 = this.l;
                        long j8 = y44Var.b;
                        long j9 = j7 - j8;
                        j3 = 2;
                        int i = y44Var.d + y44Var.e;
                        if (0 > j9 || j9 >= 72000) {
                            if (j9 < 0) {
                                this.p = position2;
                                this.s = j8;
                            } else {
                                this.n = ys1Var.getPosition() + i;
                                this.r = y44Var.b;
                            }
                            long j10 = this.p;
                            long j11 = this.n;
                            if (j10 - j11 < 100000) {
                                this.p = j11;
                                j4 = j11;
                            } else {
                                long position3 = ys1Var.getPosition() - (i * (j9 <= 0 ? 2L : 1L));
                                long j12 = this.p;
                                long j13 = this.n;
                                j4 = et6.j((((j12 - j13) * j9) / (this.s - this.r)) + position3, j13, j12 - 1);
                            }
                        } else {
                            j4 = -1;
                        }
                        if (j4 == -1) {
                            return j4;
                        }
                        this.e = (byte) 3;
                    } else {
                        j4 = this.n;
                        if (j4 == position2) {
                            cn1.f("No ogg page can be found.");
                            return 0L;
                        }
                    }
                }
                j3 = 2;
                if (j4 == -1) {
                }
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    le6.d();
                    return 0L;
                }
                j3 = 2;
            }
            while (true) {
                y44Var.b(ys1Var, -1L);
                y44Var.a(ys1Var, false);
                if (y44Var.b > this.l) {
                    ys1Var.j();
                    this.e = (byte) 4;
                    return -(this.r + j3);
                }
                ys1Var.k(y44Var.d + y44Var.e);
                this.n = ys1Var.getPosition();
                this.r = y44Var.b;
            }
        } else {
            j = 0;
        }
        y44Var.a = (short) 0;
        y44Var.b = j;
        y44Var.c = (short) 0;
        y44Var.d = 0;
        y44Var.e = 0;
        if (!y44Var.b(ys1Var, -1L)) {
            throw new EOFException();
        }
        y44Var.a(ys1Var, false);
        ys1Var.k(y44Var.d + y44Var.e);
        while (true) {
            j2 = y44Var.b;
            if ((y44Var.a & 4) == 4 || !y44Var.b(ys1Var, -1L) || ys1Var.getPosition() >= j5 || !y44Var.a(ys1Var, true)) {
                break;
            }
            try {
                ys1Var.k(y44Var.d + y44Var.e);
            } catch (EOFException unused) {
            }
        }
        this.f = j2;
        this.e = (byte) 4;
        return this.h;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // z44
    public final lm5 f() {
        if (this.f != 0) {
            return new jd1(this);
        }
        return null;
    }

    @Override // z44
    public final void k(long j) {
        this.l = et6.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.n = this.b;
        this.p = this.c;
        this.r = 0L;
        this.s = this.f;
    }
}
