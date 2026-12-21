package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class zu3 extends dv implements Handler.Callback {
    public final wv3 a;
    public final yu3 b;
    public final Handler c;
    public final vu3 d;
    public v09 e;
    public boolean f;
    public boolean h;
    public long l;
    public tu3 n;
    public long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu3(yu3 yu3Var, Looper looper) {
        super(5);
        Handler handler;
        wv3 wv3Var = wv3.c;
        yu3Var.getClass();
        this.b = yu3Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = et6.a;
            handler = new Handler(looper, this);
        }
        this.c = handler;
        this.a = wv3Var;
        this.d = new vu3();
        this.p = -9223372036854775807L;
    }

    public final void d(tu3 tu3Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            su3[] su3VarArr = tu3Var.a;
            if (i >= su3VarArr.length) {
                return;
            }
            t02 a = su3VarArr[i].a();
            if (a != null) {
                wv3 wv3Var = this.a;
                if (wv3Var.p(a)) {
                    v09 m = wv3Var.m(a);
                    byte[] c = su3VarArr[i].c();
                    c.getClass();
                    vu3 vu3Var = this.d;
                    vu3Var.clear();
                    vu3Var.b(c.length);
                    ByteBuffer byteBuffer = vu3Var.c;
                    String str = et6.a;
                    byteBuffer.put(c);
                    vu3Var.c();
                    tu3 a2 = m.a(vu3Var);
                    if (a2 != null) {
                        d(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(su3VarArr[i]);
            i++;
        }
    }

    public final long e(long j) {
        wy8.p(j != -9223372036854775807L);
        wy8.p(this.p != -9223372036854775807L);
        return j - this.p;
    }

    public final void f(tu3 tu3Var) {
        sr1 sr1Var = (sr1) this.b;
        xr1 xr1Var = sr1Var.a;
        he3 he3Var = xr1Var.o0;
        ox2 ox2Var = xr1Var.m;
        fe3 a = he3Var.a();
        int i = 0;
        while (true) {
            su3[] su3VarArr = tu3Var.a;
            if (i >= su3VarArr.length) {
                break;
            }
            su3VarArr[i].b(a);
            i++;
        }
        xr1Var.o0 = new he3(a);
        he3 K0 = xr1Var.K0();
        if (!K0.equals(xr1Var.Q)) {
            xr1Var.Q = K0;
            ox2Var.c(14, new rr1(sr1Var, (byte) 1));
        }
        ox2Var.c(28, new rr1(tu3Var, (byte) 2));
        ox2Var.b();
    }

    @Override // cc5, ec5
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            f((tu3) message.obj);
            return true;
        }
        le6.d();
        return false;
    }

    @Override // dv, cc5
    public final boolean isEnded() {
        return this.h;
    }

    @Override // cc5
    public final boolean isReady() {
        return true;
    }

    @Override // dv
    public final void onDisabled() {
        this.n = null;
        this.e = null;
        this.p = -9223372036854775807L;
    }

    @Override // dv
    public final void onPositionReset(long j, boolean z, boolean z2) {
        this.n = null;
        this.f = false;
        this.h = false;
    }

    @Override // dv
    public final void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        this.e = this.a.m(t02VarArr[0]);
        tu3 tu3Var = this.n;
        if (tu3Var != null) {
            long j3 = tu3Var.b;
            long j4 = (this.p + j3) - j2;
            if (j3 != j4) {
                tu3Var = new tu3(j4, tu3Var.a);
            }
            this.n = tu3Var;
        }
        this.p = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:

        if (r12 < (r15.e - 1000000)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:

        r2 = readSource(r1, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:

        if (r2 != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:

        if (r15.isEndOfStream() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:

        r11.f = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:

        if (r15.e < getLastResetPositionUs()) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:

        r15.n = r11.l;
        r15.c();
        r1 = r11.e;
        r2 = et6.a;
        r1 = r1.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007b, code lost:

        if (r1 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:

        r2 = new java.util.ArrayList(r1.a.length);
        d(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:

        if (r2.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:

        r11.n = new tu3(e(r15.e), (su3[]) r2.toArray(new su3[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:

        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:

        r15 = r1.b;
        r15.getClass();
        r11.l = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0051, code lost:

        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0039, code lost:

        if (r2 == (-3)) goto L20;
     */
    @Override // cc5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void render(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.f && this.n == null) {
                vu3 vu3Var = this.d;
                vu3Var.clear();
                v02 formatHolder = getFormatHolder();
                int readSource = readSource(formatHolder, vu3Var, 5);
                if (readSource != -3 || vu3Var.isEndOfStream()) {
                    if (readSource == -4) {
                        if (!vu3Var.isEndOfStream()) {
                        }
                        long streamEndPositionUs = getStreamEndPositionUs();
                        long streamOffsetUs = j - getStreamOffsetUs();
                        if (streamEndPositionUs != -9223372036854775807L) {
                        }
                    }
                }
            }
            tu3 tu3Var = this.n;
            if (tu3Var == null || tu3Var.b > e(j)) {
                z = false;
            } else {
                tu3 tu3Var2 = this.n;
                Handler handler = this.c;
                if (handler != null) {
                    handler.obtainMessage(1, tu3Var2).sendToTarget();
                } else {
                    f(tu3Var2);
                }
                this.n = null;
                z = true;
            }
            if (this.f && this.n == null) {
                this.h = true;
            }
        }
    }

    @Override // ec5
    public final int supportsFormat(t02 t02Var) {
        if (this.a.p(t02Var)) {
            return of4.a(t02Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return of4.a(0, 0, 0, 0);
    }
}
