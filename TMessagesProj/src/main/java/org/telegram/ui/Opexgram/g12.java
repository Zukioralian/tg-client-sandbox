package org.telegram.ui.Opexgram;

public abstract class g12 implements fm6 {
    private final fm6 trackOutput;

    public g12(fm6 fm6Var) {
        this.trackOutput = fm6Var;
    }

    @Override // fm6
    public void durationUs(long j) {
        this.trackOutput.durationUs(j);
    }

    @Override // fm6
    public void format(t02 t02Var) {
        this.trackOutput.format(t02Var);
    }

    @Override // fm6
    public int sampleData(j81 j81Var, int i, boolean z) throws java.io.IOException {
        return this.trackOutput.sampleData(j81Var, i, z);
    }

    @Override // fm6
    public void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
        this.trackOutput.sampleMetadata(j, i, i2, i3, em6Var);
    }

    @Override // fm6
    public void sampleData(sr4 sr4Var, int i) {
        this.trackOutput.sampleData(sr4Var, i);
    }

    @Override // fm6
    public int sampleData(j81 j81Var, int i, boolean z, int i2) throws java.io.IOException {
        return this.trackOutput.sampleData(j81Var, i, z, i2);
    }

    @Override // fm6
    public void sampleData(sr4 sr4Var, int i, int i2) {
        this.trackOutput.sampleData(sr4Var, i, i2);
    }
}
