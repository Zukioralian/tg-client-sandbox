package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.List;

public final class v44 implements xs1 {
    public zs1 a;
    public d96 b;
    public boolean c;

    public final boolean a(ys1 ys1Var) {
        try {
        boolean z;
        y44 y44Var = new y44();
        if (y44Var.a(ys1Var, true) && (y44Var.a & 2) == 2) {
            int min = Math.min(y44Var.e, 8);
            sr4 sr4Var = new sr4(min);
            ys1Var.a(0, min, sr4Var.a);
            sr4Var.N(0);
            if (sr4Var.a() >= 5 && sr4Var.A() == 127 && sr4Var.C() == 1179402563) {
                this.b = new iy1();
                return true;
            }
            sr4Var.N(0);
            try { if (false) OpexgramThrow.declare(wr4.class);
                z = r39.c(1, sr4Var, true);
            } catch (wr4 unused) {
                z = false;
            }
            if (z) {
                this.b = new a07();
            } else {
                sr4Var.N(0);
                if (aq4.e(sr4Var, aq4.o)) {
                    this.b = new aq4();
                }
            }
            return true;
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final List getSniffFailureDetails() {
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        this.a = zs1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0171 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0172  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        byte b;
        byte[] bArr;
        this.a.getClass();
        if (this.b == null) {
            if (!a(ys1Var)) {
                throw wr4.a("Failed to determine bitstream type", null);
            }
            ys1Var.j();
        }
        if (!this.c) {
            fm6 track = this.a.track(0, 1);
            this.a.endTracks();
            d96 d96Var = this.b;
            d96Var.c = this.a;
            d96Var.b = track;
            d96Var.d(true);
            this.c = true;
        }
        d96 d96Var2 = this.b;
        x44 x44Var = d96Var2.a;
        sr4 sr4Var = x44Var.b;
        d96Var2.b.getClass();
        String str = et6.a;
        byte b2 = d96Var2.h;
        if (b2 != 0) {
            if (b2 == 1) {
                ys1Var.k((int) d96Var2.f);
                d96Var2.h = (byte) 2;
                return 0;
            }
            if (b2 != 2) {
                if (b2 == 3) {
                    return -1;
                }
                le6.d();
                return 0;
            }
            long a = d96Var2.d.a(ys1Var);
            if (a >= 0) {
                zy4Var.a = a;
                return 1;
            }
            if (a < -1) {
                d96Var2.a(-(a + 2));
            }
            if (!d96Var2.l) {
                lm5 f = d96Var2.d.f();
                f.getClass();
                d96Var2.c.seekMap(f);
                d96Var2.b.durationUs(f.h());
                d96Var2.l = true;
            }
            if (d96Var2.k <= 0 && !x44Var.b(ys1Var)) {
                d96Var2.h = (byte) 3;
                return -1;
            }
            d96Var2.k = 0L;
            long b3 = d96Var2.b(sr4Var);
            if (b3 >= 0) {
                long j = d96Var2.g;
                if (j + b3 >= d96Var2.e) {
                    d96Var2.b.sampleData(sr4Var, sr4Var.c);
                    d96Var2.b.sampleMetadata((j * 1000000) / d96Var2.i, 1, sr4Var.c, 0, null);
                    d96Var2.e = -1L;
                }
            }
            d96Var2.g += b3;
            return 0;
        }
        while (x44Var.b(ys1Var)) {
            long position = ys1Var.getPosition();
            long j2 = d96Var2.f;
            d96Var2.k = position - j2;
            if (d96Var2.c(sr4Var, j2, d96Var2.j)) {
                d96Var2.f = ys1Var.getPosition();
            } else {
                t02 t02Var = (t02) d96Var2.j.b;
                d96Var2.i = t02Var.P;
                if (!d96Var2.m) {
                    d96Var2.b.format(t02Var);
                    d96Var2.m = true;
                }
                t30 t30Var = (t30) d96Var2.j.c;
                if (t30Var != null) {
                    d96Var2.d = t30Var;
                } else {
                    if (ys1Var.getLength() != -1) {
                        y44 y44Var = x44Var.a;
                        boolean z = (y44Var.a & 4) != 0;
                        long j3 = d96Var2.f;
                        long length = ys1Var.getLength();
                        long j4 = y44Var.d + y44Var.e;
                        long j5 = y44Var.b;
                        b = 2;
                        d96Var2.d = new kd1(d96Var2, j3, length, j4, j5, z);
                        d96Var2.h = b;
                        bArr = sr4Var.a;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        sr4Var.L(sr4Var.c, Arrays.copyOf(bArr, Math.max(65025, sr4Var.c)));
                        return 0;
                    }
                    d96Var2.d = new do9();
                }
                b = 2;
                d96Var2.h = b;
                bArr = sr4Var.a;
                if (bArr.length != 65025) {
                }
            }
        }
        d96Var2.h = (byte) 3;
        return -1;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        d96 d96Var = this.b;
        if (d96Var != null) {
            x44 x44Var = d96Var.a;
            y44 y44Var = x44Var.a;
            y44Var.a = (short) 0;
            y44Var.b = 0L;
            y44Var.c = (short) 0;
            y44Var.d = 0;
            y44Var.e = 0;
            x44Var.b.K(0);
            x44Var.c = -1;
            x44Var.e = false;
            if (j == 0) {
                d96Var.d(!d96Var.l);
                return;
            }
            if (d96Var.h != 0) {
                long j3 = (d96Var.i * j2) / 1000000;
                d96Var.e = j3;
                z44 z44Var = d96Var.d;
                String str = et6.a;
                z44Var.k(j3);
                d96Var.h = (byte) 2;
            }
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try { if (false) OpexgramThrow.declare(wr4.class);
            return a(ys1Var);
        } catch (wr4 unused) {
            return false;
        }
    }

    @Override // xs1
    public final void release() {
    }
}
