package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class pz1 implements xs1 {
    public final sr4 a = new sr4(4);
    public final sr4 b = new sr4(9);
    public final sr4 c = new sr4(11);
    public final sr4 d = new sr4();
    public final pk5 e;
    public zs1 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public ap o;
    public vv6 p;

    public pz1() {
        pk5 pk5Var = new pk5(new wj1());
        pk5Var.b = -9223372036854775807L;
        pk5Var.c = new long[0];
        pk5Var.d = new long[0];
        this.e = pk5Var;
        this.g = (byte) 1;
    }

    public final sr4 a(ys1 ys1Var) {
        try {
        int i = this.l;
        sr4 sr4Var = this.d;
        byte[] bArr = sr4Var.a;
        if (i > bArr.length) {
            sr4Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            sr4Var.N(0);
        }
        sr4Var.M(this.l);
        ys1Var.readFully(sr4Var.a, 0, this.l);
        return sr4Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v41, types: [int, short] */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        long j = 0L;
        long j2;
        short s;
        boolean z;
        boolean z2;
        String str = null;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            boolean z3 = true;
            if (b2 == 1) {
                sr4 sr4Var = this.b;
                if (!ys1Var.c(sr4Var.a, 0, 9, true)) {
                    return -1;
                }
                sr4Var.N(0);
                sr4Var.O(4);
                int A = sr4Var.A();
                boolean z4 = (A & 4) != 0;
                boolean z5 = (A & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new ap(this.f.track(8, 1));
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new vv6(this.f.track(9, 2));
                } else {
                    b = 2;
                }
                this.f.endTracks();
                this.j = sr4Var.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                ys1Var.k(this.j);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                sr4 sr4Var2 = this.c;
                if (!ys1Var.c(sr4Var2.a, 0, 11, true)) {
                    return -1;
                }
                sr4Var2.N(0);
                this.k = (short) (sr4Var2.A());
                this.l = sr4Var2.D();
                this.m = sr4Var2.D();
                this.m = ((sr4Var2.A() << 24) | this.m) * 1000;
                sr4Var2.O(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    le6.d();
                    return 0;
                }
                boolean z6 = this.h;
                pk5 pk5Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else if (pk5Var.b == -9223372036854775807L) {
                    j2 = 0;
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.seekMap(new ks(-9223372036854775807L));
                                this.n = true;
                            }
                            vv6 vv6Var = this.p;
                            sr4 a = a(ys1Var);
                            vv6Var.getClass();
                            int A2 = a.A();
                            int i2 = (A2 >> 4) & 15;
                            int i3 = A2 & 15;
                            if (i3 != 7) {
                                throw new od6(rq5.o(i3, "Video format not supported: "));
                            }
                            vv6Var.g = i2;
                            if (i2 != 5) {
                                sr4 sr4Var3 = vv6Var.b;
                                fm6 fm6Var = (fm6) vv6Var.a;
                                sr4 sr4Var4 = vv6Var.c;
                                int A3 = a.A();
                                a.f(3);
                                byte[] bArr = a.a;
                                int i4 = a.b;
                                int i5 = i4 + 1;
                                a.b = i5;
                                int i6 = ((bArr[i4] & 255) << 24) >> 8;
                                int r8 = i4 + 2;
                                a.b = r8;
                                int i7 = i6 | ((bArr[i5] & 255) << 8);
                                a.b = i4 + 3;
                                long j3 = ((i7 | (bArr[r8] & 255)) * 1000) + j2;
                                if (A3 == 0 && !vv6Var.e) {
                                    byte[] bArr2 = new byte[a.a()];
                                    sr4 sr4Var5 = new sr4(bArr2);
                                    a.k(0, a.a(), bArr2);
                                    gs a2 = gs.a(sr4Var5);
                                    vv6Var.d = a2.b;
                                    s02 s02Var = new s02();
                                    s02Var.r = ev3.n("video/x-flv");
                                    s02Var.s = ev3.n("video/avc");
                                    s02Var.k = a2.l;
                                    s02Var.z = a2.c;
                                    s02Var.A = a2.d;
                                    s02Var.H = a2.k;
                                    s02Var.v = a2.a;
                                    s47.q(s02Var, fm6Var);
                                    vv6Var.e = true;
                                } else if (A3 == 1 && vv6Var.e) {
                                    int i8 = vv6Var.g == 1 ? 1 : 0;
                                    if (vv6Var.f || i8 != 0) {
                                        byte[] bArr3 = sr4Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i9 = 4 - vv6Var.d;
                                        int i10 = 0;
                                        while (a.a() > 0) {
                                            a.k(i9, vv6Var.d, sr4Var4.a);
                                            sr4Var4.N(0);
                                            int E = sr4Var4.E();
                                            sr4Var3.N(0);
                                            fm6Var.sampleData(sr4Var3, i);
                                            fm6Var.sampleData(a, E);
                                            i10 = i10 + 4 + E;
                                            i = 4;
                                        }
                                        ((fm6) vv6Var.a).sampleMetadata(j3, i8, i10, 0, null);
                                        vv6Var.f = true;
                                        z2 = true;
                                        if (z2) {
                                            z = true;
                                            z3 = true;
                                        }
                                    }
                                }
                                z2 = false;
                                if (z2) {
                                }
                            }
                        } else if (s == 18 || this.n) {
                            ys1Var.k(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            sr4 a3 = a(ys1Var);
                            if (a3.A() == 2 && "onMetaData".equals(pk5.i(a3)) && a3.a() != 0 && a3.A() == 8) {
                                HashMap h = pk5.h(a3);
                                Object obj = h.get("duration");
                                if (obj instanceof Double) {
                                    double doubleValue = ((Double) obj).doubleValue();
                                    if (doubleValue > 0.0d) {
                                        pk5Var.b = (long) (doubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = h.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        pk5Var.c = new long[size];
                                        pk5Var.d = new long[size];
                                        for (int i11 = 0; i11 < size; i11++) {
                                            Object obj5 = list.get(i11);
                                            Object obj6 = list2.get(i11);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                pk5Var.c = new long[0];
                                                pk5Var.d = new long[0];
                                                break;
                                            }
                                            pk5Var.c[i11] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            pk5Var.d[i11] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j4 = pk5Var.b;
                            if (j4 != -9223372036854775807L) {
                                this.f.seekMap(new lk2(j4, pk5Var.d, pk5Var.c));
                                this.n = true;
                            }
                        }
                        z = false;
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.seekMap(new ks(-9223372036854775807L));
                            this.n = true;
                        }
                        ap apVar = this.o;
                        sr4 a4 = a(ys1Var);
                        fm6 fm6Var2 = (fm6) apVar.a;
                        if (apVar.b) {
                            a4.O(1);
                        } else {
                            int A4 = a4.A();
                            int i12 = (A4 >> 4) & 15;
                            apVar.d = i12;
                            if (i12 == 2) {
                                int i13 = ap.e[(A4 >> 2) & 3];
                                s02 s02Var2 = new s02();
                                s02Var2.r = ev3.n("video/x-flv");
                                s02Var2.s = ev3.n("audio/mpeg");
                                s02Var2.M = 1;
                                s02Var2.O = i13;
                                s47.q(s02Var2, fm6Var2);
                                apVar.c = true;
                            } else {
                                if (i12 == 7) {
                                    str = "audio/g711-alaw";
                                } else if (i12 == 8) {
                                    str = "audio/g711-mlaw";
                                } else if (i12 != 10) {
                                    throw new od6("Audio format not supported: " + apVar.d);
                                }
                                s02 s02Var3 = new s02();
                                s02Var3.r = ev3.n("video/x-flv");
                                s02Var3.s = ev3.n(str);
                                s02Var3.M = 1;
                                s02Var3.O = 8000;
                                s47.q(s02Var3, fm6Var2);
                                apVar.c = true;
                            }
                            apVar.b = true;
                        }
                        fm6 fm6Var3 = (fm6) apVar.a;
                        if (apVar.d == 2) {
                            int a5 = a4.a();
                            fm6Var3.sampleData(a4, a5);
                            ((fm6) apVar.a).sampleMetadata(j2, 1, a5, 0, null);
                        } else {
                            int A5 = a4.A();
                            if (A5 == 0 && !apVar.c) {
                                int a6 = a4.a();
                                byte[] bArr4 = new byte[a6];
                                a4.k(0, a6, bArr4);
                                n0 c = dt.c(new cb0(bArr4, a6), false);
                                s02 s02Var4 = new s02();
                                s02Var4.r = ev3.n("video/x-flv");
                                s02Var4.s = ev3.n("audio/mp4a-latm");
                                s02Var4.k = c.c;
                                s02Var4.M = c.b;
                                s02Var4.O = c.a;
                                s02Var4.v = Collections.singletonList(bArr4);
                                s47.q(s02Var4, fm6Var3);
                                apVar.c = true;
                            } else if (apVar.d != 10 || A5 == 1) {
                                int a7 = a4.a();
                                fm6Var3.sampleData(a4, a7);
                                ((fm6) apVar.a).sampleMetadata(j2, 1, a7, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        this.i = pk5Var.b != -9223372036854775807L ? -this.m : 0L;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (!z3) {
                        return 0;
                    }
                } else {
                    j = this.m;
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                }
                int i14 = 4;
                if (s != 9) {
                }
                if (s == 18) {
                }
                ys1Var.k(this.l);
                z = false;
                z3 = false;
                if (!this.h) {
                    this.h = true;
                    this.i = pk5Var.b != -9223372036854775807L ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (!z3) {
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        sr4 sr4Var = this.a;
        ys1Var.a(0, 3, sr4Var.a);
        sr4Var.N(0);
        if (sr4Var.D() == 4607062) {
            ys1Var.a(0, 2, sr4Var.a);
            sr4Var.N(0);
            if ((sr4Var.H() & 250) == 0) {
                ys1Var.a(0, 4, sr4Var.a);
                sr4Var.N(0);
                int m = sr4Var.m();
                ys1Var.j();
                ys1Var.h(m);
                ys1Var.a(0, 4, sr4Var.a);
                sr4Var.N(0);
                if (sr4Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
    }
}
