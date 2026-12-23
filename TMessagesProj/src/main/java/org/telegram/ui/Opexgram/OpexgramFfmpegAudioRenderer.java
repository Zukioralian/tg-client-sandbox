package org.telegram.ui.Opexgram;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import org.telegram.tgnet.ConnectionsManager;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class OpexgramFfmpegAudioRenderer extends dv implements l83, fa1 {
    public boolean E;
    public boolean F;
    public long G;
    public final long[] H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public bc5 R;
    public ip S;
    public final po a;
    public final yo b;
    public final la1 c;
    public ia1 d;
    public t02 e;
    public int f;
    public int h;
    public boolean l;
    public FfmpegAudioDecoder n;
    public la1 p;
    public SimpleDecoderOutputBuffer r;
    public dl1 s;
    public dl1 t;
    public byte v;
    public boolean w;
    public boolean x;
    public long y;
    public boolean z;

    public OpexgramFfmpegAudioRenderer(Handler handler, qo qoVar, yo yoVar) {
        super(1);
        this.a = new po(handler, qoVar);
        this.b = yoVar;
        this.c = new la1(0, 0);
        this.v = (byte) 0;
        this.x = true;
        j(-9223372036854775807L);
        this.H = new long[10];
        this.M = -9223372036854775807L;
        this.N = -9223372036854775807L;
        this.O = -9223372036854775807L;
        this.P = -9223372036854775807L;
        this.Q = false;
    }

    @Override // defpackage.fa1
    public final void a() {
        bc5 bc5Var = this.R;
        if (bc5Var != null) {
            ((as1) bc5Var).a();
        }
    }

    @Override // defpackage.fa1
    public final void b() {
        bc5 bc5Var = this.R;
        if (bc5Var != null) {
            ((as1) bc5Var).a();
        }
    }

    public final ga1 d(t02 t02Var) throws ja1 {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = t02Var.u;
        int i2 = t02Var.P;
        int i3 = t02Var.N;
        if (i == -1) {
            i = 5760;
        }
        t02 G = et6.G(2, i3, i2);
        yo yoVar = this.b;
        boolean z = true;
        if (((eb1) yoVar).j(G) != 0) {
            z = ((eb1) yoVar).j(et6.G(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(t02Var.t);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, t02Var, z);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    public final boolean e() throws ja1, to, uo, xo, gr1 {
        if (this.r == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = (SimpleDecoderOutputBuffer) this.n.c();
            this.r = simpleDecoderOutputBuffer;
            if (simpleDecoderOutputBuffer == null) {
                return false;
            }
            int i = simpleDecoderOutputBuffer.skippedOutputBufferCount;
            if (i > 0) {
                this.d.f += i;
                ((eb1) this.b).I = true;
            }
            if (simpleDecoderOutputBuffer.isFirstSample()) {
                long[] jArr = this.H;
                ((eb1) this.b).I = true;
                if (this.I != 0) {
                    j(jArr[0]);
                    int i2 = this.I - 1;
                    this.I = i2;
                    System.arraycopy(jArr, 1, jArr, 0, i2);
                }
            }
        }
        if (this.r.isEndOfStream()) {
            if (this.v == 2) {
                i();
                g();
                this.x = true;
                return false;
            }
            this.r.release();
            this.r = null;
            try {
                this.F = true;
                ((eb1) this.b).t();
                this.O = this.N;
                return false;
            } catch (xo e) {
                throw createRendererException(e, e.c, e.b, 5002);
            }
        }
        this.O = -9223372036854775807L;
        if (this.x) {
            FfmpegAudioDecoder ffmpegAudioDecoder = this.n;
            ffmpegAudioDecoder.getClass();
            s02 s02Var = new s02();
            s02Var.s = ev3.n("audio/raw");
            s02Var.M = ffmpegAudioDecoder.x;
            s02Var.O = ffmpegAudioDecoder.y;
            s02Var.P = ffmpegAudioDecoder.t;
            s02 a = new t02(s02Var).a();
            a.Q = this.f;
            a.R = this.h;
            t02 t02Var = this.e;
            a.l = t02Var.m;
            a.a = t02Var.a;
            a.b = t02Var.b;
            a.c = sj2.q(t02Var.c);
            t02 t02Var2 = this.e;
            a.d = t02Var2.d;
            a.e = t02Var2.e;
            a.f = t02Var2.f;
            t02 t02Var3 = new t02(a);
            yo yoVar = this.b;
            ir5 ir5Var = new ir5(t02Var3);
            ir5Var.c = null;
            ir5Var.d = getTimeline();
            ir5Var.e = getMediaPeriodId();
            ((eb1) yoVar).c(ir5Var.i());
            this.x = false;
        }
        yo yoVar2 = this.b;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = this.r;
        if (!((eb1) yoVar2).m(simpleDecoderOutputBuffer2.timeUs, 1, simpleDecoderOutputBuffer2.b)) {
            this.O = this.r.timeUs;
            return false;
        }
        this.d.e++;
        this.r.release();
        this.r = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if (r2 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() throws ja1, gr1 {
        FfmpegAudioDecoder ffmpegAudioDecoder = this.n;
        if (ffmpegAudioDecoder != null && this.v != 2 && !this.E) {
            la1 la1Var = this.p;
            if (la1Var == null) {
                la1Var = (la1) ffmpegAudioDecoder.d();
                this.p = la1Var;
            }
            if (this.v == 1) {
                la1Var.setFlags(4);
                FfmpegAudioDecoder ffmpegAudioDecoder2 = this.n;
                la1 la1Var2 = this.p;
                ffmpegAudioDecoder2.getClass();
                ffmpegAudioDecoder2.e(la1Var2);
                this.p = null;
                this.v = (byte) 2;
                return false;
            }
            v02 formatHolder = getFormatHolder();
            int readSource = readSource(formatHolder, this.p, 0);
            if (readSource == -5) {
                h(formatHolder);
                return true;
            }
            if (readSource == -4) {
                if (this.p.isEndOfStream()) {
                    this.E = true;
                    this.N = this.M;
                    FfmpegAudioDecoder ffmpegAudioDecoder3 = this.n;
                    la1 la1Var3 = this.p;
                    ffmpegAudioDecoder3.getClass();
                    ffmpegAudioDecoder3.e(la1Var3);
                    this.p = null;
                    return false;
                }
                if (!this.l) {
                    this.l = true;
                    this.p.addFlag(134217728);
                }
                this.M = this.p.e;
                if (hasReadStreamToEnd() || this.p.isLastSample()) {
                    this.N = this.M;
                }
                this.p.c();
                la1 la1Var4 = this.p;
                la1Var4.a = this.e;
                FfmpegAudioDecoder ffmpegAudioDecoder4 = this.n;
                ffmpegAudioDecoder4.getClass();
                ffmpegAudioDecoder4.e(la1Var4);
                this.w = true;
                this.d.c++;
                this.p = null;
                return true;
            }
            if (readSource != -3) {
                le6.d();
                return false;
            }
            if (hasReadStreamToEnd()) {
                this.N = this.M;
                return false;
            }
        }
        return false;
    }

    public final void g() throws gr1 {
        po poVar = this.a;
        if (this.n == null) {
            dl1 dl1Var = this.t;
            xu0.C(this.s, dl1Var);
            this.s = dl1Var;
            if (dl1Var != null && dl1Var.g() == null && this.s.f() == null) {
                return;
            }
            byte b = 0;
            try {
                if (this.S == null) {
                    this.S = new ip(new Handler(Looper.myLooper()), (byte) 0);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Trace.beginSection("createAudioDecoder");
                ga1 d = d(this.e);
                this.n = (FfmpegAudioDecoder) d;
                ((qv5) d).a(getLastResetPositionUs());
                this.n.p(this, this.S);
                Trace.endSection();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String name = this.n.getName();
                long j = elapsedRealtime2 - elapsedRealtime;
                Handler handler = poVar.a;
                if (handler != null) {
                    handler.post(new oo((Object) poVar, (Object) name, elapsedRealtime2, j, (byte) 0));
                }
                this.d.a++;
            } catch (ja1 e) {
                ak7.d("DecoderAudioRenderer", "Audio codec error", e);
                Handler handler2 = poVar.a;
                if (handler2 != null) {
                    handler2.post(new ko(poVar, e, b));
                }
                throw createRendererException(e, this.e, 4001);
            } catch (OutOfMemoryError e2) {
                throw createRendererException(e2, this.e, 4001);
            }
        }
    }

    @Override // defpackage.dv, defpackage.cc5
    public final long getDurationToProgressUs(long j, long j2) {
        eb1 eb1Var = (eb1) this.b;
        boolean z = eb1Var.n() && this.O != -9223372036854775807L;
        if (this.L) {
            long g = eb1Var.g();
            if (this.K && z && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.O - j) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f));
            }
        } else if (z || this.F) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // defpackage.cc5, defpackage.ec5
    public final String getName() {
        return "OpexgramFfmpegAudioRenderer";
    }

    @Override // defpackage.l83
    public final jx4 getPlaybackParameters() {
        return ((eb1) this.b).z;
    }

    @Override // defpackage.l83
    public final long getPositionUs() {
        if (getState() == 2) {
            k();
        }
        return this.y;
    }

    public final void h(v02 v02Var) throws gr1 {
        t02 t02Var = v02Var.b;
        t02Var.getClass();
        dl1 dl1Var = v02Var.a;
        xu0.C(this.t, dl1Var);
        this.t = dl1Var;
        t02 t02Var2 = this.e;
        this.e = t02Var;
        this.f = t02Var.R;
        this.h = t02Var.S;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.n;
        po poVar = this.a;
        if (ffmpegAudioDecoder == null) {
            g();
            t02 t02Var3 = this.e;
            Handler handler = poVar.a;
            if (handler != null) {
                handler.post(new o(poVar, t02Var3, (Object) null, (byte) 5));
                return;
            }
            return;
        }
        pa1 pa1Var = dl1Var != this.s ? new pa1(ffmpegAudioDecoder.getName(), t02Var2, t02Var, 0, ConnectionsManager.RequestFlagNeedQuickAck) : new pa1(ffmpegAudioDecoder.getName(), t02Var2, t02Var, 0, 1);
        if (pa1Var.d == 0) {
            if (this.w) {
                this.v = (byte) 1;
            } else {
                i();
                g();
                this.x = true;
            }
        }
        t02 t02Var4 = this.e;
        Handler handler2 = poVar.a;
        if (handler2 != null) {
            handler2.post(new o(poVar, t02Var4, pa1Var, (byte) 5));
        }
    }

    @Override // defpackage.dv, defpackage.hy4
    public final void handleMessage(int i, Object obj) {
        yo yoVar = this.b;
        if (i == 2) {
            float floatValue = ((Float) obj).floatValue();
            eb1 eb1Var = (eb1) yoVar;
            if (eb1Var.M != floatValue) {
                eb1Var.M = floatValue;
                if (eb1Var.p()) {
                    eb1Var.v.a.setVolume(eb1Var.M);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            fm fmVar = (fm) obj;
            eb1 eb1Var2 = (eb1) yoVar;
            if (eb1Var2.w.equals(fmVar)) {
                return;
            }
            eb1Var2.w = fmVar;
            if (eb1Var2.a0) {
                return;
            }
            eb1Var2.v();
            return;
        }
        if (i == 6) {
            ((eb1) yoVar).A((bs) obj);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            eb1 eb1Var3 = (eb1) yoVar;
            eb1Var3.getClass();
            if (intValue == 0 || intValue == -1) {
                intValue = -1;
            }
            if (eb1Var3.Z != intValue) {
                eb1Var3.Z = intValue;
                eb1Var3.v();
                return;
            }
            return;
        }
        if (i == 20) {
            obj.getClass();
            ((eb1) yoVar).y((fn) obj);
            return;
        }
        switch (i) {
            case 9:
                eb1 eb1Var4 = (eb1) yoVar;
                eb1Var4.A = ((Boolean) obj).booleanValue();
                db1 db1Var = new db1(eb1Var4.F() ? jx4.d : eb1Var4.z, -9223372036854775807L, -9223372036854775807L);
                if (!eb1Var4.p()) {
                    eb1Var4.y = db1Var;
                    break;
                } else {
                    eb1Var4.x = db1Var;
                    break;
                }
            case 10:
                ((eb1) yoVar).z(((Integer) obj).intValue());
                break;
            case 11:
                this.R = (bc5) obj;
                break;
            case 12:
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                eb1 eb1Var5 = (eb1) yoVar;
                eb1Var5.Y = audioDeviceInfo;
                lp lpVar = eb1Var5.v;
                if (lpVar != null) {
                    lpVar.a.setPreferredDevice(audioDeviceInfo);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.l83
    public final boolean hasSkippedSilenceSinceLastCall() {
        boolean z = this.J;
        this.J = false;
        return z;
    }

    public final void i() {
        this.p = null;
        this.r = null;
        this.v = (byte) 0;
        this.w = false;
        this.M = -9223372036854775807L;
        this.N = -9223372036854775807L;
        FfmpegAudioDecoder ffmpegAudioDecoder = this.n;
        if (ffmpegAudioDecoder != null) {
            this.d.b++;
            ffmpegAudioDecoder.release();
            String name = this.n.getName();
            po poVar = this.a;
            Handler handler = poVar.a;
            if (handler != null) {
                handler.post(new m(poVar, name, (byte) 15));
            }
            this.n = null;
        }
        xu0.C(this.s, (dl1) null);
        this.s = null;
    }

    @Override // defpackage.dv, defpackage.cc5
    public final boolean isEnded() {
        if (!this.F) {
            return false;
        }
        eb1 eb1Var = (eb1) this.b;
        if (eb1Var.p()) {
            return eb1Var.Q && !eb1Var.n();
        }
        return true;
    }

    @Override // defpackage.cc5
    public final boolean isReady() {
        if (((eb1) this.b).n()) {
            this.P = -9223372036854775807L;
            this.Q = true;
            return true;
        }
        if (!this.Q || !this.L || !isSourceReady() || hasReadStreamToEnd()) {
            return false;
        }
        ((ac6) getClock()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.P;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.P = elapsedRealtime;
        return true;
    }

    public final void j(long j) {
        this.G = j;
        if (j != -9223372036854775807L) {
            ((eb1) this.b).L = j;
        }
    }

    public final void k() {
        isEnded();
        long h = ((eb1) this.b).h();
        if (h != Long.MIN_VALUE) {
            if (!this.z) {
                h = Math.max(this.y, h);
            }
            this.y = h;
            this.z = false;
        }
    }

    @Override // defpackage.dv
    public final void onDisabled() {
        po poVar = this.a;
        this.e = null;
        this.x = true;
        j(-9223372036854775807L);
        this.J = false;
        this.K = false;
        this.O = -9223372036854775807L;
        try {
            xu0.C(this.t, (dl1) null);
            this.t = null;
            i();
            ((eb1) this.b).w();
        } finally {
            poVar.a(this.d);
        }
    }

    @Override // defpackage.dv
    public final void onEnabled(boolean z, boolean z2) {
        ia1 ia1Var = new ia1();
        this.d = ia1Var;
        po poVar = this.a;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new lo(poVar, ia1Var, (byte) 1));
        }
        boolean z3 = getConfiguration().b;
        yo yoVar = this.b;
        if (z3) {
            eb1 eb1Var = (eb1) yoVar;
            wy8.p(eb1Var.U);
            if (!eb1Var.a0) {
                eb1Var.a0 = true;
                eb1Var.v();
            }
        } else {
            eb1 eb1Var2 = (eb1) yoVar;
            if (eb1Var2.a0) {
                eb1Var2.a0 = false;
                eb1Var2.v();
            }
        }
        eb1 eb1Var3 = (eb1) yoVar;
        eb1Var3.o = getPlayerId();
        ((np) eb1Var3.t).f = getClock();
        eb1Var3.p = new w72((Object) this, (byte) 10);
    }

    @Override // defpackage.dv
    public final void onPositionReset(long j, boolean z, boolean z2) throws gr1 {
        ((eb1) this.b).f();
        this.y = j;
        this.O = -9223372036854775807L;
        this.P = -9223372036854775807L;
        this.Q = false;
        this.J = false;
        this.K = false;
        this.z = true;
        this.E = false;
        this.F = false;
        if (this.n != null) {
            if (this.v != 0) {
                i();
                g();
                return;
            }
            this.p = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.r;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.release();
                this.r = null;
            }
            FfmpegAudioDecoder ffmpegAudioDecoder = this.n;
            ffmpegAudioDecoder.getClass();
            ffmpegAudioDecoder.flush();
            ffmpegAudioDecoder.a(getLastResetPositionUs());
            this.w = false;
        }
    }

    @Override // defpackage.dv
    public final void onStarted() {
        ((eb1) this.b).r();
        this.L = true;
    }

    @Override // defpackage.dv
    public final void onStopped() {
        k();
        ((eb1) this.b).q();
        this.L = false;
        this.K = false;
        this.P = -9223372036854775807L;
        this.Q = false;
    }

    @Override // defpackage.dv
    public final void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        this.l = false;
        if (this.G == -9223372036854775807L) {
            j(j2);
            return;
        }
        int i = this.I;
        long[] jArr = this.H;
        if (i == jArr.length) {
            ak7.f("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + jArr[this.I - 1]);
        } else {
            this.I = i + 1;
        }
        jArr[this.I - 1] = j2;
    }

    @Override // defpackage.cc5
    public final void render(long j, long j2) throws gr1 {
        if (this.F) {
            try {
                ((eb1) this.b).t();
                this.O = this.N;
                return;
            } catch (xo e) {
                throw createRendererException(e, e.c, e.b, 5002);
            }
        }
        if (this.e == null) {
            v02 formatHolder = getFormatHolder();
            this.c.clear();
            int readSource = readSource(formatHolder, this.c, 2);
            if (readSource != -5) {
                if (readSource == -4) {
                    wy8.p(this.c.isEndOfStream());
                    this.E = true;
                    try {
                        this.F = true;
                        ((eb1) this.b).t();
                        this.O = this.N;
                        return;
                    } catch (xo e2) {
                        throw createRendererException(e2, null, 5002);
                    }
                }
                return;
            }
            h(formatHolder);
        }
        g();
        if (this.n != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (e()) {
                }
                while (f()) {
                }
                Trace.endSection();
                synchronized (this.d) {
                }
            } catch (ja1 e3) {
                ak7.d("DecoderAudioRenderer", "Audio codec error", e3);
                po poVar = this.a;
                Handler handler = poVar.a;
                if (handler != null) {
                    handler.post(new ko(poVar, e3, (byte) 0));
                }
                throw createRendererException(e3, this.e, 4003);
            } catch (to e4) {
                throw createRendererException(e4, e4.a, 5001);
            } catch (uo e5) {
                throw createRendererException(e5, e5.b, e5.a, 5001);
            } catch (xo e6) {
                throw createRendererException(e6, e6.c, e6.b, 5002);
            }
        }
    }

    @Override // defpackage.l83
    public final void setPlaybackParameters(jx4 jx4Var) {
        ((eb1) this.b).C(jx4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (((defpackage.eb1) r6).j(defpackage.et6.G(4, r2, r1)) != 0) goto L15;
     */
    @Override // defpackage.ec5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int supportsFormat(t02 t02Var) {
        int i;
        String str = t02Var.t;
        int i2 = t02Var.P;
        int i3 = t02Var.N;
        if (!ev3.i(str)) {
            return of4.a(0, 0, 0, 0);
        }
        String str2 = t02Var.t;
        str2.getClass();
        String str3 = str2;
        if (ev3.i(str2)) {
            if (FfmpegLibraryCompat.supportsFormat(str2)) {
                t02 G = et6.G(2, i3, i2);
                yo yoVar = this.b;
                i = 4;
                if (((eb1) yoVar).j(G) == 0) {
                }
                if (t02Var.X != 0) {
                    i = 2;
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        return i <= 2 ? of4.a(i, 0, 0, 0) : i | 168;
    }

    @Override // defpackage.dv, defpackage.ec5
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    @Override // defpackage.dv, defpackage.cc5
    public final l83 getMediaClock() {
        return this;
    }
}
