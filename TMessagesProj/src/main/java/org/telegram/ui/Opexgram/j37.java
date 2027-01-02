package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

public final class j37 implements xs1 {
    public zs1 a;
    public fm6 b;
    public byte c;
    public long d;
    public h37 e;
    public int f;
    public long g;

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
        this.b = zs1Var.track(0, 1);
        zs1Var.endTracks();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0234  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        int F;
        int i3;
        this.b.getClass();
        String str = et6.a;
        byte b = this.c;
        if (b == 0) {
            wy8.p(ys1Var.getPosition() == 0);
            int i4 = this.f;
            if (i4 != -1) {
                ys1Var.k(i4);
                this.c = (byte) 4;
                return 0;
            }
            if (!wm7.a(ys1Var)) {
                throw wr4.a("Unsupported or unrecognized wav file type.", null);
            }
            ys1Var.k((int) (ys1Var.g() - ys1Var.getPosition()));
            this.c = (byte) 1;
            return 0;
        }
        long j = -1;
        if (b == 1) {
            sr4 sr4Var = new sr4(8);
            l37 a = l37.a(ys1Var, sr4Var);
            if (a.a != 1685272116) {
                ys1Var.j();
            } else {
                ys1Var.h(8);
                sr4Var.N(0);
                ys1Var.a(0, 8, sr4Var.a);
                j = sr4Var.p();
                ys1Var.k(((int) a.b) + 8);
            }
            this.d = j;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 3) {
                if (b != 4) {
                    le6.d();
                    return 0;
                }
                wy8.p(this.g != -1);
                long position = this.g - ys1Var.getPosition();
                h37 h37Var = this.e;
                h37Var.getClass();
                return h37Var.b(ys1Var, position) ? -1 : 0;
            }
            ys1Var.j();
            l37 b2 = wm7.b(1684108385, ys1Var, new sr4(8));
            ys1Var.k(8);
            Pair create = Pair.create(Long.valueOf(ys1Var.getPosition()), Long.valueOf(b2.b));
            this.f = ((Long) create.first).intValue();
            long longValue = ((Long) create.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && longValue == 4294967295L) {
                longValue = j2;
            }
            this.g = this.f + longValue;
            long length = ys1Var.getLength();
            if (length != -1 && this.g > length) {
                ak7.f("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            h37 h37Var2 = this.e;
            h37Var2.getClass();
            h37Var2.c(this.f, this.g);
            this.c = (byte) 4;
            return 0;
        }
        sr4 sr4Var2 = new sr4(16);
        long j3 = wm7.b(1718449184, ys1Var, sr4Var2).b;
        wy8.p(j3 >= 16);
        ys1Var.a(0, 16, sr4Var2.a);
        sr4Var2.N(0);
        int t = sr4Var2.t();
        int t2 = sr4Var2.t();
        int s = sr4Var2.s();
        sr4Var2.s();
        int t3 = sr4Var2.t();
        int t4 = sr4Var2.t();
        int i5 = ((int) j3) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            ys1Var.a(0, i5, bArr);
            if (t == 65534 && i5 == 24) {
                sr4 sr4Var3 = new sr4(bArr);
                sr4Var3.t();
                int t5 = sr4Var3.t();
                if (t5 != 0 && t5 != t4) {
                    throw wr4.d("validBits ( " + t5 + ")  != bitsPerSample( " + t4 + ") are not supported");
                }
                int s2 = sr4Var3.s();
                if ((s2 >> 18) != 0 || (s2 != 0 && Integer.bitCount(s2) != t2)) {
                    throw wr4.d("Channel mask " + s2 + " is invalid or does not match channel count " + t2);
                }
                int t6 = sr4Var3.t();
                byte[] bArr3 = new byte[14];
                sr4Var3.k(0, 14, bArr3);
                if (!Arrays.equals(bArr3, wm7.a) && !Arrays.equals(bArr3, wm7.b)) {
                    throw wr4.d("invalid wav format extension guid");
                }
                i2 = s2;
                bArr2 = bArr;
                i = t6;
                ys1Var.k((int) (ys1Var.g() - ys1Var.getPosition()));
                k37 k37Var = new k37(i, t2, s, t3, t4, i2, bArr2);
                if (i != 17) {
                    this.e = new g37(this.a, this.b, k37Var);
                } else if (i == 6) {
                    this.e = new i37(this.a, this.b, k37Var, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.e = new i37(this.a, this.b, k37Var, "audio/g711-mlaw", -1);
                } else {
                    if (i != 1) {
                        if (i == 3) {
                            F = et6.C(t4, ByteOrder.LITTLE_ENDIAN);
                            i3 = F;
                            if (i3 == 0) {
                            }
                        } else if (i != 65534) {
                            i3 = 0;
                            if (i3 == 0) {
                                throw wr4.d("Unsupported WAV format type: " + i);
                            }
                            this.e = new i37(this.a, this.b, k37Var, "audio/raw", i3);
                        }
                    }
                    F = et6.F(t4, ByteOrder.LITTLE_ENDIAN);
                    i3 = F;
                    if (i3 == 0) {
                    }
                }
                this.c = (byte) 3;
                return 0;
            }
        } else {
            bArr = et6.b;
        }
        i = t;
        i2 = 0;
        bArr2 = bArr;
        ys1Var.k((int) (ys1Var.g() - ys1Var.getPosition()));
        k37 k37Var2 = new k37(i, t2, s, t3, t4, i2, bArr2);
        if (i != 17) {
        }
        this.c = (byte) 3;
        return 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        this.c = j == 0 ? (byte) 0 : (byte) 4;
        h37 h37Var = this.e;
        if (h37Var != null) {
            h37Var.a(j2);
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        return wm7.a(ys1Var);
    }

    @Override // xs1
    public final void release() {
    }
}
