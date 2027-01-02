package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

public final class hp2 implements xs1 {
    public zs1 b;
    public byte c;
    public int d;
    public int e;
    public tw3 g;
    public ys1 h;
    public ws0 i;
    public fx3 j;
    public final sr4 a = new sr4(2);
    public long f = -1;

    public final void a() {
        zs1 zs1Var = this.b;
        zs1Var.getClass();
        zs1Var.endTracks();
        this.b.seekMap(new ks(-9223372036854775807L));
        this.c = (byte) 6;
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
        this.b = zs1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0182  */
    @Override // xs1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        String v;
        ws0 ws0Var;
        gb5 gb5Var;
        int i;
        tw3 tw3Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        sr4 sr4Var = this.a;
        if (b == 0) {
            sr4Var.K(2);
            ys1Var.readFully(sr4Var.a, 0, 2);
            int H = sr4Var.H();
            this.d = H;
            if (H == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                a();
                return 0;
            }
            if ((H < 65488 || H > 65497) && H != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            sr4Var.K(2);
            ys1Var.a(0, 2, sr4Var.a);
            this.e = sr4Var.H() - 2;
            ys1Var.k(2);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    le6.d();
                    return 0;
                }
                if (this.i == null || ys1Var != this.h) {
                    this.h = ys1Var;
                    this.i = new ws0(ys1Var, this.f);
                }
                fx3 fx3Var = this.j;
                fx3Var.getClass();
                int read = fx3Var.read(this.i, zy4Var);
                if (read == 1) {
                    zy4Var.a += this.f;
                }
                return read;
            }
            long position = ys1Var.getPosition();
            long j3 = this.f;
            if (position != j3) {
                zy4Var.a = j3;
                return 1;
            }
            if (!ys1Var.f(sr4Var.a, 0, 1, true)) {
                a();
                return 0;
            }
            ys1Var.j();
            if (this.j == null) {
                this.j = new fx3(ua6.B, 8);
            }
            ws0 ws0Var2 = new ws0(ys1Var, this.f);
            this.i = ws0Var2;
            if (!this.j.sniff(ws0Var2)) {
                a();
                return 0;
            }
            fx3 fx3Var2 = this.j;
            long j4 = this.f;
            zs1 zs1Var = this.b;
            zs1Var.getClass();
            fx3Var2.init(new ws0(j4, zs1Var, (byte) 5));
            tw3 tw3Var2 = this.g;
            tw3Var2.getClass();
            zs1 zs1Var2 = this.b;
            zs1Var2.getClass();
            fm6 track = zs1Var2.track(ConnectionsManager.RequestFlagDoNotWaitFloodWait, 4);
            s02 s02Var = new s02();
            s02Var.r = ev3.n("image/jpeg");
            s02Var.l = new tu3(tw3Var2);
            s47.q(s02Var, track);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            sr4 sr4Var2 = new sr4(this.e);
            ys1Var.readFully(sr4Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(sr4Var2.v()) && (v = sr4Var2.v()) != null) {
                long length = ys1Var.getLength();
                if (length != -1) {
                    try { if (false) OpexgramThrow.declare(wr4.class); if (false) OpexgramThrow.declare(XmlPullParserException.class);
                        ws0Var = xm7.a(v);
                    } catch (NumberFormatException | XmlPullParserException | wr4 unused) {
                        ak7.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ws0Var = null;
                    }
                    if (ws0Var != null && (i = (gb5Var = (gb5) ws0Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        while (i2 >= 0) {
                            sw3 sw3Var = (sw3) gb5Var.get(i2);
                            String str = sw3Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j9 = j2;
                            if (i2 == 0) {
                                length -= sw3Var.d;
                                j = 0;
                            } else {
                                j = length - sw3Var.c;
                            }
                            long j10 = length;
                            length = j;
                            if (z && length != j10) {
                                j8 = j10 - length;
                                j7 = length;
                            }
                            if (i2 == 0) {
                                j6 = j10;
                                j5 = length;
                            }
                            i2--;
                            j2 = j9;
                        }
                        long j11 = j2;
                        if (j7 != j11 && j8 != j11 && j5 != j11 && j6 != j11) {
                            tw3Var = new tw3(j5, j6, ws0Var.b, j7, j8);
                            this.g = tw3Var;
                            if (tw3Var != null) {
                                this.f = tw3Var.d;
                            }
                        }
                    }
                }
                tw3Var = null;
                this.g = tw3Var;
                if (tw3Var != null) {
                }
            }
        } else {
            ys1Var.k(this.e);
        }
        this.c = (byte) 0;
        return 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
        fx3 fx3Var = this.j;
        if (fx3Var != null) {
            fx3Var.getClass();
        }
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            fx3 fx3Var = this.j;
            fx3Var.getClass();
            fx3Var.seek(j, j2);
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        String v;
        sr4 sr4Var = this.a;
        sr4Var.K(2);
        ys1Var.a(0, 2, sr4Var.a);
        if (sr4Var.H() == 65496) {
            while (true) {
                sr4Var.K(2);
                ys1Var.a(0, 2, sr4Var.a);
                int H = sr4Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                sr4Var.K(2);
                ys1Var.a(0, 2, sr4Var.a);
                int H2 = sr4Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    ys1Var.h(H2);
                } else {
                    sr4Var.K(H2);
                    ys1Var.a(0, H2, sr4Var.a);
                    if (Objects.equals(sr4Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = sr4Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(xm7.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
