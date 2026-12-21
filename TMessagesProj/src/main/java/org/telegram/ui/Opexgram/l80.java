package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class l80 extends dv {
    public final la1 a;
    public final sr4 b;
    public tr1 c;
    public long d;

    public l80() {
        super(6);
        this.a = new la1(1, 0);
        this.b = new sr4();
    }

    @Override // cc5, ec5
    public final String getName() {
        return "CameraMotionRenderer";
    }

    @Override // dv, hy4
    public final void handleMessage(int i, Object obj) {
        if (i == 8) {
            this.c = (tr1) obj;
        }
    }

    @Override // cc5
    public final boolean isReady() {
        return true;
    }

    @Override // dv
    public final void onDisabled() {
        tr1 tr1Var = this.c;
        if (tr1Var != null) {
            tr1Var.b();
        }
    }

    @Override // dv
    public final void onPositionReset(long j, boolean z, boolean z2) {
        this.d = Long.MIN_VALUE;
        tr1 tr1Var = this.c;
        if (tr1Var != null) {
            tr1Var.b();
        }
    }

    @Override // cc5
    public final void render(long j, long j2) {
        float[] fArr;
        while (!hasReadStreamToEnd() && this.d < 100000 + j) {
            la1 la1Var = this.a;
            la1Var.clear();
            if (readSource(getFormatHolder(), la1Var, 0) != -4 || la1Var.isEndOfStream()) {
                return;
            }
            long j3 = la1Var.e;
            this.d = j3;
            boolean z = j3 < getLastResetPositionUs();
            if (this.c != null && !z) {
                la1Var.c();
                ByteBuffer byteBuffer = la1Var.c;
                String str = et6.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    sr4 sr4Var = this.b;
                    sr4Var.L(limit, array);
                    sr4Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(sr4Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    tr1 tr1Var = this.c;
                    getStreamOffsetUs();
                    tr1Var.a();
                }
            }
        }
    }

    @Override // ec5
    public final int supportsFormat(t02 t02Var) {
        return "application/x-camera-motion".equals(t02Var.t) ? of4.a(4, 0, 0, 0) : of4.a(0, 0, 0, 0);
    }
}
