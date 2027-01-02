package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import java.util.List;
import org.scilab.forge.jlatexmath.FontInfo;

public final class k55 implements xs1 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public fy1 i;
    public zs1 j;
    public boolean k;
    public final qg6 a = new qg6(0);
    public final sr4 c = new sr4(4096);
    public final SparseArray b = new SparseArray();
    public final i55 d = new i55((byte) 0);

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            ((j55) sparseArray.valueAt(i)).a.e();
            i++;
        }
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
        this.j = zs1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        int i;
        long j;
        int i2;
        boolean r4;
        int i3;
        long j2;
        in1 in1Var;
        long j3;
        long j4;
        i55 i55Var = this.d;
        qg6 qg6Var = i55Var.b;
        this.j.getClass();
        long length = ys1Var.getLength();
        int i4 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i4 != 0 && !i55Var.d) {
            sr4 sr4Var = i55Var.c;
            if (!i55Var.f) {
                long length2 = ys1Var.getLength();
                int min = (int) Math.min(20000L, length2);
                long j5 = length2 - min;
                if (ys1Var.getPosition() != j5) {
                    zy4Var.a = j5;
                    return 1;
                }
                sr4Var.K(min);
                ys1Var.j();
                ys1Var.a(0, min, sr4Var.a);
                int i5 = sr4Var.b;
                int i6 = sr4Var.c - 4;
                while (true) {
                    if (i6 < i5) {
                        j4 = -9223372036854775807L;
                        break;
                    }
                    if (i55.b(i6, sr4Var.a) == 442) {
                        sr4Var.N(i6 + 4);
                        long c = i55.c(sr4Var);
                        if (c != -9223372036854775807L) {
                            j4 = c;
                            break;
                        }
                    }
                    i6--;
                }
                i55Var.h = j4;
                i55Var.f = true;
                return 0;
            }
            if (i55Var.h == -9223372036854775807L) {
                i55Var.a(ys1Var);
                return 0;
            }
            if (i55Var.e) {
                long j6 = i55Var.g;
                if (j6 == -9223372036854775807L) {
                    i55Var.a(ys1Var);
                    return 0;
                }
                i55Var.i = qg6Var.c(i55Var.h) - qg6Var.b(j6);
                i55Var.a(ys1Var);
                return 0;
            }
            int min2 = (int) Math.min(20000L, ys1Var.getLength());
            if (ys1Var.getPosition() != 0) {
                zy4Var.a = 0L;
                return 1;
            }
            sr4Var.K(min2);
            ys1Var.j();
            ys1Var.a(0, min2, sr4Var.a);
            int i7 = sr4Var.b;
            int i8 = sr4Var.c;
            while (true) {
                if (i7 >= i8 - 3) {
                    j3 = -9223372036854775807L;
                    break;
                }
                if (i55.b(i7, sr4Var.a) == 442) {
                    sr4Var.N(i7 + 4);
                    long c2 = i55.c(sr4Var);
                    if (c2 != -9223372036854775807L) {
                        j3 = c2;
                        break;
                    }
                }
                i7++;
            }
            i55Var.g = j3;
            i55Var.e = true;
            return 0;
        }
        if (this.k) {
            i = i4;
            j = 0;
            i2 = 4;
            r4 = true;
            i3 = 0;
        } else {
            this.k = true;
            long j7 = i55Var.i;
            if (j7 != -9223372036854775807L) {
                j = 0;
                i2 = 4;
                i = i4;
                i3 = 0;
                r4 = true;
                fy1 fy1Var = new fy1(new do9(), new pr1(qg6Var), j7, 1 + j7, 0L, length, 188L, 1000);
                this.i = fy1Var;
                this.j.seekMap(fy1Var.a);
            } else {
                i = i4;
                j = 0;
                i2 = 4;
                r4 = true;
                i3 = 0;
                this.j.seekMap(new ks(j7));
            }
        }
        fy1 fy1Var2 = this.i;
        if (fy1Var2 != null && fy1Var2.c != null) {
            return fy1Var2.a(ys1Var, zy4Var);
        }
        ys1Var.j();
        long g = i != 0 ? length - ys1Var.g() : -1L;
        if (g != -1 && g < 4) {
            a();
            return -1;
        }
        sr4 sr4Var2 = this.c;
        if (!ys1Var.f(sr4Var2.a, i3, i2, r4)) {
            a();
            return -1;
        }
        sr4Var2.N(i3);
        int m = sr4Var2.m();
        if (m == 441) {
            a();
            return -1;
        }
        if (m == 442) {
            ys1Var.a(i3, 10, sr4Var2.a);
            sr4Var2.N(9);
            ys1Var.k((sr4Var2.A() & 7) + 14);
            return i3;
        }
        if (m == 443) {
            ys1Var.a(i3, 2, sr4Var2.a);
            sr4Var2.N(i3);
            ys1Var.k(sr4Var2.H() + 6);
            return i3;
        }
        if (((m & (-256)) >> 8) != 1) {
            ys1Var.k(1);
            return i3;
        }
        int i9 = m & 255;
        SparseArray sparseArray = this.b;
        j55 j55Var = (j55) sparseArray.get(i9);
        if (!this.e) {
            if (j55Var == null) {
                if (i9 == 189) {
                    in1Var = new c3("video/mp2p");
                    this.f = r4;
                    this.h = ys1Var.getPosition();
                } else if ((m & 224) == 192) {
                    in1Var = new ix3(null, i3, "video/mp2p");
                    this.f = r4;
                    this.h = ys1Var.getPosition();
                } else if ((m & 240) == 224) {
                    in1Var = new hd2(null, "video/mp2p");
                    this.g = r4;
                    this.h = ys1Var.getPosition();
                } else {
                    in1Var = null;
                }
                if (in1Var != null) {
                    in1Var.g(this.j, new bo6(i9, FontInfo.NUMBER_OF_CHAR_CODES));
                    j55Var = new j55(in1Var, this.a);
                    sparseArray.put(i9, j55Var);
                }
            }
            if (ys1Var.getPosition() > ((this.f && this.g) ? this.h + 8192 : 1048576L)) {
                this.e = r4;
                this.j.endTracks();
            }
        }
        ys1Var.a(i3, 2, sr4Var2.a);
        sr4Var2.N(i3);
        int H = sr4Var2.H() + 6;
        if (j55Var == null) {
            ys1Var.k(H);
            return i3;
        }
        sr4Var2.K(H);
        ys1Var.readFully(sr4Var2.a, i3, H);
        sr4Var2.N(6);
        in1 in1Var2 = j55Var.a;
        cb0 cb0Var = j55Var.c;
        sr4Var2.k(i3, 3, cb0Var.b);
        cb0Var.l(i3);
        cb0Var.n(8);
        j55Var.d = cb0Var.e();
        j55Var.e = cb0Var.e();
        cb0Var.n(6);
        sr4Var2.k(i3, cb0Var.f(8), cb0Var.b);
        cb0Var.l(i3);
        qg6 qg6Var2 = j55Var.b;
        if (j55Var.d) {
            cb0Var.n(4);
            long f = ((long) cb0Var.f(3)) << 30;
            cb0Var.n(1);
            f |= cb0Var.f(15) << 15;
            cb0Var.n(1);
            f |= cb0Var.f(15);
            cb0Var.n(1);
            if (!j55Var.f && j55Var.e) {
                cb0Var.n(4);
                long dts = ((long) cb0Var.f(3)) << 30;
                cb0Var.n(1);
                dts |= cb0Var.f(15) << 15;
                cb0Var.n(1);
                dts |= cb0Var.f(15);
                cb0Var.n(1);
                qg6Var2.b(dts);
                j55Var.f = r4;
            }
            j2 = qg6Var2.b(f);
        } else {
            j2 = j;
        }
        in1Var2.f(4, j2);
        in1Var2.a(sr4Var2);
        in1Var2.d();
        sr4Var2.M(sr4Var2.a.length);
        return i3;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        qg6 qg6Var = this.a;
        boolean z = qg6Var.e() == -9223372036854775807L;
        if (!z) {
            long d = qg6Var.d();
            z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
        }
        if (z) {
            qg6Var.g(j2);
        }
        fy1 fy1Var = this.i;
        if (fy1Var != null) {
            fy1Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            j55 j55Var = (j55) sparseArray.valueAt(i);
            j55Var.f = false;
            j55Var.a.c();
            i++;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        byte[] bArr = new byte[14];
        ys1Var.a(0, 14, bArr);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        ys1Var.h(bArr[13] & 7);
        ys1Var.a(0, 3, bArr);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
    }
}
