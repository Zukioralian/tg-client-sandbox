package org.telegram.ui.Opexgram;
import java.util.List;

public final class ps implements xs1 {
    public final /* synthetic */ byte a;
    public final sr4 b;
    public final zv5 c;

    public ps(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new sr4(4);
                this.c = new zv5(-1, -1, "image/webp");
                break;
            default:
                this.b = new sr4(4);
                this.c = new zv5(-1, -1, "image/avif");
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
        zv5 zv5Var = this.c;
        switch (b) {
            case 0:
                zv5Var.init(zs1Var);
                break;
            default:
                zv5Var.init(zs1Var);
                break;
        }
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        byte b = this.a;
        zv5 zv5Var = this.c;
        switch (b) {
        }
        return zv5Var.read(ys1Var, zy4Var);
    }

    @Override // xs1
    public final void release() {
        byte b = this.a;
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        byte b = this.a;
        zv5 zv5Var = this.c;
        switch (b) {
            case 0:
                zv5Var.seek(j, j2);
                break;
            default:
                zv5Var.seek(j, j2);
                break;
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        try {
        byte b = this.a;
        sr4 sr4Var = this.b;
        switch (b) {
            case 0:
                ys1Var.h(4);
                sr4Var.K(4);
                ys1Var.a(0, 4, sr4Var.a);
                if (sr4Var.C() == 1718909296) {
                    sr4Var.K(4);
                    ys1Var.a(0, 4, sr4Var.a);
                    if (sr4Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                sr4Var.K(4);
                ys1Var.a(0, 4, sr4Var.a);
                if (sr4Var.C() == 1380533830) {
                    ys1Var.h(4);
                    sr4Var.K(4);
                    ys1Var.a(0, 4, sr4Var.a);
                    if (sr4Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    private final void a() {
    }

    private final void b() {
    }
}
