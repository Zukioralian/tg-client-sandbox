package org.telegram.ui.Opexgram;
import java.util.List;

public final class b3 implements xs1 {
    public final c3 a = new c3("audio/ac3");
    public final sr4 b = new sr4(2786);
    public boolean c;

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
        this.a.g(zs1Var, new bo6(0, 1));
        zs1Var.endTracks();
        zs1Var.seekMap(new ks(-9223372036854775807L));
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        sr4 sr4Var = this.b;
        int read = ys1Var.read(sr4Var.a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        sr4Var.N(0);
        sr4Var.M(read);
        boolean z = this.c;
        c3 c3Var = this.a;
        if (!z) {
            c3Var.o = 0L;
            this.c = true;
        }
        c3Var.a(sr4Var);
        return 0;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        int b;
        sr4 sr4Var = new sr4(10);
        int i = 0;
        while (true) {
            ys1Var.a(0, 10, sr4Var.a);
            sr4Var.N(0);
            if (sr4Var.D() != 4801587) {
                break;
            }
            sr4Var.O(3);
            int z = sr4Var.z();
            i += z + 10;
            ys1Var.h(z);
        }
        ys1Var.j();
        ys1Var.h(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            ys1Var.a(0, 6, sr4Var.a);
            sr4Var.N(0);
            if (sr4Var.H() != 2935) {
                ys1Var.j();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                ys1Var.h(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = sr4Var.a;
                if (bArr.length < 6) {
                    b = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    b = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) << 1;
                } else {
                    byte b2 = bArr[4];
                    b = p30.b((b2 & 192) >> 6, b2 & 63);
                }
                if (b == -1) {
                    return false;
                }
                ys1Var.h(b - 6);
            }
        }
    }

    @Override // xs1
    public final void release() {
    }
}
