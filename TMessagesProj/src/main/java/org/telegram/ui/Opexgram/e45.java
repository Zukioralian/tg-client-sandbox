package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicBoolean;

public final class e45 extends g12 {
    public final gj5 a;
    public final wj1 b;
    public final AtomicBoolean c;

    public e45(gj5 gj5Var) {
        super(gj5Var);
        this.a = gj5Var;
        this.b = new wj1();
        this.c = new AtomicBoolean(false);
    }

    public final fm6 a() {
        return this.c.get() ? this.b : this.a;
    }

    @Override // g12, fm6
    public final int sampleData(j81 j81Var, int i, boolean z) throws java.io.IOException {
        return a().sampleData(j81Var, i, z);
    }

    @Override // g12, fm6
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        a().sampleMetadata(j, i, i2, i3, em6Var);
    }

    @Override // g12, fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) throws java.io.IOException {
        return a().sampleData(j81Var, i, z, i2);
    }

    @Override // g12, fm6
    public final void sampleData(sr4 sr4Var, int i) {
        a().sampleData(sr4Var, i);
    }

    @Override // g12, fm6
    public final void sampleData(sr4 sr4Var, int i, int i2) {
        a().sampleData(sr4Var, i, i2);
    }
}
