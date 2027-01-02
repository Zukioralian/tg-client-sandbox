package org.telegram.ui.Opexgram;

public final class fy1 {
    public final mw a;
    public final qw b;
    public nw c;
    public final int d;

    public fy1(ow owVar, qw qwVar, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = qwVar;
        this.d = i;
        this.a = new mw(owVar, j, j2, j3, j4, j5);
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static int c(ys1 ys1Var, long j, zy4 zy4Var) {
        if (j == ys1Var.getPosition()) {
            return 0;
        }
        zy4Var.a = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:

        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(ys1 ys1Var, zy4 zy4Var) {
        try {
        while (true) {
            nw nwVar = this.c;
            nwVar.getClass();
            long j = nwVar.f;
            long j2 = nwVar.g;
            long j3 = nwVar.h;
            long j4 = j2 - j;
            long j5 = this.d;
            qw qwVar = this.b;
            if (j4 <= j5) {
                this.c = null;
                qwVar.n();
                return c(ys1Var, j, zy4Var);
            }
            long position = j3 - ys1Var.getPosition();
            if (position < 0 || position > 262144) {
                break;
            }
            ys1Var.k((int) position);
            ys1Var.j();
            pw a = qwVar.a(ys1Var, nwVar.b);
            int i = a.a;
            long j6 = a.b;
            long j7 = a.c;
            if (i == -3) {
                this.c = null;
                qwVar.n();
                return c(ys1Var, j3, zy4Var);
            }
            if (i == -2) {
                nwVar.d = j6;
                nwVar.f = j7;
                nwVar.h = nw.a(nwVar.b, j6, nwVar.e, j7, nwVar.g, nwVar.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        le6.f("Invalid case");
                        return 0;
                    }
                    long position2 = j7 - ys1Var.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        ys1Var.k((int) position2);
                    }
                    this.c = null;
                    qwVar.n();
                    return c(ys1Var, j7, zy4Var);
                }
                nwVar.e = j6;
                nwVar.g = j7;
                nwVar.h = nw.a(nwVar.b, nwVar.d, j6, nwVar.f, j7, nwVar.c);
            }
        }


        return 0;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void d(long j) {
        nw nwVar = this.c;
        if (nwVar == null || nwVar.a != j) {
            mw mwVar = this.a;
            this.c = new nw(j, mwVar.a.c(j), mwVar.c, mwVar.d, mwVar.e, mwVar.f);
        }
    }
}
