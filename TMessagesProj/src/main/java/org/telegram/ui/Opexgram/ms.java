package org.telegram.ui.Opexgram;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ms implements xs1 {
    public final sr4 a;
    public final ls b;
    public final boolean c;
    public final do9 d;
    public byte e;
    public zs1 f;
    public ns g;
    public long h;
    public ft0[] i;
    public long j;
    public ft0 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public ms(int i, do9 do9Var) {
        this.d = do9Var;
        this.c = (i & 1) == 0;
        this.a = new sr4(12);
        this.b = new ls();
        this.f = new ke2((byte) 20);
        this.i = new ft0[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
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
        this.e = (byte) 0;
        if (this.c) {
            zs1Var = new ax1(zs1Var, this.d);
        }
        this.f = zs1Var;
        this.j = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        boolean z;
        int i;
        ft0 ft0Var;
        long j;
        int i2;
        int i3 = 0;
        ft0 ft0Var2;
        int i4 = 0;
        if (this.j != -1) {
            long position = ys1Var.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > 262144 + position) {
                zy4Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                ft0 ft0Var3 = null;
                ls lsVar = this.b;
                int i6 = 2;
                sr4 sr4Var = this.a;
                switch (b) {
                    case 0:
                        if (!sniff(ys1Var)) {
                            throw wr4.a("AVI Header List not found", null);
                        }
                        ys1Var.k(12);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ys1Var.readFully(sr4Var.a, 0, 12);
                        sr4Var.N(0);
                        lsVar.a = sr4Var.o();
                        lsVar.b = sr4Var.o();
                        lsVar.c = 0;
                        if (lsVar.a != 1414744396) {
                            throw wr4.a("LIST expected, found: " + lsVar.a, null);
                        }
                        int o = sr4Var.o();
                        lsVar.c = o;
                        if (o == 1819436136) {
                            this.l = lsVar.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw wr4.a("hdrl expected, found: " + lsVar.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        sr4 sr4Var2 = new sr4(i7);
                        ys1Var.readFully(sr4Var2.a, 0, i7);
                        ow2 b2 = ow2.b(sr4Var2, 1819436136);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw wr4.a("Unexpected header list type " + i8, null);
                        }
                        ns nsVar = (ns) b2.a(ns.class);
                        if (nsVar == null) {
                            throw wr4.a("AviHeader not found", null);
                        }
                        this.g = nsVar;
                        this.h = nsVar.c * nsVar.a;
                        ArrayList arrayList = new ArrayList();
                        qj2 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            js jsVar = (js) listIterator.next();
                            if (jsVar.getType() == 1819440243) {
                                ow2 ow2Var = (ow2) jsVar;
                                int i10 = i9 + 1;
                                os osVar = (os) ow2Var.a(os.class);
                                a96 a96Var = (a96) ow2Var.a(a96.class);
                                if (osVar == null) {
                                    ak7.f("AviExtractor", "Missing Stream Header");
                                } else if (a96Var == null) {
                                    ak7.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    i = i10;
                                    long j3 = osVar.c;
                                    String str = et6.a;
                                    long b0 = et6.b0(osVar.d, osVar.b * 1000000, j3, RoundingMode.DOWN);
                                    t02 t02Var = a96Var.a;
                                    s02 a = t02Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = osVar.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    c96 c96Var = (c96) ow2Var.a(c96.class);
                                    if (c96Var != null) {
                                        a.b = c96Var.a;
                                    }
                                    int h = ev3.h(t02Var.t);
                                    if (h == 1 || h == i6) {
                                        fm6 track = this.f.track(i9, h);
                                        t02 t02Var2 = new t02(a);
                                        track.format(t02Var2);
                                        track.durationUs(b0);
                                        this.h = Math.max(this.h, b0);
                                        ft0Var = new ft0(i9, osVar, track, ev3.a(t02Var2.t, t02Var2.l));
                                        if (ft0Var != null) {
                                            arrayList.add(ft0Var);
                                        }
                                        i9 = i;
                                    }
                                    ft0Var = null;
                                    if (ft0Var != null) {
                                    }
                                    i9 = i;
                                }
                                i = i10;
                                ft0Var = null;
                                if (ft0Var != null) {
                                }
                                i9 = i;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (ft0[]) arrayList.toArray(new ft0[i12]);
                        this.f.endTracks();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        if (this.m != -1) {
                            long position2 = ys1Var.getPosition();
                            long j4 = this.m;
                            if (position2 != j4) {
                                this.j = j4;
                                return 0;
                            }
                        }
                        ys1Var.a(0, 12, sr4Var.a);
                        ys1Var.j();
                        sr4Var.N(0);
                        lsVar.a = sr4Var.o();
                        lsVar.b = sr4Var.o();
                        lsVar.c = 0;
                        int o2 = sr4Var.o();
                        int i13 = lsVar.a;
                        if (i13 == 1179011410) {
                            ys1Var.k(12);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = ys1Var.getPosition() + lsVar.b + 8;
                            return 0;
                        }
                        long position3 = ys1Var.getPosition();
                        this.m = position3;
                        this.n = position3 + lsVar.b + 8;
                        if (!this.p) {
                            ns nsVar2 = this.g;
                            nsVar2.getClass();
                            if ((nsVar2.b & 16) == 16) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.seekMap(new ks(this.h));
                            this.p = true;
                        }
                        this.j = ys1Var.getPosition() + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ys1Var.readFully(sr4Var.a, 0, 8);
                        sr4Var.N(0);
                        int o3 = sr4Var.o();
                        int o4 = sr4Var.o();
                        if (o3 != 829973609) {
                            this.j = ys1Var.getPosition() + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        sr4 sr4Var3 = new sr4(this.o);
                        ys1Var.readFully(sr4Var3.a, 0, this.o);
                        if (sr4Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = sr4Var3.b;
                            sr4Var3.O(8);
                            long o5 = sr4Var3.o();
                            long j5 = this.m;
                            j = o5 > j5 ? 0L : j5 + 8;
                            sr4Var3.N(i14);
                        }
                        while (sr4Var3.a() >= 16) {
                            int o6 = sr4Var3.o();
                            int o7 = sr4Var3.o();
                            long o8 = sr4Var3.o() + j;
                            sr4Var3.O(i5);
                            ft0[] ft0VarArr = this.i;
                            int length = ft0VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    ft0Var2 = ft0VarArr[i3];
                                    if (ft0Var2.c == o6 || ft0Var2.d == o6) {
                                        i3 = 0;
                                        break;
                                    }
                                    i3++;
                                } else {
                                    ft0Var2 = null;
                                    break;
                                }
                            }
                            if (ft0Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (ft0Var2.m == -1) {
                                    ft0Var2.m = o8;
                                }
                                if (z2 || ft0Var2.f) {
                                    int i15 = ft0Var2.l;
                                    int[] iArr = ft0Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = ft0Var2.n;
                                        ft0Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = ft0Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        ft0Var2.o = iArr;
                                    }
                                    long[] jArr2 = ft0Var2.n;
                                    int i16 = ft0Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = ft0Var2.k;
                                    ft0Var2.l = i16 + 1;
                                }
                                ft0Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (ft0 ft0Var4 : this.i) {
                            ft0Var4.n = Arrays.copyOf(ft0Var4.n, ft0Var4.l);
                            ft0Var4.o = Arrays.copyOf(ft0Var4.o, ft0Var4.l);
                            if (ft0Var4.f && ft0Var4.a.f != 0 && (i2 = ft0Var4.l) > 0) {
                                ft0Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        zs1 zs1Var = this.f;
                        long j6 = this.h;
                        if (length2 == 0) {
                            zs1Var.seekMap(new ks(j6));
                        } else {
                            zs1Var.seekMap(new ks(this, j6, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (ys1Var.getPosition() >= this.n) {
                            return -1;
                        }
                        ft0 ft0Var5 = this.k;
                        if (ft0Var5 != null) {
                            fm6 fm6Var = ft0Var5.b;
                            int i17 = ft0Var5.i;
                            int sampleData = i17 - fm6Var.sampleData((j81) ys1Var, i17, false);
                            ft0Var5.i = sampleData;
                            boolean z3 = sampleData == 0;
                            if (z3) {
                                if (ft0Var5.h > 0) {
                                    int i18 = ft0Var5.j;
                                    fm6Var.sampleMetadata((ft0Var5.e * i18) / ft0Var5.g, (ft0Var5.f || Arrays.binarySearch(ft0Var5.o, i18) >= 0) ? 1 : 0, ft0Var5.h, 0, null);
                                }
                                ft0Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        if ((ys1Var.getPosition() & 1) == 1) {
                            ys1Var.k(1);
                        }
                        ys1Var.a(0, 12, sr4Var.a);
                        sr4Var.N(0);
                        int o9 = sr4Var.o();
                        if (o9 == 1414744396) {
                            sr4Var.N(8);
                            ys1Var.k(sr4Var.o() == 1769369453 ? 12 : 8);
                            ys1Var.j();
                            return 0;
                        }
                        int o10 = sr4Var.o();
                        if (o9 == 1263424842) {
                            this.j = ys1Var.getPosition() + o10 + 8;
                            return 0;
                        }
                        ys1Var.k(8);
                        ys1Var.j();
                        for (ft0 ft0Var6 : this.i) {
                            if (ft0Var6.c == o9 || ft0Var6.d == o9) {
                                ft0Var3 = ft0Var6;
                                if (ft0Var3 != null) {
                                    this.j = ys1Var.getPosition() + o10;
                                    return 0;
                                }
                                ft0Var3.h = o10;
                                ft0Var3.i = o10;
                                this.k = ft0Var3;
                                return 0;
                            }
                        }
                        if (ft0Var3 != null) {
                        }
                        break;
                    default:
                        h12.d();
                        return 0;
                }
            } else {
                ys1Var.k((int) (j2 - position));
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }

        return 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (ft0 ft0Var : this.i) {
            if (ft0Var.l == 0) {
                ft0Var.j = 0;
            } else {
                ft0Var.j = ft0Var.o[et6.f(ft0Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        sr4 sr4Var = this.a;
        ys1Var.a(0, 12, sr4Var.a);
        sr4Var.N(0);
        if (sr4Var.o() == 1179011410) {
            sr4Var.O(4);
            if (sr4Var.o() == 541677121) {
                return true;
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
    }
}
