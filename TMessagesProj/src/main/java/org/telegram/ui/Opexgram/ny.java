package org.telegram.ui.Opexgram;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class ny implements xs1 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ny(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zv5(35152, 2, "image/png");
                break;
            default:
                this.b = new zv5(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // xs1
    public final List getSniffFailureDetails() {
        byte b = this.a;
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        byte b = this.a;
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zv5) obj).init(zs1Var);
                break;
            case 1:
                ((zv5) obj).init(zs1Var);
                break;
            default:
                fm6 track = zs1Var.track(0, 3);
                zs1Var.seekMap(new ks(-9223372036854775807L));
                zs1Var.endTracks();
                t02 t02Var = (t02) obj;
                s02 a = t02Var.a();
                a.s = ev3.n("text/x-unknown");
                a.k = t02Var.t;
                s47.q(a, track);
                break;
        }
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (ys1Var.skip(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1) {
                }
                break;
        }
        return ((zv5) obj).read(ys1Var, zy4Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
        byte b = this.a;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zv5) obj).seek(j, j2);
                break;
            case 1:
                ((zv5) obj).seek(j, j2);
                break;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((zv5) obj).sniff(ys1Var);
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    public ny(t02 t02Var) {
        this.a = (byte) 2;
        this.b = t02Var;
    }

    private final void d(long j, long j2) {
    }
}
