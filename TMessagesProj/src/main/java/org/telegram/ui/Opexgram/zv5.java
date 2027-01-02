package org.telegram.ui.Opexgram;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class zv5 implements xs1 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public zs1 f;
    public fm6 g;

    public zv5(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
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
        fm6 track = zs1Var.track(ConnectionsManager.RequestFlagDoNotWaitFloodWait, 4);
        this.g = track;
        s02 s02Var = new s02();
        String str = this.c;
        s02Var.r = ev3.n(str);
        s02Var.s = ev3.n(str);
        s47.q(s02Var, track);
        this.f.endTracks();
        this.f.seekMap(new bw5());
        this.e = (byte) 1;
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            le6.d();
            return 0;
        }
        fm6 fm6Var = this.g;
        fm6Var.getClass();
        int sampleData = fm6Var.sampleData((j81) ys1Var, ConnectionsManager.RequestFlagDoNotWaitFloodWait, true);
        if (sampleData != -1) {
            this.d += sampleData;
            return 0;
        }
        this.e = (byte) 2;
        this.g.sampleMetadata(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void seek(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        int i = this.b;
        int i2 = this.a;
        wy8.p((i2 == -1 || i == -1) ? false : true);
        sr4 sr4Var = new sr4(i);
        ys1Var.a(0, i, sr4Var.a);
        return sr4Var.H() == i2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
    }
}
