package org.telegram.ui.Opexgram;

public abstract class d96 {
    public fm6 b;
    public zs1 c;
    public z44 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final x44 a = new x44();
    public by5 j = new by5((byte) 1, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(sr4 sr4Var) {
        byte[] bArr = sr4Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            sr4Var.O(4);
            sr4Var.I();
        }
        int b = ln8.b(sr4Var, i);
        sr4Var.N(0);
        return b;
    }

    public abstract boolean c(sr4 sr4Var, long j, by5 by5Var);

    public void d(boolean z) {
        if (z) {
            this.j = new by5((byte) 1, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
