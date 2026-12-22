package org.telegram.ui.Opexgram;
import android.os.Handler;

public final class by4 implements fm6 {
    public final gj5 a;
    public final v02 b = new v02();
    public final vu3 c = new vu3();
    public long d = -9223372036854775807L;
    public final /* synthetic */ cy4 e;

    public by4(cy4 cy4Var, di diVar) {
        this.e = cy4Var;
        this.a = new gj5(diVar, null, null);
    }

    @Override // fm6
    public final void durationUs(long j) {
    }

    @Override // fm6
    public final void format(t02 t02Var) {
        this.a.format(t02Var);
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) {
        return this.a.sampleData(j81Var, i, z, 0);
    }

    @Override // fm6
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        long c;
        long j2;
        this.a.sampleMetadata(j, i, i2, i3, em6Var);
        while (this.a.t(false)) {
            vu3 vu3Var = this.c;
            vu3Var.clear();
            if (this.a.y(this.b, vu3Var, 0, false) == -4) {
                vu3Var.c();
            } else {
                vu3Var = null;
            }
            if (vu3Var != null) {
                long j3 = vu3Var.e;
                tu3 a = this.e.c.a(vu3Var);
                if (a != null) {
                    jq1 jq1Var = (jq1) a.a[0];
                    String str = jq1Var.a;
                    String str2 = jq1Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j2 = et6.W(et6.r(jq1Var.e));
                        } catch (wr4 unused) {
                            j2 = -9223372036854775807L;
                        }
                        if (j2 != -9223372036854775807L) {
                            ay4 ay4Var = new ay4(j3, j2);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, ay4Var));
                        }
                    }
                }
            }
        }
        gj5 gj5Var = this.a;
        cj5 cj5Var = gj5Var.a;
        synchronized (gj5Var) {
            int i4 = gj5Var.s;
            c = i4 == 0 ? -1L : gj5Var.c(i4);
        }
        cj5Var.b(c);
    }

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i) {
        sampleData(sr4Var, i, 0);
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z) {
        return sampleData(j81Var, i, z, 0);
    }

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        this.a.sampleData(sr4Var, i, 0);
    }
}
