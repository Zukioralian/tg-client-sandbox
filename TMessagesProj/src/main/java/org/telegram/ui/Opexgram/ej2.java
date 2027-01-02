package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

public final class ej2 extends dv {
    public int E;
    public boolean F;
    public final ri2 a;
    public final la1 b;
    public final ArrayDeque c;
    public boolean d;
    public boolean e;
    public dj2 f;
    public long h;
    public long l;
    public byte n;
    public int p;
    public t02 r;
    public wx s;
    public la1 t;
    public zr1 v;
    public Bitmap w;
    public boolean x;
    public va0 y;
    public va0 z;

    public ej2(ri2 ri2Var) {
        super(4);
        this.a = ri2Var;
        this.b = new la1(0, 0);
        this.f = dj2.c;
        this.c = new ArrayDeque();
        this.l = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = (byte) 0;
        this.p = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0152, code lost:

        if (r14 == ((r0 * r1.V) - 1)) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(long j) {
        Bitmap bitmap;
        if ((this.w == null || this.y != null) && (this.p != 0 || getState() == 2)) {
            Bitmap bitmap2 = this.w;
            ArrayDeque arrayDeque = this.c;
            if (bitmap2 == null) {
                this.s.getClass();
                ux uxVar = (ux) this.s.c();
                if (uxVar != null) {
                    if (!uxVar.isEndOfStream()) {
                        wy8.l(uxVar.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.w = uxVar.a;
                        uxVar.release();
                    } else {
                        if (this.n == 3) {
                            g();
                            this.r.getClass();
                            f();
                            return false;
                        }
                        uxVar.release();
                        if (arrayDeque.isEmpty()) {
                            this.e = true;
                            return false;
                        }
                    }
                }
            }
            if (this.x && this.w != null && this.y != null) {
                this.r.getClass();
                t02 t02Var = this.r;
                int i = t02Var.V;
                int i2 = t02Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                va0 va0Var = this.y;
                if (((Bitmap) va0Var.c) == null) {
                    if (z) {
                        int i3 = va0Var.a;
                        this.w.getClass();
                        int width = this.w.getWidth();
                        t02 t02Var2 = this.r;
                        t02Var2.getClass();
                        int i4 = width / t02Var2.V;
                        int height = this.w.getHeight();
                        t02 t02Var3 = this.r;
                        t02Var3.getClass();
                        int i5 = height / t02Var3.W;
                        int i6 = this.r.V;
                        bitmap = Bitmap.createBitmap(this.w, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.w;
                        bitmap.getClass();
                    }
                    va0Var.c = bitmap;
                }
                ((Bitmap) this.y.c).getClass();
                long j2 = this.y.b - j;
                boolean z2 = getState() == 2;
                int i7 = this.p;
                if (i7 != 0) {
                    if (i7 == 1) {
                        z2 = true;
                    } else {
                        if (i7 != 3) {
                            le6.d();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    zr1 zr1Var = this.v;
                    if (zr1Var != null) {
                        long j3 = this.f.b;
                        this.r.getClass();
                        gs1 gs1Var = zr1Var.a;
                        if (gs1Var.Q) {
                            gs1Var.h.a(37).b();
                        }
                    }
                    long j4 = this.f.b;
                    va0 va0Var2 = this.y;
                    va0Var2.getClass();
                    long j5 = va0Var2.b;
                    this.h = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((dj2) arrayDeque.peek()).a) {
                        this.f = (dj2) arrayDeque.removeFirst();
                    }
                    this.p = 3;
                    if (z) {
                        va0 va0Var3 = this.y;
                        va0Var3.getClass();
                        int i8 = va0Var3.a;
                        t02 t02Var4 = this.r;
                        t02Var4.getClass();
                        int i9 = t02Var4.W;
                        t02 t02Var5 = this.r;
                        t02Var5.getClass();
                    }
                    this.w = null;
                    this.y = this.z;
                    this.z = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:

        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fb, code lost:

        if (r2 == false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(long j) {
        boolean z;
        la1 la1Var;
        t02 t02Var;
        int i;
        la1 la1Var2;
        if (!this.x || this.y == null) {
            v02 formatHolder = getFormatHolder();
            wx wxVar = this.s;
            if (wxVar != null && this.n != 3 && !this.d) {
                la1 la1Var3 = this.t;
                if (la1Var3 == null) {
                    la1Var3 = (la1) wxVar.d();
                    this.t = la1Var3;
                }
                la1 la1Var4 = la1Var3;
                if (this.n == 2) {
                    la1Var4.setFlags(4);
                    wx wxVar2 = this.s;
                    wxVar2.getClass();
                    wxVar2.e(this.t);
                    this.t = null;
                    this.n = (byte) 3;
                    return false;
                }
                int readSource = readSource(formatHolder, la1Var3, 0);
                if (readSource == -5) {
                    t02 t02Var2 = formatHolder.b;
                    t02Var2.getClass();
                    this.r = t02Var2;
                    this.F = true;
                    this.n = (byte) 2;
                    return true;
                }
                if (readSource == -4) {
                    this.t.c();
                    ByteBuffer byteBuffer = this.t.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        la1 la1Var5 = this.t;
                        la1Var5.getClass();
                        if (!la1Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                la1 la1Var6 = this.t;
                                la1Var6.getClass();
                                la1Var6.a = this.r;
                                wx wxVar3 = this.s;
                                wxVar3.getClass();
                                la1 la1Var7 = this.t;
                                la1Var7.getClass();
                                wxVar3.e(la1Var7);
                                this.E = 0;
                            }
                            la1Var = this.t;
                            la1Var.getClass();
                            if (la1Var.isEndOfStream()) {
                                int i2 = this.E;
                                long j2 = la1Var.e;
                                va0 va0Var = new va0();
                                va0Var.a = i2;
                                va0Var.b = j2;
                                this.z = va0Var;
                                this.E = i2 + 1;
                                if (!this.x) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    va0 va0Var2 = this.y;
                                    boolean z3 = va0Var2 != null && va0Var2.b <= j && j < j2;
                                    t02 t02Var3 = this.r;
                                    t02Var3.getClass();
                                    this.x = z2 || z3 || (t02Var3.V == -1 || (i = (t02Var = this.r).W) == -1 || i2 == (i * t02Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.y = this.z;
                                this.z = null;
                            } else {
                                this.x = true;
                            }
                            la1Var2 = this.t;
                            la1Var2.getClass();
                            if (!la1Var2.isEndOfStream()) {
                                this.d = true;
                                this.t = null;
                                return false;
                            }
                            long j3 = this.l;
                            la1 la1Var8 = this.t;
                            la1Var8.getClass();
                            this.l = Math.max(j3, la1Var8.e);
                            if (z) {
                                this.t = null;
                            } else {
                                la1 la1Var9 = this.t;
                                la1Var9.getClass();
                                la1Var9.clear();
                            }
                            return !this.x;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    la1Var = this.t;
                    la1Var.getClass();
                    if (la1Var.isEndOfStream()) {
                    }
                    la1Var2 = this.t;
                    la1Var2.getClass();
                    if (!la1Var2.isEndOfStream()) {
                    }
                } else if (readSource != -3) {
                    le6.d();
                    return false;
                }
            }
        }
        return false;
    }

    public final void f() {
        try {
        if (this.F) {
            t02 t02Var = this.r;
            t02Var.getClass();
            vx vxVar = (vx) this.a;
            int b = vxVar.b(t02Var);
            if (b != of4.a(4, 0, 0, 0) && b != of4.a(3, 0, 0, 0)) {
                throw createRendererException(new si2("Provided decoder factory can't create decoder for format."), this.r, 4005);
            }
            wx wxVar = this.s;
            if (wxVar != null) {
                wxVar.release();
            }
            this.s = new wx(vxVar.a);
            this.F = false;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void g() {
        this.t = null;
        this.n = (byte) 0;
        this.l = -9223372036854775807L;
        wx wxVar = this.s;
        if (wxVar != null) {
            wxVar.release();
            this.s = null;
        }
    }

    @Override // cc5, ec5
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // dv, hy4
    public final void handleMessage(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.v = (zr1) obj;
    }

    @Override // dv, cc5
    public final boolean isEnded() {
        return this.e;
    }

    @Override // cc5
    public final boolean isReady() {
        int i = this.p;
        if (i != 3) {
            return i == 0 && this.x;
        }
        return true;
    }

    @Override // dv
    public final void onDisabled() {
        this.r = null;
        this.f = dj2.c;
        this.c.clear();
        g();
    }

    @Override // dv
    public final void onEnabled(boolean z, boolean z2) {
        this.p = z2 ? 1 : 0;
    }

    @Override // dv
    public final void onPositionReset(long j, boolean z, boolean z2) {
        this.p = Math.min(this.p, 1);
        this.e = false;
        this.d = false;
        this.w = null;
        this.y = null;
        this.z = null;
        this.x = false;
        this.t = null;
        wx wxVar = this.s;
        if (wxVar != null) {
            wxVar.flush();
        }
        this.c.clear();
    }

    @Override // dv
    public final void onRelease() {
        g();
    }

    @Override // dv
    public final void onReset() {
        g();
        this.p = Math.min(this.p, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:

        if (r2 >= r6) goto L14;
     */
    @Override // dv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        if (this.f.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.c;
            if (arrayDeque.isEmpty()) {
                long j3 = this.l;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.h;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new dj2(this.l, j2));
            return;
        }
        this.f = new dj2(-9223372036854775807L, j2);
    }

    @Override // cc5
    public final void render(long j, long j2) {
        try {
        if (this.e) {
            return;
        }
        if (this.r == null) {
            v02 formatHolder = getFormatHolder();
            la1 la1Var = this.b;
            la1Var.clear();
            int readSource = readSource(formatHolder, la1Var, 2);
            if (readSource != -5) {
                if (readSource == -4) {
                    wy8.p(la1Var.isEndOfStream());
                    this.d = true;
                    this.e = true;
                    return;
                }
                return;
            }
            t02 t02Var = formatHolder.b;
            t02Var.getClass();
            this.r = t02Var;
            this.F = true;
        }
        if (this.s == null) {
            f();
        }
        try { if (false) OpexgramThrow.declare(si2.class);
            Trace.beginSection("drainAndFeedDecoder");
            while (d(j)) {
            }
            while (e(j)) {
            }
            Trace.endSection();
        } catch (si2 e) {
            throw createRendererException(e, null, 4003);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ec5
    public final int supportsFormat(t02 t02Var) {
        return ((vx) this.a).b(t02Var);
    }
}
