package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;
import java.io.IOException;

public final class me6 extends dv implements Handler.Callback {
    public long E;
    public final cp9 a;
    public final la1 b;
    public o61 c;
    public final k95 d;
    public boolean e;
    public byte f;
    public na6 h;
    public sa6 l;
    public ta6 n;
    public ta6 p;
    public int r;
    public final Handler s;
    public final ke6 t;
    public final v02 v;
    public boolean w;
    public boolean x;
    public t02 y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me6(ke6 ke6Var, Looper looper) {
        super(3);
        Handler handler;
        k95 k95Var = pa6.A;
        ke6Var.getClass();
        this.t = ke6Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = et6.a;
            handler = new Handler(looper, this);
        }
        this.s = handler;
        this.d = k95Var;
        this.a = new cp9((byte) 15);
        this.b = new la1(1, 0);
        this.v = new v02();
        this.E = -9223372036854775807L;
        this.z = -9223372036854775807L;
    }

    public final void d() {
        boolean z = Objects.equals(this.y.t, "application/cea-608") || Objects.equals(this.y.t, "application/x-mp4-cea-608") || Objects.equals(this.y.t, "application/cea-708");
        String str = this.y.t;
        if (z) {
            return;
        }
        le6.f(e19.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void e() {
        qj2 qj2Var = sj2.b;
        n61 n61Var = new n61(g(this.z), gb5.e);
        Handler handler = this.s;
        if (handler != null) {
            handler.obtainMessage(1, n61Var).sendToTarget();
        } else {
            i(n61Var);
        }
    }

    public final long f() {
        if (this.r == -1) {
            return Long.MAX_VALUE;
        }
        this.n.getClass();
        if (this.r >= this.n.v()) {
            return Long.MAX_VALUE;
        }
        return this.n.m(this.r);
    }

    public final long g(long j) {
        wy8.p(j != -9223372036854775807L);
        return j - getStreamOffsetUs();
    }

    @Override // cc5, ec5
    public final String getName() {
        return "TextRenderer";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:

        if (r3.equals("application/cea-608") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        na6 ff1Var = null;
        char c = 1;
        this.e = true;
        t02 t02Var = this.y;
        t02Var.getClass();
        do9 do9Var = (do9) this.d.b;
        String str = t02Var.t;
        int i = t02Var.T;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    ff1Var = new za0(str, i);
                    break;
                case 2:
                    ff1Var = new db0(i, t02Var.w);
                    break;
            }
            this.h = ff1Var;
            ff1Var.a(getLastResetPositionUs());
        }
        if (!do9Var.supportsFormat(t02Var)) {
            bq2.j(yz4.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        wa6 e = do9Var.e(t02Var);
        ff1Var = new ff1(e.getClass().getSimpleName().concat("Decoder"), e);
        this.h = ff1Var;
        ff1Var.a(getLastResetPositionUs());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            i((n61) message.obj);
            return true;
        }
        le6.d();
        return false;
    }

    public final void i(n61 n61Var) {
        gb5 gb5Var = n61Var.a;
        sr1 sr1Var = (sr1) this.t;
        sr1Var.a.m.e(27, new rr1(gb5Var, (byte) 3));
        xr1 xr1Var = sr1Var.a;
        xr1Var.e0 = n61Var;
        xr1Var.m.e(27, new rr1(n61Var, (byte) 0));
    }

    @Override // dv, cc5
    public final boolean isEnded() {
        return this.x;
    }

    @Override // cc5
    public final boolean isReady() {
        t02 t02Var = this.y;
        if (t02Var != null) {
            if (!Objects.equals(t02Var.t, "application/x-media3-cues")) {
                if (!this.x) {
                    if (this.w) {
                        ta6 ta6Var = this.n;
                        long j = this.z;
                        if (ta6Var == null || ta6Var.v() <= 0 || ta6Var.m(ta6Var.v() - 1) <= j) {
                            ta6 ta6Var2 = this.p;
                            long j2 = this.z;
                            if ((ta6Var2 == null || ta6Var2.v() <= 0 || ta6Var2.m(ta6Var2.v() - 1) <= j2) && this.l != null) {
                            }
                        }
                    }
                }
                return false;
            }
            o61 o61Var = this.c;
            o61Var.getClass();
            if (o61Var.a(this.z) == Long.MIN_VALUE) {
                try { if (false) OpexgramThrow.declare(IOException.class);
                    maybeThrowStreamError();
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void j() {
        this.l = null;
        this.r = -1;
        ta6 ta6Var = this.n;
        if (ta6Var != null) {
            ta6Var.release();
            this.n = null;
        }
        ta6 ta6Var2 = this.p;
        if (ta6Var2 != null) {
            ta6Var2.release();
            this.p = null;
        }
    }

    @Override // dv
    public final void onDisabled() {
        this.y = null;
        this.E = -9223372036854775807L;
        e();
        this.z = -9223372036854775807L;
        if (this.h != null) {
            j();
            na6 na6Var = this.h;
            na6Var.getClass();
            na6Var.release();
            this.h = null;
            this.f = (byte) 0;
        }
    }

    @Override // dv
    public final void onPositionReset(long j, boolean z, boolean z2) {
        this.z = j;
        o61 o61Var = this.c;
        if (o61Var != null) {
            o61Var.clear();
        }
        e();
        this.w = false;
        this.x = false;
        this.E = -9223372036854775807L;
        t02 t02Var = this.y;
        if (t02Var == null || Objects.equals(t02Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.f == 0) {
            j();
            na6 na6Var = this.h;
            na6Var.getClass();
            na6Var.flush();
            na6Var.a(getLastResetPositionUs());
            return;
        }
        j();
        na6 na6Var2 = this.h;
        na6Var2.getClass();
        na6Var2.release();
        this.h = null;
        this.f = (byte) 0;
        h();
    }

    @Override // dv
    public final void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        t02 t02Var = t02VarArr[0];
        this.y = t02Var;
        if (Objects.equals(t02Var.t, "application/x-media3-cues")) {
            this.c = this.y.U == 1 ? new ym3() : new my1((byte) 1);
            return;
        }
        d();
        if (this.h != null) {
            this.f = (byte) 1;
        } else {
            h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0284, code lost:

        if (r7 == (-3)) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:

        if (r23 < (r0.e - 1000000)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:

        if (readSource(r11, r0, 0) != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:

        if (r0.isEndOfStream() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:

        r22.w = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:

        r0.c();
        r5 = r0.c;
        r5.getClass();
        r11 = r0.e;
        r6 = r5.array();
        r8 = r5.arrayOffset();
        r5 = r5.limit();
        r22.a.getClass();
        r10 = android.os.Parcel.obtain();
        r10.unmarshall(r6, r8, r5);
        r10.setDataPosition(0);
        r5 = r10.readBundle(android.os.Bundle.class.getClassLoader());
        r10.recycle();
        r6 = r5.getParcelableArrayList("c");
        r6.getClass();
        r10 = new p61(r11, r5.getLong("d"), b50.a(new m50(r4), r6));
        r0.clear();
        r9 = r22.c.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:

        if (r17 >= (r15 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:

        if (r8 == (-3)) goto L26;
     */
    @Override // cc5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void render(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        la1 la1Var;
        int readSource;
        byte b = 1;
        if (isCurrentStreamFinal()) {
            long j4 = this.E;
            if (j4 != -9223372036854775807L && j >= j4) {
                j();
                this.x = true;
            }
        }
        if (this.x) {
            return;
        }
        t02 t02Var = this.y;
        t02Var.getClass();
        boolean equals = Objects.equals(t02Var.t, "application/x-media3-cues");
        Handler handler = this.s;
        int i = 5;
        boolean z3 = false;
        v02 v02Var = this.v;
        if (equals) {
            this.c.getClass();
            if (!this.w && ((readSource = readSource(v02Var, (la1Var = this.b), 5)) != -3 || la1Var.isEndOfStream())) {
                if (readSource == -4) {
                    if (!la1Var.isEndOfStream()) {
                    }
                    long streamEndPositionUs = getStreamEndPositionUs();
                    long streamOffsetUs = j - getStreamOffsetUs();
                    if (streamEndPositionUs != -9223372036854775807L) {
                    }
                }
            }
            long a = this.c.a(this.z);
            if (a == Long.MIN_VALUE && this.w && !z3) {
                this.x = true;
            }
            if (a != Long.MIN_VALUE && a <= j) {
                z3 = true;
            }
            if (z3) {
                sj2 c = this.c.c(j);
                long d = this.c.d(j);
                n61 n61Var = new n61(g(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, n61Var).sendToTarget();
                } else {
                    i(n61Var);
                }
                this.c.e(d);
            }
            this.z = j;
            return;
        }
        d();
        this.z = j;
        if (this.p == null) {
            na6 na6Var = this.h;
            na6Var.getClass();
            na6Var.b(j);
            try { if (false) OpexgramThrow.declare(oa6.class);
                na6 na6Var2 = this.h;
                na6Var2.getClass();
                this.p = (ta6) na6Var2.c();
            } catch (oa6 e) {
                ak7.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.y, e);
                e();
                j();
                na6 na6Var3 = this.h;
                na6Var3.getClass();
                na6Var3.release();
                this.h = null;
                this.f = (byte) 0;
                h();
                return;
            }
        }
        if (getState() == 2) {
            if (this.n != null) {
                long f = f();
                z = false;
                while (f <= j) {
                    this.r++;
                    f = f();
                    z = true;
                }
            } else {
                z = false;
            }
            ta6 ta6Var = this.p;
            if (ta6Var != null) {
                if (ta6Var.isEndOfStream()) {
                    if (!z && f() == Long.MAX_VALUE) {
                        if (this.f == 2) {
                            j();
                            na6 na6Var4 = this.h;
                            na6Var4.getClass();
                            na6Var4.release();
                            this.h = null;
                            this.f = (byte) 0;
                            h();
                        } else {
                            j();
                            this.x = true;
                        }
                    }
                } else if (ta6Var.timeUs <= j) {
                    ta6 ta6Var2 = this.n;
                    if (ta6Var2 != null) {
                        ta6Var2.release();
                    }
                    this.r = ta6Var.e(j);
                    this.n = ta6Var;
                    this.p = null;
                    z = true;
                }
            }
            if (z) {
                this.n.getClass();
                int e2 = this.n.e(j);
                if (e2 == 0 || this.n.v() == 0) {
                    j3 = this.n.timeUs;
                } else {
                    ta6 ta6Var3 = this.n;
                    j3 = e2 == -1 ? ta6Var3.m(ta6Var3.v() - 1) : ta6Var3.m(e2 - 1);
                }
                n61 n61Var2 = new n61(g(j3), this.n.s(j));
                if (handler != null) {
                    handler.obtainMessage(1, n61Var2).sendToTarget();
                } else {
                    i(n61Var2);
                }
            }
            if (this.f != 2) {
                while (!this.w) {
                    try { if (false) OpexgramThrow.declare(oa6.class);
                        sa6 sa6Var = this.l;
                        if (sa6Var == null) {
                            na6 na6Var5 = this.h;
                            na6Var5.getClass();
                            sa6Var = (sa6) na6Var5.d();
                            if (sa6Var == null) {
                                return;
                            } else {
                                this.l = sa6Var;
                            }
                        }
                        if (this.f == 1) {
                            sa6Var.setFlags(4);
                            na6 na6Var6 = this.h;
                            na6Var6.getClass();
                            na6Var6.e(sa6Var);
                            this.l = null;
                            this.f = (byte) 2;
                            return;
                        }
                        int readSource2 = readSource(v02Var, sa6Var, i);
                        if (readSource2 == -3 && !sa6Var.isEndOfStream()) {
                            return;
                        }
                        if (readSource2 == -4) {
                            if (!sa6Var.isEndOfStream()) {
                                if (j < sa6Var.e - 1000000) {
                                    return;
                                }
                            }
                            long streamEndPositionUs2 = getStreamEndPositionUs();
                            long streamOffsetUs2 = j - getStreamOffsetUs();
                            if (streamEndPositionUs2 == -9223372036854775807L || streamOffsetUs2 < streamEndPositionUs2 - 1000000) {
                                return;
                            }
                        }
                        int readSource3 = readSource(v02Var, sa6Var, 0);
                        if (readSource3 == -4) {
                            if (sa6Var.isEndOfStream()) {
                                this.w = true;
                                this.e = false;
                                z2 = false;
                            } else {
                                t02 t02Var2 = v02Var.b;
                                if (t02Var2 == null) {
                                    return;
                                }
                                sa6Var.n = t02Var2.y;
                                sa6Var.c();
                                z2 = this.e & (!sa6Var.isKeyFrame());
                                this.e = z2;
                            }
                            if (!z2) {
                                na6 na6Var7 = this.h;
                                na6Var7.getClass();
                                na6Var7.e(sa6Var);
                                this.l = null;
                            }
                        } else if (readSource3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (oa6 e3) {
                        ak7.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.y, e3);
                        e();
                        j();
                        na6 na6Var8 = this.h;
                        na6Var8.getClass();
                        na6Var8.release();
                        this.h = null;
                        this.f = (byte) 0;
                        h();
                        return;
                    }
                }
            }
        }
    }

    @Override // ec5
    public final int supportsFormat(t02 t02Var) {
        boolean equals = Objects.equals(t02Var.t, "application/x-media3-cues");
        String str = t02Var.t;
        if (!equals) {
            k95 k95Var = this.d;
            k95Var.getClass();
            if (!((do9) k95Var.b).supportsFormat(t02Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return ev3.l(str) ? of4.a(1, 0, 0, 0) : of4.a(0, 0, 0, 0);
            }
        }
        return of4.a(t02Var.X == 0 ? 4 : 2, 0, 0, 0);
    }
}
