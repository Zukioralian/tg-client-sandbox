package org.telegram.ui.Opexgram;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class qe2 implements xs1 {
    public zs1 b;
    public ys1 c;
    public ws0 d;
    public fx3 e;
    public int g;
    public long h;
    public int i;
    public final sr4 a = new sr4(16);
    public long j = -1;
    public byte f = 0;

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

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                sr4 sr4Var = this.a;
                if (i == 0) {
                    if (!ys1Var.c(sr4Var.a, 0, 8, true)) {
                        zs1 zs1Var = this.b;
                        zs1Var.getClass();
                        zs1Var.endTracks();
                        this.b.seekMap(new ks(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    sr4Var.N(0);
                    this.h = sr4Var.C();
                    this.g = sr4Var.m();
                }
                if (this.h == 1) {
                    ys1Var.readFully(sr4Var.a, 8, 8);
                    this.i += 8;
                    this.h = sr4Var.G();
                }
                if (this.g == 1836086884) {
                    long position = ys1Var.getPosition();
                    this.j = position;
                    long j = this.i;
                    tw3 tw3Var = new tw3(0L, position - j, -9223372036854775807L, position, this.h - j);
                    zs1 zs1Var2 = this.b;
                    zs1Var2.getClass();
                    fm6 track = zs1Var2.track(ConnectionsManager.RequestFlagDoNotWaitFloodWait, 4);
                    s02 s02Var = new s02();
                    s02Var.r = ev3.n("image/heic");
                    s02Var.l = new tu3(tw3Var);
                    s47.q(s02Var, track);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ys1Var.k((int) (this.h - this.i));
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        le6.d();
                        return 0;
                    }
                    if (this.d == null || ys1Var != this.c) {
                        this.c = ys1Var;
                        this.d = new ws0(ys1Var, this.j);
                    }
                    fx3 fx3Var = this.e;
                    fx3Var.getClass();
                    int read = fx3Var.read(this.d, zy4Var);
                    if (read == 1) {
                        zy4Var.a += this.j;
                    }
                    return read;
                }
                if (this.e == null) {
                    this.e = new fx3(ua6.B, 8);
                }
                ws0 ws0Var = new ws0(ys1Var, this.j);
                this.d = ws0Var;
                if (this.e.sniff(ws0Var)) {
                    fx3 fx3Var2 = this.e;
                    long j2 = this.j;
                    zs1 zs1Var3 = this.b;
                    zs1Var3.getClass();
                    fx3Var2.init(new ws0(j2, zs1Var3, (byte) 5));
                    this.f = (byte) 3;
                } else {
                    zs1 zs1Var4 = this.b;
                    zs1Var4.getClass();
                    zs1Var4.endTracks();
                    this.b.seekMap(new ks(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
        fx3 fx3Var = this.e;
        if (fx3Var != null) {
            fx3Var.getClass();
            this.e = null;
        }
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                fx3 fx3Var = this.e;
                fx3Var.getClass();
                fx3Var.seek(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        return ep8.a(ys1Var, true);
    }
}
