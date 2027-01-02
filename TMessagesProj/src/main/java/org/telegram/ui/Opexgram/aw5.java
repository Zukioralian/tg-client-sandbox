package org.telegram.ui.Opexgram;
import org.telegram.tgnet.ConnectionsManager;

public final class aw5 extends zu {
    public final int w;
    public final t02 x;
    public long y;
    public boolean z;

    public aw5(s81 s81Var, y81 y81Var, t02 t02Var, int i, Object obj, long j, long j2, long j3, int i2, t02 t02Var2) {
        super(s81Var, y81Var, t02Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.w = i2;
        this.x = t02Var2;
    }

    @Override // j83
    public final boolean b() {
        return this.z;
    }

    @Override // qy2
    public final void load() {
        try {
        y56 y56Var = this.n;
        ni3 ni3Var = this.t;
        ni3Var.getClass();
        int i = 0;
        for (gj5 gj5Var : (gj5[]) ni3Var.c) {
            if (gj5Var.I != 0) {
                gj5Var.I = 0L;
                gj5Var.C = true;
            }
        }
        fm6 L = ni3Var.L(this.w);
        L.format(this.x);
        try {
            long open = y56Var.open(this.b.b(this.y));
            if (open != -1) {
                open += this.y;
            }
            bc1 bc1Var = new bc1(y56Var, this.y, open);
            while (true) {
                long j = this.y;
                if (i == -1) {
                    L.sampleMetadata(this.h, 1, (int) j, 0, null);
                    q38.a(y56Var);
                    this.z = true;
                    return;
                }
                this.y = j + i;
                i = L.sampleData((j81) bc1Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            q38.a(y56Var);
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // qy2
    public final void j() {
    }
}
