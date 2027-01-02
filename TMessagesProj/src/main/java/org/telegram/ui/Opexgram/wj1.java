package org.telegram.ui.Opexgram;
import java.io.EOFException;

public final class wj1 implements fm6 {
    public final byte[] a = new byte[4096];

    @Override // fm6
    public final void durationUs(long j) {
    }

    @Override // fm6
    public final int sampleData(j81 j81Var, int i, boolean z, int i2) {
        try {
        byte[] bArr = this.a;
        int read = j81Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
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
        sr4Var.O(i);
    }

    @Override // fm6
    public final void format(t02 t02Var) {
    }

    @Override // fm6
    public final void sampleMetadata(long j, int i, int i2, int i3, em6 em6Var) {
    }
}
