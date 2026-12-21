package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

public final class cj5 {
    public final di a;
    public final int b;
    public final sr4 c;
    public t30 d;
    public t30 e;
    public t30 f;
    public long g;

    public cj5(di diVar) {
        this.a = diVar;
        synchronized (diVar) {
            fu fuVar = ((dd1) diVar.d).c;
        }
        this.b = ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait;
        this.c = new sr4(32);
        t30 t30Var = new t30(0L, ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait);
        this.d = t30Var;
        this.e = t30Var;
        this.f = t30Var;
    }

    public static t30 d(t30 t30Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= t30Var.b) {
            t30Var = (t30) t30Var.d;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (t30Var.b - j));
            tc tcVar = (tc) t30Var.c;
            byteBuffer.put(tcVar.a, ((int) (j - t30Var.a)) + tcVar.b, min);
            i -= min;
            j += min;
            if (j == t30Var.b) {
                t30Var = (t30) t30Var.d;
            }
        }
        return t30Var;
    }

    public static t30 e(t30 t30Var, long j, byte[] bArr, int i) {
        while (j >= t30Var.b) {
            t30Var = (t30) t30Var.d;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (t30Var.b - j));
            tc tcVar = (tc) t30Var.c;
            System.arraycopy(tcVar.a, ((int) (j - t30Var.a)) + tcVar.b, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == t30Var.b) {
                t30Var = (t30) t30Var.d;
            }
        }
        return t30Var;
    }

    public static t30 f(t30 t30Var, la1 la1Var, va0 va0Var, sr4 sr4Var) {
        if (la1Var.getFlag(1073741824)) {
            long j = va0Var.b;
            int i = 1;
            sr4Var.K(1);
            t30 e = e(t30Var, j, sr4Var.a, 1);
            long j2 = j + 1;
            byte b = sr4Var.a[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            h61 h61Var = la1Var.b;
            byte[] bArr = h61Var.a;
            if (bArr == null) {
                h61Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            t30Var = e(e, j2, h61Var.a, i2);
            long j3 = j2 + i2;
            if (z) {
                sr4Var.K(2);
                t30Var = e(t30Var, j3, sr4Var.a, 2);
                j3 += 2;
                i = sr4Var.H();
            }
            int[] iArr = h61Var.d;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = h61Var.e;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                sr4Var.K(i3);
                t30Var = e(t30Var, j3, sr4Var.a, i3);
                j3 += i3;
                sr4Var.N(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = sr4Var.H();
                    iArr2[i4] = sr4Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = va0Var.a - ((int) (j3 - va0Var.b));
            }
            em6 em6Var = (em6) va0Var.c;
            String str = et6.a;
            byte[] bArr2 = em6Var.b;
            byte[] bArr3 = h61Var.a;
            byte b2 = em6Var.a;
            int i5 = em6Var.c;
            int i6 = em6Var.d;
            h61Var.f = i;
            h61Var.d = iArr;
            h61Var.e = iArr2;
            h61Var.b = bArr2;
            h61Var.a = bArr3;
            h61Var.c = b2;
            h61Var.g = i5;
            h61Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = h61Var.i;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = b2;
            if (Build.VERSION.SDK_INT >= 24) {
                g61 g61Var = h61Var.j;
                g61Var.getClass();
                g61Var.a(i5, i6);
            }
            long j4 = va0Var.b;
            int i7 = (int) (j3 - j4);
            va0Var.b = j4 + i7;
            va0Var.a -= i7;
        }
        if (!la1Var.hasSupplementalData()) {
            la1Var.b(va0Var.a);
            return d(t30Var, va0Var.b, la1Var.c, va0Var.a);
        }
        sr4Var.K(4);
        t30 e2 = e(t30Var, va0Var.b, sr4Var.a, 4);
        int E = sr4Var.E();
        va0Var.b += 4;
        va0Var.a -= 4;
        la1Var.b(E);
        t30 d = d(e2, va0Var.b, la1Var.c, E);
        va0Var.b += E;
        int i8 = va0Var.a - E;
        va0Var.a = i8;
        ByteBuffer byteBuffer = la1Var.f;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            la1Var.f = ByteBuffer.allocate(i8);
        } else {
            la1Var.f.clear();
        }
        return d(d, va0Var.b, la1Var.f, va0Var.a);
    }

    public final void a(t30 t30Var) {
        if (((tc) t30Var.c) == null) {
            return;
        }
        di diVar = this.a;
        synchronized (diVar) {
            ((dd1) diVar.d).c.A(t30Var);
            t30 t30Var2 = t30Var;
            while (t30Var2 != null) {
                tc tcVar = (tc) t30Var2.c;
                tcVar.getClass();
                diVar.R(tcVar);
                t30Var2 = (t30) t30Var2.d;
                if (t30Var2 == null || ((tc) t30Var2.c) == null) {
                    t30Var2 = null;
                }
            }
        }
        t30Var.c = null;
        t30Var.d = null;
    }

    public final void b(long j) {
        t30 t30Var;
        if (j != -1) {
            while (true) {
                t30Var = this.d;
                if (j < t30Var.b) {
                    break;
                }
                di diVar = this.a;
                tc tcVar = (tc) t30Var.c;
                synchronized (diVar) {
                    ((dd1) diVar.d).c.z(tcVar);
                    diVar.R(tcVar);
                }
                t30 t30Var2 = this.d;
                t30Var2.c = null;
                t30 t30Var3 = (t30) t30Var2.d;
                t30Var2.d = null;
                this.d = t30Var3;
            }
            if (this.e.a < t30Var.a) {
                this.e = t30Var;
            }
        }
    }

    public final int c(int i) {
        tc b;
        t30 t30Var = this.f;
        if (((tc) t30Var.c) == null) {
            di diVar = this.a;
            synchronized (diVar) {
                b = ((dd1) diVar.d).c.b();
                ((HashMap) diVar.b).put(b, (ey4) diVar.c);
                cd1 cd1Var = (cd1) ((dd1) diVar.d).o.get((ey4) diVar.c);
                if (cd1Var != null) {
                    cd1Var.a();
                }
            }
            t30 t30Var2 = new t30(this.f.b, this.b);
            t30Var.c = b;
            t30Var.d = t30Var2;
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }
}
