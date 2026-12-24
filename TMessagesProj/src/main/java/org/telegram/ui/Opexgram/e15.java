package org.telegram.ui.Opexgram;

/* loaded from: classes.dex */
public final class e15 extends vx5 {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public e15(long j, long j2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long d(long j, sr4 sr4Var) {
        long A = sr4Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | sr4Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // org.telegram.ui.Opexgram.vx5
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return x93.i(this.c, " }", sb);
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return x93.i(this.c, " }", sb2);
        }
    }
}
