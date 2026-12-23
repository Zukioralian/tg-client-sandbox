package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zn6 implements xs1 {
    public final byte a;
    public final int b;
    public final List c;
    public final sr4 d;
    public final SparseIntArray e;
    public final i8 f;
    public final ua6 g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final i55 k;
    public fy1 l;
    public zs1 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public co6 r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public zn6(int i, int i2, ua6 ua6Var, qg6 qg6Var, i8 i8Var) {
        this.f = i8Var;
        this.a = (byte) i;
        this.b = i2;
        this.g = ua6Var;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(qg6Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(qg6Var);
        }
        this.d = new sr4(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new i55((byte) 1);
        this.m = (zs1) zs1.o;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (co6) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new im5(new by5(this)));
        this.r = null;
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
        if ((this.b & 1) == 0) {
            zs1Var = new ax1(zs1Var, this.g);
        }
        this.m = zs1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        ys1 ys1Var2;
        int r1;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long length = ys1Var.getLength();
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j2 = -9223372036854775807L;
            i55 i55Var = this.k;
            if (length != -1 && !z2 && !i55Var.d) {
                int i = this.t;
                qg6 qg6Var = i55Var.b;
                sr4 sr4Var = i55Var.c;
                if (i <= 0) {
                    i55Var.a(ys1Var);
                    return 0;
                }
                if (i55Var.f) {
                    if (i55Var.h == -9223372036854775807L) {
                        i55Var.a(ys1Var);
                        return 0;
                    }
                    if (i55Var.e) {
                        long j3 = i55Var.g;
                        if (j3 == -9223372036854775807L) {
                            i55Var.a(ys1Var);
                            return 0;
                        }
                        i55Var.i = qg6Var.c(i55Var.h) - qg6Var.b(j3);
                        i55Var.a(ys1Var);
                        return 0;
                    }
                    int min = (int) Math.min(112800L, ys1Var.getLength());
                    if (ys1Var.getPosition() != 0) {
                        zy4Var.a = 0L;
                        return 1;
                    }
                    sr4Var.K(min);
                    ys1Var.j();
                    ys1Var.a(0, min, sr4Var.a);
                    int i2 = sr4Var.b;
                    int i3 = sr4Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (sr4Var.a[i2] == 71) {
                            j = v29.a(sr4Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    i55Var.g = j;
                    i55Var.e = true;
                    return 0;
                }
                long length2 = ys1Var.getLength();
                int min2 = (int) Math.min(112800L, length2);
                long j4 = length2 - min2;
                if (ys1Var.getPosition() != j4) {
                    zy4Var.a = j4;
                    return 1;
                }
                sr4Var.K(min2);
                ys1Var.j();
                ys1Var.a(0, min2, sr4Var.a);
                int i4 = sr4Var.b;
                int i5 = sr4Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = sr4Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * 188) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = v29.a(sr4Var, i6, i);
                                if (a != -9223372036854775807L) {
                                    j2 = a;
                                    break;
                                }
                            }
                        }
                        i7++;
                    }
                    i6--;
                }
                i55Var.h = j2;
                i55Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j5 = i55Var.i;
                if (j5 != -9223372036854775807L) {
                    b = 1;
                    z = false;
                    b2 = b5;
                    fy1 fy1Var = new fy1(new do9(), new gg(this.t, null, null), j5, j5 + 1, 0L, length, 188L, 940);
                    this.l = fy1Var;
                    this.m.seekMap(fy1Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.seekMap(new ks(j5));
                }
            }
            if (this.q) {
                this.q = z;
                seek(0L, 0L);
                if (ys1Var.getPosition() != 0) {
                    zy4Var.a = 0L;
                    return b;
                }
            }
            fy1 fy1Var2 = this.l;
            if (fy1Var2 != null && fy1Var2.c != null) {
                return fy1Var2.a(ys1Var, zy4Var);
            }
            ys1Var2 = ys1Var;
            r1 = z ? 1 : 0;
        } else {
            ys1Var2 = ys1Var;
            r1 = 0;
            b = 1;
            b2 = b5;
        }
        sr4 sr4Var2 = this.d;
        byte[] bArr2 = sr4Var2.a;
        if (9400 - sr4Var2.b < 188) {
            int a2 = sr4Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, sr4Var2.b, bArr2, r1, a2);
            }
            sr4Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = sr4Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = sr4Var2.b;
                int i11 = sr4Var2.c;
                byte[] bArr3 = sr4Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                sr4Var2.N(i12);
                int i13 = i12 + 188;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw wr4.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r1;
                }
                int i15 = sr4Var2.c;
                if (i13 > i15) {
                    return r1;
                }
                int m = sr4Var2.m();
                if ((8388608 & m) != 0) {
                    sr4Var2.N(i13);
                    return r1;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r1;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0;
                co6 co6Var = (m & 16) != 0 ? (co6) sparseArray.get(i17) : null;
                if (co6Var == null) {
                    sr4Var2.N(i13);
                    return r1;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        sr4Var2.N(i13);
                        return r1;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        co6Var.c();
                    }
                }
                if (z3) {
                    int A = sr4Var2.A();
                    i16 |= (sr4Var2.A() & 64) != 0 ? b4 : r1;
                    sr4Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, false)) {
                    sr4Var2.M(i13);
                    co6Var.a(sr4Var2, i16);
                    sr4Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && length != -1) {
                    this.q = true;
                }
                sr4Var2.N(i13);
                return r1;
            }
            int i20 = sr4Var2.c;
            int read = ys1Var2.read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r1;
                while (i21 < sparseArray.size()) {
                    co6 co6Var2 = (co6) sparseArray.valueAt(i21);
                    if (co6Var2 instanceof zu4) {
                        zu4 zu4Var = (zu4) co6Var2;
                        byte b6 = (!z2 || zu4Var.e()) ? (byte) b : (byte) r1;
                        byte b7 = zu4Var.c;
                        if (((b7 == 3 && zu4Var.j == -1) || b7 == b) && ((!z2 || !(zu4Var.a instanceof hd2)) && b6 != 0)) {
                            zu4Var.a(new sr4(), 1);
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            sr4Var2.M(i20 + read);
            b = 1;
        }
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        fy1 fy1Var;
        wy8.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            qg6 qg6Var = (qg6) list.get(i);
            boolean z = qg6Var.e() == -9223372036854775807L;
            if (!z) {
                long d = qg6Var.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                qg6Var.g(j2);
            }
        }
        if (j2 != 0 && (fy1Var = this.l) != null) {
            fy1Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 >= sparseArray.size()) {
                this.s = 0;
                return;
            } else {
                ((co6) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:

        r0 = r0 + 1;
     */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        byte[] bArr = this.d.a;
        ys1Var.a(0, 940, bArr);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
            }
            ys1Var.k(i);
            return true;
        }
        return false;
    }

    @Override // xs1
    public final void release() {
    }
}
