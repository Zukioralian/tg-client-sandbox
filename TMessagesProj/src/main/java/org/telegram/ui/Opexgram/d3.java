package org.telegram.ui.Opexgram;
import java.util.List;

public final class d3 implements xs1 {
    public final c3 a = new c3(null, 0, "audio/ac4", (byte) 1);
    public final sr4 b = new sr4(16384);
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
        int read = ys1Var.read(sr4Var.a, 0, 16384);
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
        int i;
        sr4 sr4Var = new sr4(10);
        int i2 = 0;
        while (true) {
            ys1Var.a(0, 10, sr4Var.a);
            sr4Var.N(0);
            if (sr4Var.D() != 4801587) {
                break;
            }
            sr4Var.O(3);
            int z = sr4Var.z();
            i2 += z + 10;
            ys1Var.h(z);
        }
        ys1Var.j();
        ys1Var.h(i2);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            ys1Var.a(0, 7, sr4Var.a);
            sr4Var.N(0);
            int H = sr4Var.H();
            if (H == 44096 || H == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = sr4Var.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (H == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    return false;
                }
                ys1Var.h(i - 7);
            } else {
                ys1Var.j();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                ys1Var.h(i4);
                i3 = 0;
            }
        }
    }

    @Override // xs1
    public final void release() {
    }
}
