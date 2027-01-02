package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.tgnet.ConnectionsManager;

public final class kx3 implements in1 {
    public String e;
    public fm6 f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final sr4 a = new sr4(new byte[15], 2);
    public final cb0 b = new cb0();
    public final sr4 c = new sr4();
    public final lx3 p = new lx3();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x045e A[SYNTHETIC] */
    @Override // in1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(sr4 sr4Var) {
        try {
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        char c;
        byte[] bArr;
        double d;
        int i5;
        long j;
        this.f.getClass();
        while (sr4Var.a() > 0) {
            byte b2 = this.d;
            int i6 = 8;
            int i7 = 3;
            int i8 = 1;
            if (b2 != 0) {
                sr4 sr4Var2 = this.c;
                lx3 lx3Var = this.p;
                if (b2 == 1) {
                    int a = sr4Var.a();
                    sr4 sr4Var3 = this.a;
                    int min = Math.min(a, sr4Var3.a());
                    sr4Var.k(sr4Var3.b, min, sr4Var3.a);
                    sr4Var3.O(min);
                    if (sr4Var3.a() == 0) {
                        int i9 = sr4Var3.c;
                        byte[] bArr2 = sr4Var3.a;
                        cb0 cb0Var = this.b;
                        cb0Var.j(i9, bArr2);
                        cb0Var.d();
                        int a2 = xw8.a(cb0Var, 3, 8, 8);
                        lx3Var.a = a2;
                        if (a2 != -1) {
                            zt8.a(zt8.a(3L, 255L), 4294967296L);
                            if (cb0Var.b() >= 2) {
                                long h = cb0Var.h(2);
                                if (h == 3) {
                                    if (cb0Var.b() >= 8) {
                                        long h2 = cb0Var.h(8);
                                        h += h2;
                                        if (h2 == 255) {
                                            if (cb0Var.b() >= 32) {
                                                h = cb0Var.h(32) + h;
                                            }
                                        }
                                    }
                                }
                                j = h;
                                lx3Var.b = j;
                                if (j != -1) {
                                    if (j > 16) {
                                        throw wr4.d("Contains sub-stream with an invalid packet label " + lx3Var.b);
                                    }
                                    if (j == 0) {
                                        int i10 = lx3Var.a;
                                        if (i10 == 1) {
                                            throw wr4.a("Mpegh3daConfig packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 2) {
                                            throw wr4.a("Mpegh3daFrame packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 17) {
                                            throw wr4.a("AudioTruncation packet with invalid packet label 0", null);
                                        }
                                    }
                                    int a3 = xw8.a(cb0Var, 11, 24, 24);
                                    lx3Var.c = a3;
                                    if (a3 != -1) {
                                        this.n = 0;
                                        this.o = a3 + i9 + this.o;
                                        sr4Var3.N(0);
                                        this.f.sampleData(sr4Var3, sr4Var3.c);
                                        sr4Var3.K(2);
                                        sr4Var2.K(lx3Var.c);
                                        this.m = true;
                                        this.d = (byte) 2;
                                    }
                                }
                            }
                            j = -1;
                            lx3Var.b = j;
                            if (j != -1) {
                            }
                        }
                        int i11 = sr4Var3.c;
                        if (i11 < 15) {
                            sr4Var3.M(i11 + 1);
                            this.m = false;
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (b2 != 2) {
                        le6.d();
                        return;
                    }
                    int i12 = lx3Var.a;
                    if (i12 == 1 || i12 == 17) {
                        int i13 = sr4Var.b;
                        int min2 = Math.min(sr4Var.a(), sr4Var2.a());
                        sr4Var.k(sr4Var2.b, min2, sr4Var2.a);
                        sr4Var2.O(min2);
                        sr4Var.N(i13);
                    }
                    int min3 = Math.min(sr4Var.a(), lx3Var.c - this.n);
                    this.f.sampleData(sr4Var, min3);
                    int i14 = this.n + min3;
                    this.n = i14;
                    if (i14 != lx3Var.c) {
                        continue;
                    } else {
                        int i15 = lx3Var.a;
                        if (i15 == 1) {
                            byte[] bArr3 = sr4Var2.a;
                            cb0 cb0Var2 = new cb0(bArr3, bArr3.length);
                            int f = cb0Var2.f(8);
                            int f2 = cb0Var2.f(5);
                            if (f2 != 31) {
                                switch (f2) {
                                    case 0:
                                        i3 = 96000;
                                        break;
                                    case 1:
                                        i3 = 88200;
                                        break;
                                    case 2:
                                        i3 = 64000;
                                        break;
                                    case 3:
                                        i3 = 48000;
                                        break;
                                    case 4:
                                        i3 = 44100;
                                        break;
                                    case 5:
                                        i3 = 32000;
                                        break;
                                    case 6:
                                        i3 = 24000;
                                        break;
                                    case 7:
                                        i3 = 22050;
                                        break;
                                    case 8:
                                        i3 = t90.AUDIO_CONTENT_SAMPLING_RATE;
                                        break;
                                    case 9:
                                        i3 = 12000;
                                        break;
                                    case 10:
                                        i3 = 11025;
                                        break;
                                    case 11:
                                        i3 = 8000;
                                        break;
                                    case 12:
                                        i3 = 7350;
                                        break;
                                    case 13:
                                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                    default:
                                        throw wr4.d("Unsupported sampling rate index " + f2);
                                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                        i3 = 57600;
                                        break;
                                    case 16:
                                        i3 = 51200;
                                        break;
                                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                        i3 = 40000;
                                        break;
                                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                                        i3 = 38400;
                                        break;
                                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                        i3 = 34150;
                                        break;
                                    case 20:
                                        i3 = 28800;
                                        break;
                                    case 21:
                                        i3 = 25600;
                                        break;
                                    case 22:
                                        i3 = 20000;
                                        break;
                                    case 23:
                                        i3 = 19200;
                                        break;
                                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                                        i3 = 17075;
                                        break;
                                    case Maneuver.TYPE_FORK_LEFT /* 25 */:
                                        i3 = 14400;
                                        break;
                                    case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                                        i3 = 12800;
                                        break;
                                    case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                                        i3 = 9600;
                                        break;
                                }
                            } else {
                                i3 = cb0Var2.f(24);
                            }
                            int f3 = cb0Var2.f(3);
                            if (f3 == 0) {
                                i4 = 768;
                            } else if (f3 == 1) {
                                i4 = ConnectionsManager.RequestFlagDoNotWaitFloodWait;
                            } else if (f3 == 2 || f3 == 3) {
                                i4 = ConnectionsManager.RequestFlagListenAfterCancel;
                            } else {
                                if (f3 != 4) {
                                    throw wr4.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                i4 = 4096;
                            }
                            int i16 = i4;
                            if (f3 == 0 || f3 == 1) {
                                c = 0;
                            } else if (f3 == 2) {
                                c = 2;
                            } else if (f3 == 3) {
                                c = 3;
                            } else {
                                if (f3 != 4) {
                                    throw wr4.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                c = 1;
                            }
                            cb0Var2.n(2);
                            xw8.c(cb0Var2);
                            int f4 = cb0Var2.f(5);
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                int i19 = i8;
                                int i20 = 16;
                                if (i17 < f4 + 1) {
                                    int f5 = cb0Var2.f(3);
                                    i18 = xw8.a(cb0Var2, 5, 8, 16) + 1 + i18;
                                    if ((f5 == 0 || f5 == 2) && cb0Var2.e()) {
                                        xw8.c(cb0Var2);
                                    }
                                    i17++;
                                    i8 = i19;
                                } else {
                                    int a4 = xw8.a(cb0Var2, 4, 8, 16) + 1;
                                    cb0Var2.m();
                                    int i21 = 0;
                                    while (i21 < a4) {
                                        int f6 = cb0Var2.f(2);
                                        if (f6 == 0) {
                                            cb0Var2.n(i7);
                                            if (cb0Var2.e()) {
                                                cb0Var2.n(13);
                                            }
                                            if (c > 0) {
                                                xw8.b(cb0Var2);
                                            }
                                        } else if (f6 == i19) {
                                            cb0Var2.n(i7);
                                            if (cb0Var2.e()) {
                                                cb0Var2.n(13);
                                                cb0Var2.m();
                                            }
                                            if (c > 0) {
                                                xw8.b(cb0Var2);
                                                i5 = cb0Var2.f(2);
                                            } else {
                                                i5 = 0;
                                            }
                                            if (i5 > 0) {
                                                cb0Var2.n(6);
                                                int f7 = cb0Var2.f(2);
                                                cb0Var2.n(4);
                                                if (cb0Var2.e()) {
                                                    cb0Var2.n(5);
                                                }
                                                if (i5 == 2 || i5 == i7) {
                                                    cb0Var2.n(6);
                                                }
                                                if (f7 == 2) {
                                                    cb0Var2.m();
                                                }
                                            }
                                            int floor = ((int) Math.floor(Math.log(i18 - 1) / 0.6931471805599453d)) + 1;
                                            int f8 = cb0Var2.f(2);
                                            if (f8 > 0 && cb0Var2.e()) {
                                                cb0Var2.n(floor);
                                            }
                                            if (cb0Var2.e()) {
                                                cb0Var2.n(floor);
                                            }
                                            if (c == 0 && f8 == 0) {
                                                cb0Var2.m();
                                            }
                                        } else if (f6 == i7) {
                                            xw8.a(cb0Var2, 4, i6, i20);
                                            int a5 = xw8.a(cb0Var2, 4, i6, i20);
                                            if (cb0Var2.e()) {
                                                xw8.a(cb0Var2, i6, i20, 0);
                                            }
                                            cb0Var2.m();
                                            if (a5 > 0) {
                                                cb0Var2.n(a5 << 3);
                                            }
                                        }
                                        i21++;
                                        i6 = 8;
                                        i7 = 3;
                                        i20 = 16;
                                        i19 = 1;
                                    }
                                    if (cb0Var2.e()) {
                                        int i22 = 8;
                                        int a6 = xw8.a(cb0Var2, 2, 4, 8) + 1;
                                        int i23 = 0;
                                        bArr = null;
                                        while (i23 < a6) {
                                            int a7 = xw8.a(cb0Var2, 4, i22, 16);
                                            int a8 = xw8.a(cb0Var2, 4, i22, 16);
                                            if (a7 == 7) {
                                                int f9 = cb0Var2.f(4) + 1;
                                                cb0Var2.n(4);
                                                byte[] bArr4 = new byte[f9];
                                                int i24 = 0;
                                                while (i24 < f9) {
                                                    bArr4[i24] = (byte) cb0Var2.f(i22);
                                                    i24++;
                                                    i22 = 8;
                                                }
                                                bArr = bArr4;
                                            } else {
                                                cb0Var2.n(a8 << 3);
                                            }
                                            i23++;
                                            i22 = 8;
                                        }
                                    } else {
                                        bArr = null;
                                    }
                                    switch (i3) {
                                        case 14700:
                                        case t90.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
                                            d = 3.0d;
                                            break;
                                        case 22050:
                                        case 24000:
                                            d = 2.0d;
                                            break;
                                        case 29400:
                                        case 32000:
                                        case 58800:
                                        case 64000:
                                            d = 1.5d;
                                            break;
                                        case 44100:
                                        case 48000:
                                        case 88200:
                                        case 96000:
                                            d = 1.0d;
                                            break;
                                        default:
                                            throw wr4.d("Unsupported sampling rate " + i3);
                                    }
                                    this.q = (int) (i3 * d);
                                    this.r = (int) (i16 * d);
                                    long j2 = this.t;
                                    long j3 = lx3Var.b;
                                    if (j2 != j3) {
                                        this.t = j3;
                                        String concat = f != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(f))) : "mhm1";
                                        gb5 v = (bArr == null || bArr.length <= 0) ? null : sj2.v(et6.b, bArr);
                                        s02 s02Var = new s02();
                                        s02Var.a = this.e;
                                        s02Var.r = ev3.n("video/mp2t");
                                        s02Var.s = ev3.n("audio/mhm1");
                                        s02Var.O = this.q;
                                        s02Var.k = concat;
                                        s02Var.v = v;
                                        this.f.format(new t02(s02Var));
                                    }
                                    b = 1;
                                    this.u = true;
                                }
                            }
                        } else {
                            if (i15 == 17) {
                                byte[] bArr5 = sr4Var2.a;
                                cb0 cb0Var3 = new cb0(bArr5, bArr5.length);
                                if (cb0Var3.e()) {
                                    cb0Var3.n(2);
                                    i2 = cb0Var3.f(13);
                                } else {
                                    i2 = 0;
                                }
                                this.s = i2;
                            } else if (i15 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                double d2 = ((this.r - this.s) * 1000000.0d) / this.q;
                                long round = Math.round(this.g);
                                if (this.i) {
                                    this.i = false;
                                    this.g = this.h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.sampleMetadata(round, i, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            b = 1;
                        }
                        this.d = b;
                    }
                }
            } else {
                int i25 = this.k;
                if ((i25 & 2) == 0) {
                    sr4Var.N(sr4Var.c);
                } else {
                    if ((i25 & 4) == 0) {
                        while (sr4Var.a() > 0) {
                            int i26 = this.l << 8;
                            this.l = i26;
                            int A = i26 | sr4Var.A();
                            this.l = A;
                            if ((A & 16777215) == 12583333) {
                                sr4Var.N(sr4Var.b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.d = (byte) 1;
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // in1
    public final void c() {
        this.d = (byte) 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override // in1
    public final void d() {
    }

    @Override // in1
    public final void e() {
    }

    @Override // in1
    public final void f(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    @Override // in1
    public final void g(zs1 zs1Var, bo6 bo6Var) {
        bo6Var.a();
        bo6Var.b();
        this.e = bo6Var.e;
        bo6Var.b();
        this.f = zs1Var.track(bo6Var.d, 1);
    }
}
