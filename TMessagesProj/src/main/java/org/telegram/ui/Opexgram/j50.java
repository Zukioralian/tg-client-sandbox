package org.telegram.ui.Opexgram;

public final class j50 implements fm6 {
    public final int a;
    public final t02 b;
    public final wj1 c = new wj1();
    public t02 d;
    public fm6 e;
    public long f;

    public j50(int i, int i2, t02 t02Var) {
        this.a = i2;
        this.b = t02Var;
    }

    @Override // fm6
    public final void durationUs(long j) {
    }

    @Override // fm6
    public final void format(t02 t02Var) {
        t02 t02Var2 = this.b;
        if (t02Var2 != null) {
            t02Var = t02Var.d(t02Var2);
        }
        this.d = t02Var;
        fm6 fm6Var = this.e;
        String str = et6.a;
        fm6Var.format(t02Var);
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) {
        try {
        fm6 fm6Var = this.e;
        String str = et6.a;
        return fm6Var.sampleData(j81Var, i, z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fm6
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        fm6 fm6Var = this.e;
        String str = et6.a;
        fm6Var.sampleMetadata(j, i, i2, i3, em6Var);
    }

    @Override // fm6
    public final /* synthetic */ void sampleData(sr4 sr4Var, int i) {
        rq5.g(this, sr4Var, i);
    }

    @Override // fm6
    public final /* synthetic */ int sampleData(j81 j81Var, int i, boolean z) {
        try {
        return rq5.f(this, j81Var, i, z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        fm6 fm6Var = this.e;
        String str = et6.a;
        fm6Var.sampleData(sr4Var, i);
    }
}
