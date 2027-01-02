package org.telegram.ui.Opexgram;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;

public final class kd2 implements in1 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final zm5 a;
    public final sr4 b;
    public final boolean[] c = new boolean[4];
    public final id2 d;
    public final gy3 e;
    public jd2 f;
    public long g;
    public String h;
    public fm6 i;
    public boolean j;
    public long k;

    public kd2(zm5 zm5Var) {
        this.a = zm5Var;
        id2 id2Var = new id2();
        id2Var.e = new byte[ConnectionsManager.RequestFlagNeedQuickAck];
        this.d = id2Var;
        this.k = -9223372036854775807L;
        this.e = new gy3(178);
        this.b = new sr4();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    @Override // in1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(sr4 sr4Var) {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = 0;
        float f;
        this.f.getClass();
        this.i.getClass();
        int i5 = sr4Var.b;
        int i6 = sr4Var.c;
        byte[] bArr = sr4Var.a;
        this.g += sr4Var.a();
        this.i.sampleData(sr4Var, sr4Var.a());
        while (true) {
            int b = ok7.b(bArr, i5, i6, this.c);
            id2 id2Var = this.d;
            gy3 gy3Var = this.e;
            if (b == i6) {
                if (!this.j) {
                    id2Var.a(i5, i6, bArr);
                }
                this.f.a(i5, i6, bArr);
                if (gy3Var != null) {
                    gy3Var.a(i5, i6, bArr);
                    return;
                }
                return;
            }
            int i7 = b + 3;
            byte b2 = sr4Var.a[i7];
            int i8 = b2 & 255;
            int i9 = b - i5;
            if (this.j) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    id2Var.a(i5, b, bArr);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                byte b3 = id2Var.b;
                if (b3 != 0) {
                    i = i6;
                    if (b3 == 1) {
                        i2 = i7;
                        i4 = 0;
                        if (i8 != 181) {
                            ak7.f("H263Reader", "Unexpected start code value");
                            id2Var.a = false;
                            id2Var.c = 0;
                            id2Var.b = (byte) 0;
                        } else {
                            id2Var.b = (byte) 2;
                        }
                    } else if (b3 != 2) {
                        i2 = i7;
                        if (b3 != 3) {
                            if (b3 != 4) {
                                le6.d();
                                return;
                            }
                            if (i8 == 179 || i8 == 181) {
                                id2Var.c -= i10;
                                id2Var.a = false;
                                fm6 fm6Var = this.i;
                                int i11 = id2Var.d;
                                String str = this.h;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf(id2Var.e, id2Var.c);
                                cb0 cb0Var = new cb0(copyOf, copyOf.length);
                                cb0Var.o(i11);
                                cb0Var.o(4);
                                cb0Var.m();
                                cb0Var.n(8);
                                if (cb0Var.e()) {
                                    cb0Var.n(4);
                                    cb0Var.n(3);
                                }
                                int f2 = cb0Var.f(4);
                                if (f2 == 15) {
                                    int f3 = cb0Var.f(8);
                                    int f4 = cb0Var.f(8);
                                    if (f4 == 0) {
                                        ak7.f("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (cb0Var.e()) {
                                            cb0Var.n(2);
                                            cb0Var.n(1);
                                            if (cb0Var.e()) {
                                                cb0Var.n(15);
                                                cb0Var.m();
                                                cb0Var.n(15);
                                                cb0Var.m();
                                                cb0Var.n(15);
                                                cb0Var.m();
                                                cb0Var.n(3);
                                                cb0Var.n(11);
                                                cb0Var.m();
                                                cb0Var.n(15);
                                                cb0Var.m();
                                            }
                                        }
                                        if (cb0Var.f(2) != 0) {
                                            ak7.f("H263Reader", "Unhandled video object layer shape");
                                        }
                                        cb0Var.m();
                                        int f5 = cb0Var.f(16);
                                        cb0Var.m();
                                        if (cb0Var.e()) {
                                            if (f5 == 0) {
                                                ak7.f("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = f5 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                cb0Var.n(i12);
                                            }
                                        }
                                        cb0Var.m();
                                        int f6 = cb0Var.f(13);
                                        cb0Var.m();
                                        int f7 = cb0Var.f(13);
                                        cb0Var.m();
                                        cb0Var.m();
                                        s02 s02Var = new s02();
                                        s02Var.a = str;
                                        s02Var.r = ev3.n("video/mp2t");
                                        s02Var.s = ev3.n("video/mp4v-es");
                                        s02Var.z = f6;
                                        s02Var.A = f7;
                                        s02Var.H = f;
                                        s02Var.v = Collections.singletonList(copyOf);
                                        s47.q(s02Var, fm6Var);
                                        this.j = true;
                                    } else {
                                        f = f3 / f4;
                                        if (cb0Var.e()) {
                                        }
                                        if (cb0Var.f(2) != 0) {
                                        }
                                        cb0Var.m();
                                        int f52 = cb0Var.f(16);
                                        cb0Var.m();
                                        if (cb0Var.e()) {
                                        }
                                        cb0Var.m();
                                        int f62 = cb0Var.f(13);
                                        cb0Var.m();
                                        int f72 = cb0Var.f(13);
                                        cb0Var.m();
                                        cb0Var.m();
                                        s02 s02Var2 = new s02();
                                        s02Var2.a = str;
                                        s02Var2.r = ev3.n("video/mp2t");
                                        s02Var2.s = ev3.n("video/mp4v-es");
                                        s02Var2.z = f62;
                                        s02Var2.A = f72;
                                        s02Var2.H = f;
                                        s02Var2.v = Collections.singletonList(copyOf);
                                        s47.q(s02Var2, fm6Var);
                                        this.j = true;
                                    }
                                } else if (f2 < 7) {
                                    f = l[f2];
                                    if (cb0Var.e()) {
                                    }
                                    if (cb0Var.f(2) != 0) {
                                    }
                                    cb0Var.m();
                                    int f522 = cb0Var.f(16);
                                    cb0Var.m();
                                    if (cb0Var.e()) {
                                    }
                                    cb0Var.m();
                                    int f622 = cb0Var.f(13);
                                    cb0Var.m();
                                    int f722 = cb0Var.f(13);
                                    cb0Var.m();
                                    cb0Var.m();
                                    s02 s02Var22 = new s02();
                                    s02Var22.a = str;
                                    s02Var22.r = ev3.n("video/mp2t");
                                    s02Var22.s = ev3.n("video/mp4v-es");
                                    s02Var22.z = f622;
                                    s02Var22.A = f722;
                                    s02Var22.H = f;
                                    s02Var22.v = Collections.singletonList(copyOf);
                                    s47.q(s02Var22, fm6Var);
                                    this.j = true;
                                } else {
                                    ak7.f("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (cb0Var.e()) {
                                    }
                                    if (cb0Var.f(2) != 0) {
                                    }
                                    cb0Var.m();
                                    int f5222 = cb0Var.f(16);
                                    cb0Var.m();
                                    if (cb0Var.e()) {
                                    }
                                    cb0Var.m();
                                    int f6222 = cb0Var.f(13);
                                    cb0Var.m();
                                    int f7222 = cb0Var.f(13);
                                    cb0Var.m();
                                    cb0Var.m();
                                    s02 s02Var222 = new s02();
                                    s02Var222.a = str;
                                    s02Var222.r = ev3.n("video/mp2t");
                                    s02Var222.s = ev3.n("video/mp4v-es");
                                    s02Var222.z = f6222;
                                    s02Var222.A = f7222;
                                    s02Var222.H = f;
                                    s02Var222.v = Collections.singletonList(copyOf);
                                    s47.q(s02Var222, fm6Var);
                                    this.j = true;
                                }
                            } else {
                                i4 = 0;
                            }
                        } else if ((b2 & 240) != 32) {
                            ak7.f("H263Reader", "Unexpected start code value");
                            i4 = 0;
                            id2Var.a = false;
                            id2Var.c = 0;
                            id2Var.b = (byte) 0;
                        } else {
                            i4 = 0;
                            id2Var.d = id2Var.c;
                            id2Var.b = (byte) 4;
                        }
                    } else {
                        i2 = i7;
                        i4 = 0;
                        if (i8 > 31) {
                            ak7.f("H263Reader", "Unexpected start code value");
                            id2Var.a = false;
                            id2Var.c = 0;
                            id2Var.b = (byte) 0;
                        } else {
                            id2Var.b = (byte) 3;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    i4 = 0;
                    if (i8 == 176) {
                        id2Var.b = (byte) 1;
                        id2Var.a = true;
                    }
                }
                id2Var.a(i4, 3, id2.f);
            }
            this.f.a(i5, b, bArr);
            if (gy3Var != null) {
                if (i9 > 0) {
                    gy3Var.a(i5, b, bArr);
                    i3 = 0;
                } else {
                    i3 = -i9;
                }
                if (gy3Var.b(i3)) {
                    int m = ok7.m(gy3Var.e, gy3Var.d);
                    String str2 = et6.a;
                    byte[] bArr2 = gy3Var.d;
                    sr4 sr4Var2 = this.b;
                    sr4Var2.L(m, bArr2);
                    this.a.a(this.k, sr4Var2);
                }
                if (i8 == 178) {
                    z = true;
                    if (sr4Var.a[b + 2] == 1) {
                        gy3Var.d(i8);
                    }
                    int i14 = i - b;
                    this.f.b(i14, this.g - i14, this.j);
                    jd2 jd2Var = this.f;
                    long j = this.k;
                    jd2Var.e = i8;
                    jd2Var.d = false;
                    jd2Var.b = (i8 != 182 || i8 == 179) ? z : false;
                    jd2Var.c = i8 != 182 ? z : false;
                    jd2Var.f = 0;
                    jd2Var.h = j;
                    i6 = i;
                    i5 = i2;
                }
            }
            z = true;
            int i142 = i - b;
            this.f.b(i142, this.g - i142, this.j);
            jd2 jd2Var2 = this.f;
            long j2 = this.k;
            jd2Var2.e = i8;
            jd2Var2.d = false;
            jd2Var2.b = (i8 != 182 || i8 == 179) ? z : false;
            jd2Var2.c = i8 != 182 ? z : false;
            jd2Var2.f = 0;
            jd2Var2.h = j2;
            i6 = i;
            i5 = i2;
        }
    }

    @Override // in1
    public final void c() {
        ok7.a(this.c);
        id2 id2Var = this.d;
        id2Var.a = false;
        id2Var.c = 0;
        id2Var.b = (byte) 0;
        jd2 jd2Var = this.f;
        if (jd2Var != null) {
            jd2Var.b = false;
            jd2Var.c = false;
            jd2Var.d = false;
            jd2Var.e = -1;
        }
        gy3 gy3Var = this.e;
        if (gy3Var != null) {
            gy3Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        jd2 jd2Var = this.f;
        jd2Var.b = false;
        jd2Var.c = false;
        jd2Var.d = false;
        jd2Var.e = -1;
    }

    @Override // in1
    public final void f(int i, long j) {
        this.k = j;
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.h = bo6Var.e;
        bo6Var.b();
        fm6 track = zs1Var.track(bo6Var.d, 2);
        this.i = track;
        this.f = new jd2(track);
        this.a.b(zs1Var, bo6Var);
    }
}
