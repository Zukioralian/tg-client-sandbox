package org.telegram.ui.Opexgram;
import java.io.EOFException;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class f7 implements xs1 {
    public final int a;
    public final sr4 d;
    public final cb0 e;
    public zs1 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final g7 b = new g7(0, null, "audio/mp4a-latm", true);
    public final sr4 c = new sr4(ConnectionsManager.RequestFlagListenAfterCancel);
    public int i = -1;
    public long h = -1;

    public f7(int i) {
        this.a = i;
        sr4 sr4Var = new sr4(10);
        this.d = sr4Var;
        byte[] bArr = sr4Var.a;
        this.e = new cb0(bArr, bArr.length);
    }

    public final int a(ys1 ys1Var) throws java.io.IOException {
        int i = 0;
        while (true) {
            sr4 sr4Var = this.d;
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
        if (this.h == -1) {
            this.h = i;
        }
        return i;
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
        this.f = zs1Var;
        this.b.g(zs1Var, new bo6(0, 1));
        zs1Var.endTracks();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0112  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        int i;
        int i2;
        g7 g7Var;
        boolean z;
        this.f.getClass();
        long length = ys1Var.getLength();
        int i3 = this.a;
        int i4 = i3 & 2;
        int i5 = 0;
        if (i4 != 0 || ((i3 & 1) != 0 && length != -1)) {
            cb0 cb0Var = this.e;
            sr4 sr4Var = this.d;
            if (!this.j) {
                this.i = -1;
                ys1Var.j();
                long j = 0;
                if (ys1Var.getPosition() == 0) {
                    a(ys1Var);
                }
                int i6 = 0;
                while (true) {
                    try {
                        if (!ys1Var.f(sr4Var.a, i5, 2, true)) {
                            break;
                        }
                        sr4Var.N(i5);
                        if (((sr4Var.H() & 65526) == 65520 ? 1 : i5) != 0) {
                            if (!ys1Var.f(sr4Var.a, i5, 4, true)) {
                                break;
                            }
                            cb0Var.l(14);
                            int f = cb0Var.f(13);
                            if (f <= 6) {
                                this.j = true;
                                throw wr4.a("Malformed ADTS stream", null);
                            }
                            j += f;
                            i6++;
                            if (i6 == 1000 || !ys1Var.l(f - 6, true)) {
                                break;
                            }
                            i5 = 0;
                        } else {
                            i6 = i5;
                            break;
                        }
                    } catch (EOFException unused) {
                    }
                }
                ys1Var.j();
                if (i6 > 0) {
                    this.i = (int) (j / i6);
                } else {
                    this.i = -1;
                }
                this.j = true;
            }
        }
        sr4 sr4Var2 = this.c;
        int read = ys1Var.read(sr4Var2.a, 0, ConnectionsManager.RequestFlagListenAfterCancel);
        boolean z2 = read == -1;
        boolean z3 = this.l;
        g7 g7Var2 = this.b;
        if (z3) {
            i = -1;
        } else {
            boolean z4 = (i3 & 1) != 0 && this.i > 0;
            i = -1;
            if (!z4 || g7Var2.s != -9223372036854775807L || z2) {
                if (z4) {
                    long j2 = g7Var2.s;
                    if (j2 != -9223372036854775807L) {
                        zs1 zs1Var = this.f;
                        boolean z5 = i4 != 0;
                        int i7 = this.i;
                        i2 = -1;
                        g7Var = g7Var2;
                        zs1Var.seekMap(new f01(length, this.h, (int) (((i7 << 3) * 1000000) / j2), i7, z5, true));
                        z = true;
                        this.l = true;
                        if (z2) {
                            return i2;
                        }
                        sr4Var2.N(0);
                        sr4Var2.M(read);
                        if (!this.k) {
                            g7Var.u = this.g;
                            this.k = z;
                        }
                        g7Var.a(sr4Var2);
                        return 0;
                    }
                }
                i2 = -1;
                g7Var = g7Var2;
                this.f.seekMap(new ks(-9223372036854775807L));
                z = true;
                this.l = true;
                if (z2) {
                }
            }
        }
        i2 = i;
        g7Var = g7Var2;
        z = true;
        if (z2) {
        }

        return 0;
}

    @Override // xs1
    public final void seek(long j, long j2) {
        this.k = false;
        this.b.c();
        this.g = j2;
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        int a = a(ys1Var);
        int i = a;
        int i2 = 0;
        int i3 = 0;
        do {
            sr4 sr4Var = this.d;
            ys1Var.a(0, 2, sr4Var.a);
            sr4Var.N(0);
            if ((sr4Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                ys1Var.a(0, 4, sr4Var.a);
                cb0 cb0Var = this.e;
                cb0Var.l(14);
                int f = cb0Var.f(13);
                if (f <= 6) {
                    i++;
                    ys1Var.j();
                    ys1Var.h(i);
                } else {
                    ys1Var.h(f - 6);
                    i3 += f;
                }
            } else {
                i++;
                ys1Var.j();
                ys1Var.h(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - a < 8192);
        return false;
    }

    @Override // xs1
    public final void release() {
    }
}
