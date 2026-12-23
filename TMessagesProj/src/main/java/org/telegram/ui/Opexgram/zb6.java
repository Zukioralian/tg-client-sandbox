package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class zb6 implements o83 {
    public final MediaCodec a;
    public final s33 b;

    public zb6(MediaCodec mediaCodec, s33 s33Var) {
        this.a = mediaCodec;
        this.b = s33Var;
        if (Build.VERSION.SDK_INT < 35 || s33Var == null) {
            return;
        }
        s33Var.a(mediaCodec);
    }

    @Override // o83
    public final void a(int i, h61 h61Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, h61Var.i, j, i2);
    }

    @Override // o83
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // o83
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // o83
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // o83
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // o83
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // o83
    public final void flush() {
        this.a.flush();
    }

    @Override // o83
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // o83
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // o83
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // o83
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // o83
    public final <E extends Exception> void h(xf6<E> xf6Var) throws E {
        xf6Var.run();
    }

    @Override // o83
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // o83
    public final void j(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // o83
    public final void k(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // o83
    public final void l(g93 g93Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new xk(this, g93Var, (byte) 1), handler);
    }

    @Override // o83
    public final boolean m(w72 w72Var) {
        return false;
    }

    @Override // o83
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // o83
    public final void release() {
        s33 s33Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && s33Var != null) {
                s33Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && s33Var != null) {
                s33Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // o83
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
