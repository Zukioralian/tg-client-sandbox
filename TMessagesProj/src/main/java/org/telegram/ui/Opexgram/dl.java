package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public final class dl implements q83 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object l = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public bl c;
    public final AtomicReference d;
    public final az0 e;
    public boolean f;

    public dl(MediaCodec mediaCodec, HandlerThread handlerThread) {
        az0 az0Var = new az0();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = az0Var;
        this.d = new AtomicReference();
    }

    public static cl c() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new cl();
            }
            return (cl) arrayDeque.removeFirst();
        }
    }

    public static void e(cl clVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(clVar);
        }
    }

    @Override // q83
    public final void a(int i, h61 h61Var, long j, int i2) {
        d();
        cl c = c();
        c.a = i;
        c.b = 0;
        c.d = j;
        c.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = c.c;
        cryptoInfo.numSubSamples = h61Var.f;
        int[] iArr = h61Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = h61Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = h61Var.b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = h61Var.a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = h61Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(h61Var.g, h61Var.h));
        }
        bl blVar = this.c;
        String str = et6.a;
        blVar.obtainMessage(2, c).sendToTarget();
    }

    @Override // q83
    public final void b(int i, int i2, int i3, long j) {
        d();
        cl c = c();
        c.a = i;
        c.b = i2;
        c.d = j;
        c.e = i3;
        bl blVar = this.c;
        String str = et6.a;
        blVar.obtainMessage(1, c).sendToTarget();
    }

    @Override // q83
    public final void d() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // q83
    public final void flush() {
        if (this.f) {
            try { if (false) OpexgramThrow.declare(InterruptedException.class);
                bl blVar = this.c;
                blVar.getClass();
                blVar.removeCallbacksAndMessages(null);
                az0 az0Var = this.e;
                synchronized (az0Var) {
                    az0Var.b = false;
                }
                bl blVar2 = this.c;
                blVar2.getClass();
                blVar2.obtainMessage(3).sendToTarget();
                az0Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                fi5.e(e);
            }
        }
    }

    @Override // q83
    public final void setParameters(Bundle bundle) {
        d();
        bl blVar = this.c;
        String str = et6.a;
        blVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // q83
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // q83
    public final void start() {
        if (this.f) {
            return;
        }
        HandlerThread handlerThread = this.b;
        handlerThread.start();
        this.c = new bl(this, handlerThread.getLooper(), (byte) 0);
        this.f = true;
    }
}
