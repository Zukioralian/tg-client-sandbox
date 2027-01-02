package org.telegram.ui.Opexgram;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;

public final class vu6 {
    public final h93 b;
    public final av6 c;
    public final long d;
    public boolean e;
    public long h;
    public boolean j;
    public boolean m;
    public boolean n;
    public int f = 0;
    public long g = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public float k = 1.0f;
    public qu0 l = qu0.a;
    public long a = 50000;

    public vu6(Context context, h93 h93Var, long j) {
        this.b = h93Var;
        this.d = j;
        this.c = new av6(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x00b0, code lost:

        if (r27.b.shouldForceReleaseFrame(r11, r4) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00bf, code lost:

        if (r30 >= r34) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5, long j6, uu6 uu6Var) {
        long j7;
        int i;
        int i2;
        int i3;
        int i4;
        long j8;
        long j9;
        boolean z3 = false;
        long j10;
        long j11;
        long j12;
        float f;
        float f2;
        uu6Var.a = -9223372036854775807L;
        uu6Var.b = -9223372036854775807L;
        boolean z4 = this.e;
        if (z4 && this.g == -9223372036854775807L) {
            this.g = j2;
        }
        long j13 = (long) ((j - j2) / this.k);
        if (z4) {
            ((ac6) this.l).getClass();
            j13 -= et6.T(SystemClock.elapsedRealtime()) - j3;
        }
        uu6Var.a = j13;
        if (!z || z2) {
            if (this.m) {
                if (this.i == -9223372036854775807L || this.j) {
                    int i5 = this.f;
                    if (i5 != 0) {
                        if (i5 == 1) {
                            j7 = -9223372036854775807L;
                            i = 0;
                        } else if (i5 == 2) {
                            j7 = -9223372036854775807L;
                            i = 0;
                        } else {
                            if (i5 != 3) {
                                le6.d();
                                return 0;
                            }
                            ((ac6) this.l).getClass();
                            long T = et6.T(SystemClock.elapsedRealtime()) - this.h;
                            i = 0;
                            j7 = -9223372036854775807L;
                            if (this.e) {
                                long j14 = this.g;
                                if (j14 != -9223372036854775807L) {
                                    if (j14 != j2) {
                                    }
                                }
                            }
                            i2 = i;
                        }
                        i2 = 1;
                    } else {
                        j7 = -9223372036854775807L;
                        i = 0;
                        i2 = this.e ? 1 : 0;
                    }
                } else {
                    j7 = -9223372036854775807L;
                    i2 = 0;
                    i = 0;
                }
                if (i2 != 0) {
                    return i;
                }
                if (!this.e || j2 == this.g) {
                    return 5;
                }
                ((ac6) this.l).getClass();
                long nanoTime = System.nanoTime();
                av6 av6Var = this.c;
                long j15 = (uu6Var.a * 1000) + nanoTime;
                long j16 = av6Var.n;
                if (j != j16) {
                    i3 = 3;
                    i4 = 5;
                    av6Var.o = av6Var.l;
                    av6Var.p = av6Var.m;
                    av6Var.q = j16;
                    av6Var.j = av6Var.k;
                } else {
                    i3 = 3;
                    i4 = 5;
                }
                long j17 = av6Var.o;
                if (j17 != -1) {
                    if (j5 != j7) {
                        f = (j6 - j17) * j5;
                        f2 = av6Var.h;
                    } else {
                        f = (j - av6Var.q) * 1000;
                        f2 = av6Var.h;
                    }
                    long j18 = av6Var.p + ((long) (f / f2));
                    if (Math.abs(j15 - j18) <= 20000000) {
                        j15 = j18;
                    } else {
                        av6Var.b();
                    }
                }
                av6Var.l = j6;
                av6Var.m = j15;
                av6Var.n = j;
                xu6 xu6Var = av6Var.c;
                if (xu6Var != null) {
                    long j19 = xu6Var.c;
                    long j20 = av6Var.c.d;
                    if (j19 != j7 && j20 != j7) {
                        long j21 = (((j15 - j19) / j20) * j20) + j19;
                        if (j15 <= j21) {
                            j10 = j21 - j20;
                        } else {
                            j21 += j20;
                            j10 = j21;
                        }
                        long j22 = j21 - j15;
                        long j23 = j15 - j10;
                        long abs = Math.abs(j22 - j23);
                        if (abs < j20 / 2) {
                            j11 = j10;
                            long j24 = j20 / 4;
                            j8 = nanoTime;
                            if (abs < j24) {
                                j12 = av6Var.j;
                                if (j12 != 0) {
                                    av6Var.k = j12;
                                } else {
                                    if (j22 < j23) {
                                        j24 = -j24;
                                    }
                                    av6Var.k = j24;
                                }
                            } else {
                                j24 = 0;
                                av6Var.k = 0L;
                            }
                            j12 = j24;
                        } else {
                            j11 = j10;
                            j8 = nanoTime;
                            j12 = av6Var.j;
                            av6Var.k = j12;
                        }
                        if (j22 + j12 >= j23) {
                            j21 = j11;
                        }
                        j15 = j21 - ((j20 * 80) / 100);
                        uu6Var.b = j15;
                        j9 = (j15 - j8) / 1000;
                        uu6Var.a = j9;
                        z3 = this.i != j7 || this.j;
                        if (!this.b.shouldIgnoreFrame(j9, j2, j3, z2, z3)) {
                            return 4;
                        }
                        if (this.b.shouldDropFrame(uu6Var.a, j3, z2)) {
                            if (z3) {
                                return i3;
                            }
                            return 2;
                        }
                        if (uu6Var.a <= this.a) {
                            return 1;
                        }
                        return i4;
                    }
                }
                j8 = nanoTime;
                uu6Var.b = j15;
                j9 = (j15 - j8) / 1000;
                uu6Var.a = j9;
                if (this.i != j7) {
                }
                if (!this.b.shouldIgnoreFrame(j9, j2, j3, z2, z3)) {
                }
            } else {
                if (this.b.shouldIgnoreFrame(j13, j2, j3, z2, true)) {
                    return 4;
                }
                if (!this.e || uu6Var.a >= 30000) {
                    this.n = true;
                    return 5;
                }
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.f == 3 || (this.n && !this.m))) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        ((ac6) this.l).getClass();
        if (SystemClock.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long j;
        this.j = z;
        long j2 = this.d;
        if (j2 > 0) {
            ((ac6) this.l).getClass();
            j = SystemClock.elapsedRealtime() + j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
    }

    public final void d() {
        this.e = true;
        ((ac6) this.l).getClass();
        this.h = et6.T(SystemClock.elapsedRealtime());
        av6 av6Var = this.c;
        av6Var.d = true;
        av6Var.b();
        if (!av6Var.b) {
            DisplayManager displayManager = (DisplayManager) av6Var.a.getSystemService("display");
            xu6 xu6Var = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    xu6Var = Build.VERSION.SDK_INT >= 33 ? new zu6(choreographer, displayManager) : new yu6(choreographer, displayManager);
                } catch (RuntimeException e) {
                    ak7.g("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                }
            }
            av6Var.c = xu6Var;
            av6Var.b = true;
        }
        xu6 xu6Var2 = av6Var.c;
        if (xu6Var2 != null) {
            xu6Var2.a();
        }
        av6Var.c(false);
    }

    public final void e(int i) {
        if (i == 0) {
            this.f = 1;
        } else if (i == 1) {
            this.f = 0;
        } else {
            if (i != 2) {
                le6.d();
                return;
            }
            this.f = Math.min(this.f, 2);
        }
        this.c.b();
    }

    public final void f(Surface surface) {
        this.m = surface != null;
        this.n = false;
        av6 av6Var = this.c;
        if (av6Var.e != surface) {
            av6Var.a();
            av6Var.e = surface;
            av6Var.c(true);
        }
        this.f = Math.min(this.f, 1);
    }

    public final void g(float f) {
        wy8.g(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        av6 av6Var = this.c;
        av6Var.h = f;
        av6Var.c(false);
    }
}
