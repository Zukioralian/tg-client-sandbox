package org.telegram.ui.Opexgram;

public final class wn6 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(fm6 fm6Var, em6 em6Var) {
        if (this.c > 0) {
            fm6Var.sampleMetadata(this.d, this.e, this.f, this.g, em6Var);
            this.c = 0;
        }
    }

    public final void b(fm6 fm6Var, long j, int i, int i2, int i3, em6 em6Var) {
        wy8.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(fm6Var, em6Var);
            }
        }
    }

    public final void c(ys1 ys1Var) {
        try {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        ys1Var.a(0, 10, bArr);
        ys1Var.j();
        int sampleCount = 0;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                sampleCount = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (sampleCount == 0) {
            return;
        }
        this.b = true;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
