package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class al implements o83 {
    public final MediaCodec a;
    public final el b;
    public final q83 c;
    public final s33 d;
    public boolean e;
    public byte f = 0;

    public al(MediaCodec mediaCodec, HandlerThread handlerThread, q83 q83Var, s33 s33Var) {
        this.a = mediaCodec;
        this.b = new el(handlerThread);
        this.c = q83Var;
        this.d = s33Var;
    }

    public static String o(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // o83
    public final void a(int i, h61 h61Var, long j, int i2) {
        this.c.a(i, h61Var, j, i2);
    }

    @Override // o83
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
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
        this.c.d();
        el elVar = this.b;
        synchronized (elVar.a) {
            elVar.b();
            int i = -1;
            if (elVar.l > 0 || elVar.m) {
                return -1;
            }
            fu fuVar = elVar.d;
            int i2 = fuVar.a;
            int i3 = fuVar.b;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = ((int[]) fuVar.d)[i2];
                fuVar.a = (i2 + 1) & fuVar.c;
            }
            return i;
        }
    }

    @Override // o83
    public final void flush() {
        this.c.flush();
        this.a.flush();
        el elVar = this.b;
        synchronized (elVar.a) {
            elVar.l++;
            Handler handler = elVar.c;
            String str = et6.a;
            handler.post(new p((Object) elVar, (byte) 21));
        }
        this.a.start();
    }

    @Override // o83
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        this.c.d();
        el elVar = this.b;
        synchronized (elVar.a) {
            elVar.b();
            if (elVar.l > 0 || elVar.m) {
                return -1;
            }
            fu fuVar = elVar.e;
            int i = fuVar.a;
            int i2 = fuVar.b;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = ((int[]) fuVar.d)[i];
            fuVar.a = (i + 1) & fuVar.c;
            if (i3 >= 0) {
                elVar.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) elVar.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                elVar.h = (MediaFormat) elVar.g.remove();
            }
            return i3;
        }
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
        MediaFormat mediaFormat;
        el elVar = this.b;
        synchronized (elVar.a) {
            mediaFormat = elVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // o83
    public final void h(xf6 xf6Var) {
        el elVar = this.b;
        synchronized (elVar.a) {
            elVar.b();
            this.c.d();
            xf6Var.run();
        }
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
        this.a.setOnFrameRenderedListener(new xk(this, g93Var, (byte) 0), handler);
    }

    @Override // o83
    public final boolean m(w72 w72Var) {
        el elVar = this.b;
        synchronized (elVar.a) {
            elVar.o = w72Var;
        }
        return true;
    }

    @Override // o83
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        s33 s33Var;
        el elVar = this.b;
        HandlerThread handlerThread = elVar.b;
        wy8.p(elVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(elVar, handler);
        elVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (s33Var = this.d) != null) {
            s33Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0051, code lost:

        if (r1 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:

        r1.c(r7.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x007f, code lost:

        if (r1 != null) goto L51;
     */
    @Override // o83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        s33 s33Var;
        s33 s33Var2;
        s33 s33Var3;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                el elVar = this.b;
                synchronized (elVar.a) {
                    try {
                        elVar.m = true;
                        elVar.b.quit();
                        elVar.a();
                    } finally {
                    }
                }
            }
            this.f = (byte) 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
                if (i >= 35 && (s33Var3 = this.d) != null) {
                    s33Var3.c(this.a);
                }
                this.a.release();
                this.e = true;
            } catch (Throwable th) {
                th = th;
                if (Build.VERSION.SDK_INT >= 35) {
                    s33Var = this.d;
                }
                this.a.release();
                this.e = true;
                throw th;
            }
        } catch (Throwable th2) {
            if (!this.e) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                    if (i2 >= 35 && (s33Var2 = this.d) != null) {
                        s33Var2.c(this.a);
                    }
                    this.a.release();
                    this.e = true;
                } catch (Throwable th3) {
                    th = th3;
                    if (Build.VERSION.SDK_INT >= 35) {
                        s33Var = this.d;
                    }
                    this.a.release();
                    this.e = true;
                    throw th;
                }
            }
            throw th2;
        }
    }

    @Override // o83
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
