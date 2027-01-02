package org.telegram.ui.Opexgram;
import android.util.Pair;
import java.util.List;

public final class re2 implements xs1 {
    public final /* synthetic */ byte a;
    public final zv5 b;
    public zs1 c;
    public xs1 d;
    public Pair e;
    public final xs1 f;

    public re2(int i, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new zv5(65496, 2, "image/jpeg");
                this.f = (i & 1) == 0 ? new hp2() : null;
                break;
            default:
                this.b = new zv5(-1, -1, "image/heif");
                this.f = (i & 1) != 0 ? null : new qe2();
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
        zv5 zv5Var = this.b;
        xs1 xs1Var = this.f;
        switch (b) {
            case 0:
                this.c = zs1Var;
                if (((qe2) xs1Var) == null) {
                    this.d = zv5Var;
                    zv5Var.init(zs1Var);
                    break;
                }
                break;
            default:
                this.c = zs1Var;
                if (((hp2) xs1Var) == null) {
                    this.d = zv5Var;
                    zv5Var.init(zs1Var);
                    break;
                }
                break;
        }
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) {
        try {
        byte b = this.a;
        xs1 xs1Var = this.b;
        xs1 xs1Var2 = this.f;
        switch (b) {
            case 0:
                xs1 xs1Var3 = this.d;
                if (xs1Var3 == null) {
                    xs1 xs1Var4 = (qe2) xs1Var2;
                    wy8.p(xs1Var3 == null);
                    xs1Var4.getClass();
                    if (ep8.a(ys1Var, true)) {
                        xs1Var = xs1Var4;
                    }
                    this.d = xs1Var;
                    ys1Var.j();
                    Pair pair = this.e;
                    if (pair != null) {
                        this.d.seek(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    xs1 xs1Var5 = this.d;
                    zs1 zs1Var = this.c;
                    zs1Var.getClass();
                    xs1Var5.init(zs1Var);
                }
                break;
            default:
                xs1 xs1Var6 = this.d;
                if (xs1Var6 == null) {
                    xs1 xs1Var7 = (hp2) xs1Var2;
                    wy8.p(xs1Var6 == null);
                    xs1Var7.getClass();
                    if (xs1Var7.sniff(ys1Var)) {
                        xs1Var = xs1Var7;
                    }
                    this.d = xs1Var;
                    ys1Var.j();
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        this.d.seek(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    xs1 xs1Var8 = this.d;
                    zs1 zs1Var2 = this.c;
                    zs1Var2.getClass();
                    xs1Var8.init(zs1Var2);
                }
                break;
        }
        return this.d.read(ys1Var, zy4Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // xs1
    public final void release() {
        byte b = this.a;
        xs1 xs1Var = this.f;
        switch (b) {
            case 0:
                qe2 qe2Var = (qe2) xs1Var;
                if (qe2Var != null) {
                    qe2Var.release();
                    break;
                }
                break;
            default:
                hp2 hp2Var = (hp2) xs1Var;
                if (hp2Var != null) {
                    hp2Var.release();
                    break;
                }
                break;
        }
    }

    @Override // xs1
    public final void seek(long j, long j2) {
        switch (this.a) {
            case 0:
                xs1 xs1Var = this.d;
                if (xs1Var == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    xs1Var.seek(j, j2);
                    break;
                }
            default:
                xs1 xs1Var2 = this.d;
                if (xs1Var2 == null) {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    xs1Var2.seek(j, j2);
                    break;
                }
        }
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) {
        byte b = this.a;
        xs1 xs1Var = this.f;
        switch (b) {
            case 0:
                if (((qe2) xs1Var) != null && ep8.a(ys1Var, true)) {
                    return true;
                }
                ys1Var.j();
                return ep8.a(ys1Var, false);
            default:
                hp2 hp2Var = (hp2) xs1Var;
                if (hp2Var != null && hp2Var.sniff(ys1Var)) {
                    return true;
                }
                ys1Var.j();
                return this.b.sniff(ys1Var);
        }
    }
}
