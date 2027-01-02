package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

public final class nd2 implements in1 {
    public final zm5 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public fm6 j;
    public md2 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final gy3 d = new gy3(7);
    public final gy3 e = new gy3(8);
    public final gy3 f = new gy3(6);
    public long m = -9223372036854775807L;
    public final sr4 o = new sr4();

    public nd2(zm5 zm5Var, boolean z, boolean z2) {
        this.a = zm5Var;
        this.b = z;
        this.c = z2;
    }

    @Override // in1
    public final void a(sr4 sr4Var) {
        int i;
        this.j.getClass();
        String str = et6.a;
        int i2 = sr4Var.b;
        int i3 = sr4Var.c;
        byte[] bArr = sr4Var.a;
        this.g += sr4Var.a();
        this.j.sampleData(sr4Var, sr4Var.a());
        while (true) {
            int b = ok7.b(bArr, i2, i3, this.h);
            if (b == i3) {
                this.h(i2, i3, bArr);
                return;
            }
            int i4 = bArr[b + 3] & 31;
            if (b <= 0 || bArr[b - 1] != 0) {
                i = 3;
            } else {
                b--;
                i = 4;
            }
            int i5 = b - i2;
            if (i5 > 0) {
                this.h(i2, b, bArr);
            }
            int i6 = i3 - b;
            long j = this.g - i6;
            nd2 nd2Var = this;
            nd2Var.b(j, i6, i5 < 0 ? -i5 : 0, this.m);
            nd2Var.i(i4, j, nd2Var.m);
            i2 = b + i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01b4, code lost:

        if (r3.j == r4.j) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01be, code lost:

        if (r8 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01d0, code lost:

        if (r3.n == r4.n) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01e1, code lost:

        if (r3.p == r4.p) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ef, code lost:

        if (r3.l == r4.l) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024b, code lost:

        if (r3 != 1) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j, int i, int i2, long j2) {
        int i3 = 0;
        boolean z = false;
        gy3 gy3Var;
        md2 md2Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        int i5;
        gf gfVar = this.a.d;
        if (!this.l || this.k.c) {
            gy3 gy3Var2 = this.d;
            gy3Var2.b(i2);
            gy3 gy3Var3 = this.e;
            gy3Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = gy3Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    py3 k = ok7.k(3, gy3Var2.e, gy3Var2.d);
                    gfVar.k(k.s);
                    this.k.d.append(k.d, k);
                    gy3Var2.c();
                } else if (gy3Var3.c) {
                    j33 j33Var = new j33(gy3Var3.d, 4, gy3Var3.e);
                    int f = j33Var.f();
                    int f2 = j33Var.f();
                    j33Var.j();
                    this.k.e.append(f, new oy3(f, f2, j33Var.d()));
                    gy3Var3.c();
                }
            } else if (z8 && gy3Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(gy3Var2.d, gy3Var2.e));
                arrayList.add(Arrays.copyOf(gy3Var3.d, gy3Var3.e));
                py3 k2 = ok7.k(3, gy3Var2.e, gy3Var2.d);
                int i6 = k2.s;
                j33 j33Var2 = new j33(gy3Var3.d, 4, gy3Var3.e);
                int f3 = j33Var2.f();
                int f4 = j33Var2.f();
                j33Var2.j();
                i3 = 2;
                oy3 oy3Var = new oy3(f3, f4, j33Var2.d());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = dv0.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                fm6 fm6Var = this.j;
                s02 s02Var = new s02();
                s02Var.a = this.i;
                s02Var.r = ev3.n("video/mp2t");
                s02Var.s = ev3.n("video/avc");
                s02Var.k = format;
                s02Var.z = k2.e;
                s02Var.A = k2.f;
                s02Var.K = new xv0(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                s02Var.H = k2.g;
                s02Var.v = arrayList;
                s02Var.u = i6;
                s47.q(s02Var, fm6Var);
                this.l = true;
                gfVar.k(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(f3, oy3Var);
                gy3Var2.c();
                gy3Var3.c();
            }
            gy3Var = this.f;
            if (gy3Var.b(i2)) {
                int m = ok7.m(gy3Var.e, gy3Var.d);
                byte[] bArr2 = gy3Var.d;
                sr4 sr4Var = this.o;
                sr4Var.L(m, bArr2);
                sr4Var.N(4);
                gfVar.a(j2, sr4Var);
            }
            md2Var = this.k;
            z2 = this.l;
            if (md2Var.i != 9) {
                if (md2Var.c) {
                    ld2 ld2Var = md2Var.n;
                    ld2 ld2Var2 = md2Var.m;
                    if (ld2Var.a) {
                        if (ld2Var2.a) {
                            py3 py3Var = ld2Var.c;
                            py3Var.getClass();
                            py3 py3Var2 = ld2Var2.c;
                            py3Var2.getClass();
                            int i10 = py3Var2.m;
                            if (ld2Var.f == ld2Var2.f) {
                                if (ld2Var.g == ld2Var2.g) {
                                    if (ld2Var.h == ld2Var2.h) {
                                        if (ld2Var.i) {
                                            if (ld2Var2.i) {
                                            }
                                        }
                                        int i11 = ld2Var.d;
                                        int i12 = ld2Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = py3Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (ld2Var.m == ld2Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (ld2Var.o == ld2Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = ld2Var.k;
                                        if (z9 == ld2Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (md2Var.b) {
                    ld2 ld2Var3 = md2Var.n;
                    z3 = ld2Var3.b && ((i5 = ld2Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = md2Var.s;
                }
                boolean z10 = md2Var.r;
                i4 = md2Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    md2Var.r = z5;
                    md2Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                md2Var.r = z5;
                md2Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && md2Var.o) {
                long j4 = md2Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = md2Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = md2Var.p;
                    if (j4 != j5) {
                        md2Var.a.sampleMetadata(j3, md2Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            md2Var.p = md2Var.j;
            md2Var.q = md2Var.l;
            md2Var.r = z;
            md2Var.o = true;
            if (md2Var.b) {
            }
            boolean z102 = md2Var.r;
            i4 = md2Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            md2Var.r = z5;
            md2Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        gy3Var = this.f;
        if (gy3Var.b(i2)) {
        }
        md2Var = this.k;
        z2 = this.l;
        if (md2Var.i != 9) {
        }
        if (z2) {
            long j42 = md2Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = md2Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        md2Var.p = md2Var.j;
        md2Var.q = md2Var.l;
        md2Var.r = z;
        md2Var.o = true;
        if (md2Var.b) {
        }
        boolean z1022 = md2Var.r;
        i4 = md2Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        md2Var.r = z5;
        md2Var.i = 24;
        if (z5) {
        }
    }

    @Override // in1
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        ok7.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.c(0);
        md2 md2Var = this.k;
        if (md2Var != null) {
            md2Var.k = false;
            md2Var.o = false;
            ld2 ld2Var = md2Var.n;
            ld2Var.b = false;
            ld2Var.a = false;
        }
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
        this.j.getClass();
        String str = et6.a;
        this.a.d.c(0);
        b(this.g, 0, 0, this.m);
        i(9, this.g, this.m);
        b(this.g, 0, 0, this.m);
    }

    @Override // in1
    public final void f(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.i = bo6Var.e;
        bo6Var.b();
        fm6 track = zs1Var.track(bo6Var.d, 2);
        this.j = track;
        this.k = new md2(track, this.b, this.c);
        this.a.b(zs1Var, bo6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        int i3 = 0;
        int i4;
        int i5 = 0;
        int i6;
        int g;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        md2 md2Var = this.k;
        SparseArray sparseArray = md2Var.e;
        j33 j33Var = md2Var.f;
        if (md2Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = md2Var.g;
            int length = bArr2.length;
            int i9 = md2Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                md2Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, md2Var.h, i8);
            int i10 = md2Var.h + i8;
            md2Var.h = i10;
            j33Var.e = md2Var.g;
            j33Var.b = 0;
            j33Var.c = 0;
            j33Var.a = i10;
            j33Var.d = 0;
            j33Var.a();
            if (j33Var.b(8)) {
                j33Var.j();
                int e = j33Var.e(2);
                j33Var.k(5);
                if (j33Var.c()) {
                    j33Var.f();
                    if (j33Var.c()) {
                        int f = j33Var.f();
                        if (!md2Var.c) {
                            md2Var.k = false;
                            ld2 ld2Var = md2Var.n;
                            ld2Var.e = f;
                            ld2Var.b = true;
                            return;
                        }
                        if (j33Var.c()) {
                            int f2 = j33Var.f();
                            if (sparseArray.indexOfKey(f2) < 0) {
                                md2Var.k = false;
                                return;
                            }
                            oy3 oy3Var = (oy3) sparseArray.get(f2);
                            SparseArray sparseArray2 = md2Var.d;
                            int i11 = oy3Var.a;
                            boolean z5 = oy3Var.b;
                            py3 py3Var = (py3) sparseArray2.get(i11);
                            boolean z6 = py3Var.j;
                            int i12 = py3Var.n;
                            int i13 = py3Var.l;
                            if (z6) {
                                if (!j33Var.b(2)) {
                                    return;
                                } else {
                                    j33Var.k(2);
                                }
                            }
                            if (j33Var.b(i13)) {
                                int e2 = j33Var.e(i13);
                                if (py3Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!j33Var.b(1)) {
                                        return;
                                    }
                                    z = j33Var.d();
                                    if (z) {
                                        if (j33Var.b(1)) {
                                            z2 = j33Var.d();
                                            z3 = true;
                                            z4 = md2Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!j33Var.c()) {
                                                return;
                                            } else {
                                                i3 = j33Var.f();
                                            }
                                            i4 = py3Var.m;
                                            if (i4 != 0) {
                                                if (!j33Var.b(i12)) {
                                                    return;
                                                }
                                                i5 = j33Var.e(i12);
                                                if (z5 && !z) {
                                                    if (j33Var.c()) {
                                                        i7 = j33Var.g();
                                                        i6 = 0;
                                                        g = 0;
                                                        ld2 ld2Var2 = md2Var.n;
                                                        ld2Var2.c = py3Var;
                                                        ld2Var2.d = e;
                                                        ld2Var2.e = f;
                                                        ld2Var2.f = e2;
                                                        ld2Var2.g = f2;
                                                        ld2Var2.h = z;
                                                        ld2Var2.i = z3;
                                                        ld2Var2.j = z2;
                                                        ld2Var2.k = z4;
                                                        ld2Var2.l = i3;
                                                        ld2Var2.m = i5;
                                                        ld2Var2.n = i7;
                                                        ld2Var2.o = i6;
                                                        ld2Var2.p = g;
                                                        ld2Var2.a = true;
                                                        ld2Var2.b = true;
                                                        md2Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !py3Var.o) {
                                                    if (j33Var.c()) {
                                                        int g2 = j33Var.g();
                                                        if (!z5 || z) {
                                                            i6 = g2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            g = 0;
                                                            ld2 ld2Var22 = md2Var.n;
                                                            ld2Var22.c = py3Var;
                                                            ld2Var22.d = e;
                                                            ld2Var22.e = f;
                                                            ld2Var22.f = e2;
                                                            ld2Var22.g = f2;
                                                            ld2Var22.h = z;
                                                            ld2Var22.i = z3;
                                                            ld2Var22.j = z2;
                                                            ld2Var22.k = z4;
                                                            ld2Var22.l = i3;
                                                            ld2Var22.m = i5;
                                                            ld2Var22.n = i7;
                                                            ld2Var22.o = i6;
                                                            ld2Var22.p = g;
                                                            ld2Var22.a = true;
                                                            ld2Var22.b = true;
                                                            md2Var.k = false;
                                                        }
                                                        if (j33Var.c()) {
                                                            g = j33Var.g();
                                                            i7 = 0;
                                                            i6 = g2;
                                                            i5 = 0;
                                                            ld2 ld2Var222 = md2Var.n;
                                                            ld2Var222.c = py3Var;
                                                            ld2Var222.d = e;
                                                            ld2Var222.e = f;
                                                            ld2Var222.f = e2;
                                                            ld2Var222.g = f2;
                                                            ld2Var222.h = z;
                                                            ld2Var222.i = z3;
                                                            ld2Var222.j = z2;
                                                            ld2Var222.k = z4;
                                                            ld2Var222.l = i3;
                                                            ld2Var222.m = i5;
                                                            ld2Var222.n = i7;
                                                            ld2Var222.o = i6;
                                                            ld2Var222.p = g;
                                                            ld2Var222.a = true;
                                                            ld2Var222.b = true;
                                                            md2Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            g = 0;
                                            ld2 ld2Var2222 = md2Var.n;
                                            ld2Var2222.c = py3Var;
                                            ld2Var2222.d = e;
                                            ld2Var2222.e = f;
                                            ld2Var2222.f = e2;
                                            ld2Var2222.g = f2;
                                            ld2Var2222.h = z;
                                            ld2Var2222.i = z3;
                                            ld2Var2222.j = z2;
                                            ld2Var2222.k = z4;
                                            ld2Var2222.l = i3;
                                            ld2Var2222.m = i5;
                                            ld2Var2222.n = i7;
                                            ld2Var2222.o = i6;
                                            ld2Var2222.p = g;
                                            ld2Var2222.a = true;
                                            ld2Var2222.b = true;
                                            md2Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (md2Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = py3Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                g = 0;
                                ld2 ld2Var22222 = md2Var.n;
                                ld2Var22222.c = py3Var;
                                ld2Var22222.d = e;
                                ld2Var22222.e = f;
                                ld2Var22222.f = e2;
                                ld2Var22222.g = f2;
                                ld2Var22222.h = z;
                                ld2Var22222.i = z3;
                                ld2Var22222.j = z2;
                                ld2Var22222.k = z4;
                                ld2Var22222.l = i3;
                                ld2Var22222.m = i5;
                                ld2Var22222.n = i7;
                                ld2Var22222.o = i6;
                                ld2Var22222.p = g;
                                ld2Var22222.a = true;
                                ld2Var22222.b = true;
                                md2Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void i(int i, long j, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        md2 md2Var = this.k;
        boolean z = this.n;
        md2Var.i = i;
        md2Var.l = j2;
        md2Var.j = j;
        md2Var.s = z;
        if (!md2Var.b || i != 1) {
            if (!md2Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        ld2 ld2Var = md2Var.m;
        md2Var.m = md2Var.n;
        md2Var.n = ld2Var;
        ld2Var.b = false;
        ld2Var.a = false;
        md2Var.h = 0;
        md2Var.k = true;
    }
}
