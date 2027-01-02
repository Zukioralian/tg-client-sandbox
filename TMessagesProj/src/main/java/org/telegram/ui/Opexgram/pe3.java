package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import java.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;

public final class pe3 implements xc {
    public t02 E;
    public t02 F;
    public t02 G;
    public boolean H;
    public byte I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final Context a;
    public final md1 c;
    public final PlaybackSession d;
    public String p;
    public PlaybackMetrics.Builder r;
    public byte s;
    public hx4 w;
    public gg x;
    public gg y;
    public gg z;
    public final Executor b = dt.a();
    public final jg6 f = new jg6();
    public final hg6 h = new hg6();
    public final HashMap n = new HashMap();
    public final HashMap l = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte t = 0;
    public byte v = 0;

    public pe3(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        md1 md1Var = new md1();
        this.c = md1Var;
        md1Var.d = this;
    }

    public static pe3 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new pe3(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(gg ggVar) {
        String str;
        if (ggVar == null) {
            return false;
        }
        String str2 = (String) ggVar.d;
        md1 md1Var = this.c;
        synchronized (md1Var) {
            str = md1Var.f;
        }
        return str2.equals(str);
    }

    public final void c() {
        PlaybackMetrics.Builder builder = this.r;
        if (builder != null && this.N) {
            builder.setAudioUnderrunCount(this.M);
            this.r.setVideoFramesDropped(this.K);
            this.r.setVideoFramesPlayed(this.L);
            Long l = (Long) this.l.get(this.p);
            this.r.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.n.get(this.p);
            this.r.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.r.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics build = this.r.build();
            this.b.execute(new Runnable() { // from class: me3
                @Override // java.lang.Runnable
                public final void run() {
                    pe3.this.e(build);
                }
            });
        }
        this.r = null;
        this.p = null;
        this.M = 0;
        this.K = 0;
        this.L = 0;
        this.E = null;
        this.F = null;
        this.G = null;
        this.N = false;
    }

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    @Override // xc
    public final void g(de3 de3Var) {
        this.I = de3Var.a;
    }

    @Override // xc
    public final void h(ia1 ia1Var) {
        this.K += ia1Var.g;
        this.L += ia1Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04f6  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [gg] */
    /* JADX WARN: Type inference failed for: r9v13 */
    @Override // xc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(xr1 xr1Var, ni3 ni3Var) {
        int i;
        boolean z;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        oe3 oe3Var = null;
        oe3 oe3Var2 = null;
        byte b7 = (byte) 0;
        byte b8 = (byte) 0;
        byte b9 = (byte) 0;
        byte b10 = (byte) 0;
        oe3 oe3Var3 = null;
        int i2;
        int i3;
        byte b11;
        gg r9;
        byte b12 = (byte) 0;
        byte b13 = (byte) 0;
        boolean z2;
        t02 t02Var;
        bl1 bl1Var;
        int i4;
        if (((ny1) ni3Var.b).a.size() == 0) {
            return;
        }
        for (int i5 = 0; i5 < ((ny1) ni3Var.b).a.size(); i5++) {
            int a = ((ny1) ni3Var.b).a(i5);
            wc wcVar = (wc) ((SparseArray) ni3Var.c).get(a);
            wcVar.getClass();
            md1 md1Var = this.c;
            if (a == 0) {
                synchronized (md1Var) {
                    md1Var.d.getClass();
                    kg6 kg6Var = md1Var.e;
                    md1Var.e = wcVar.b;
                    Iterator it = md1Var.c.values().iterator();
                    while (it.hasNext()) {
                        ld1 ld1Var = (ld1) it.next();
                        if (!ld1Var.b(kg6Var, md1Var.e) || ld1Var.a(wcVar)) {
                            it.remove();
                            if (ld1Var.a.equals(md1Var.f)) {
                                md1Var.a(ld1Var);
                            }
                            if (ld1Var.e) {
                                md1Var.d.s(wcVar, ld1Var.a);
                            }
                        }
                    }
                    md1Var.e(wcVar);
                }
            } else if (a == 11) {
                md1Var.g(wcVar, this.s);
            } else {
                md1Var.f(wcVar);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (ni3Var.g(0)) {
            wc wcVar2 = (wc) ((SparseArray) ni3Var.c).get(0);
            wcVar2.getClass();
            if (this.r != null) {
                o(wcVar2.b, wcVar2.d);
            }
        }
        if (ni3Var.g(2) && this.r != null) {
            qj2 listIterator = xr1Var.Y().a.listIterator(0);
            loop2: while (true) {
                if (!listIterator.hasNext()) {
                    bl1Var = null;
                    break;
                }
                mm6 mm6Var = (mm6) listIterator.next();
                for (int i6 = 0; i6 < mm6Var.a; i6++) {
                    if (mm6Var.e[i6] && (bl1Var = mm6Var.b.d[i6].x) != null) {
                        break loop2;
                    }
                }
            }
            if (bl1Var != null) {
                PlaybackMetrics.Builder builder = this.r;
                String str = et6.a;
                int i7 = 0;
                while (true) {
                    if (i7 >= bl1Var.d) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = bl1Var.a[i7].b;
                    if (uuid.equals(u60.e)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(u60.f)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(u60.d)) {
                            i4 = 6;
                            break;
                        }
                        i7++;
                    }
                }
                builder.setDrmType(i4);
            }
        }
        if (ni3Var.g(1011)) {
            this.M++;
        }
        hx4 hx4Var = this.w;
        if (hx4Var == null) {
            b3 = 4;
            i3 = 2;
            i2 = 1;
            b6 = 13;
            b = 9;
            b2 = 8;
            b4 = 7;
            b5 = 6;
        } else {
            int i8 = hx4Var.a;
            Context context = this.a;
            boolean z3 = this.I == 4;
            if (i8 == 1001) {
                oe3Var = new oe3(20, 0);
            } else {
                if (hx4Var instanceof gr1) {
                    gr1 gr1Var = (gr1) hx4Var;
                    z = gr1Var.p == 1;
                    i = gr1Var.v;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = hx4Var.getCause();
                cause.getClass();
                int i9 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof dh2) {
                        oe3Var3 = new oe3(5, ((dh2) cause).c);
                    } else {
                        if ((cause instanceof ch2) || (cause instanceof wr4)) {
                            b7 = 7;
                            b8 = 6;
                            b9 = 4;
                            b10 = 8;
                            b = 9;
                            oe3Var = new oe3(z3 ? 10 : 11, 0);
                        } else {
                            boolean z4 = cause instanceof bh2;
                            if (z4 || (cause instanceof sq6)) {
                                b = 9;
                                if (z11.g(context).h() == 1) {
                                    oe3Var = new oe3(3, 0);
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        oe3Var = new oe3(6, 0);
                                        b5 = 6;
                                        b6 = 13;
                                        b2 = 8;
                                        b3 = 4;
                                        b4 = 7;
                                    } else {
                                        b8 = 6;
                                        if (cause2 instanceof SocketTimeoutException) {
                                            oe3Var = new oe3(7, 0);
                                            b4 = 7;
                                            b5 = 6;
                                            b6 = 13;
                                            b2 = 8;
                                            b3 = 4;
                                        } else {
                                            b7 = 7;
                                            if (z4 && ((bh2) cause).b == 1) {
                                                oe3Var = new oe3(4, 0);
                                                b4 = 7;
                                                b5 = 6;
                                                b3 = 4;
                                                b6 = 13;
                                                b2 = 8;
                                            } else {
                                                b9 = 4;
                                                b10 = 8;
                                                oe3Var = new oe3(8, 0);
                                            }
                                        }
                                    }
                                    final PlaybackErrorEvent build = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                                    this.b.execute(new Runnable() { // from class: le3
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            pe3.this.j(build);
                                        }
                                    });
                                    i2 = 1;
                                    this.N = true;
                                    this.w = null;
                                    i3 = 2;
                                }
                            } else if (i8 == 1002) {
                                oe3Var = new oe3(21, 0);
                            } else if (cause instanceof cl1) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                    int B = et6.B(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (et6.A(B)) {
                                        case 6002:
                                            i9 = 24;
                                            break;
                                        case 6003:
                                            i9 = 28;
                                            break;
                                        case 6004:
                                            i9 = 25;
                                            break;
                                        case 6005:
                                            i9 = 26;
                                            break;
                                    }
                                    oe3Var3 = new oe3(i9, B);
                                } else {
                                    oe3Var = cause3 instanceof MediaDrmResetException ? new oe3(27, 0) : cause3 instanceof NotProvisionedException ? new oe3(24, 0) : cause3 instanceof DeniedByServerException ? new oe3(29, 0) : cause3 instanceof hs6 ? new oe3(23, 0) : cause3 instanceof tb1 ? new oe3(28, 0) : new oe3(30, 0);
                                }
                            } else if ((cause instanceof cu1) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                oe3Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new oe3(32, 0) : new oe3(31, 0);
                            } else {
                                b = 9;
                                oe3Var = new oe3(9, 0);
                            }
                            b6 = 13;
                            b2 = 8;
                            b3 = 4;
                            b4 = 7;
                            b5 = 6;
                            final PlaybackErrorEvent build2 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                            this.b.execute(new Runnable() { // from class: le3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pe3.this.j(build2);
                                }
                            });
                            i2 = 1;
                            this.N = true;
                            this.w = null;
                            i3 = 2;
                        }
                        b4 = b7;
                        b5 = b8;
                        b3 = b9;
                        b2 = b10;
                        b6 = 13;
                        final PlaybackErrorEvent build22 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                        this.b.execute(new Runnable() { // from class: le3
                            @Override // java.lang.Runnable
                            public final void run() {
                                pe3.this.j(build22);
                            }
                        });
                        i2 = 1;
                        this.N = true;
                        this.w = null;
                        i3 = 2;
                    }
                    oe3Var = oe3Var3;
                } else {
                    b = 9;
                    b2 = 8;
                    b3 = 4;
                    b4 = 7;
                    b5 = 6;
                    if (z) {
                        if (i == 0 || i == 1) {
                            oe3Var = new oe3(35, 0);
                        } else if (i == 3) {
                            oe3Var = new oe3(15, 0);
                        } else if (i == 2) {
                            oe3Var = new oe3(23, 0);
                        }
                        b6 = 13;
                        final PlaybackErrorEvent build222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                        this.b.execute(new Runnable() { // from class: le3
                            @Override // java.lang.Runnable
                            public final void run() {
                                pe3.this.j(build222);
                            }
                        });
                        i2 = 1;
                        this.N = true;
                        this.w = null;
                        i3 = 2;
                    }
                    if (cause instanceof t83) {
                        b6 = 13;
                        oe3Var2 = new oe3(13, et6.B(((t83) cause).d));
                    } else {
                        b6 = 13;
                        if (cause instanceof r83) {
                            oe3Var = new oe3(14, ((r83) cause).a);
                        } else if (cause instanceof OutOfMemoryError) {
                            oe3Var = new oe3(14, 0);
                        } else if (cause instanceof uo) {
                            oe3Var = new oe3(17, 0);
                        } else if (cause instanceof xo) {
                            oe3Var2 = new oe3(18, ((xo) cause).a);
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (et6.A(errorCode)) {
                                case 6002:
                                    i9 = 24;
                                    break;
                                case 6003:
                                    i9 = 28;
                                    break;
                                case 6004:
                                    i9 = 25;
                                    break;
                                case 6005:
                                    i9 = 26;
                                    break;
                            }
                            oe3Var2 = new oe3(i9, errorCode);
                        } else {
                            oe3Var = new oe3(22, 0);
                        }
                        final PlaybackErrorEvent build2222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                        this.b.execute(new Runnable() { // from class: le3
                            @Override // java.lang.Runnable
                            public final void run() {
                                pe3.this.j(build2222);
                            }
                        });
                        i2 = 1;
                        this.N = true;
                        this.w = null;
                        i3 = 2;
                    }
                    oe3Var = oe3Var2;
                    final PlaybackErrorEvent build22222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
                    this.b.execute(new Runnable() { // from class: le3
                        @Override // java.lang.Runnable
                        public final void run() {
                            pe3.this.j(build22222);
                        }
                    });
                    i2 = 1;
                    this.N = true;
                    this.w = null;
                    i3 = 2;
                }
            }
            b6 = 13;
            b = 9;
            b2 = 8;
            b3 = 4;
            b4 = 7;
            b5 = 6;
            final PlaybackErrorEvent build222222 = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(elapsedRealtime - this.e).setErrorCode(oe3Var.a).setSubErrorCode(oe3Var.b).setException(hx4Var).build();
            this.b.execute(new Runnable() { // from class: le3
                @Override // java.lang.Runnable
                public final void run() {
                    pe3.this.j(build222222);
                }
            });
            i2 = 1;
            this.N = true;
            this.w = null;
            i3 = 2;
        }
        if (ni3Var.g(i3)) {
            nm6 Y = xr1Var.Y();
            boolean a2 = Y.a(i3);
            boolean a3 = Y.a(i2);
            boolean a4 = Y.a(3);
            if (a2 || a3 || a4) {
                if (a2) {
                    b11 = b3;
                    t02Var = null;
                } else {
                    t02Var = null;
                    if (Objects.equals(this.E, (Object) null)) {
                        b11 = b3;
                    } else {
                        int i10 = this.E == null ? 1 : 0;
                        this.E = null;
                        b11 = b3;
                        t(1, elapsedRealtime, null, i10);
                    }
                }
                if (!a3 && !Objects.equals(this.F, t02Var)) {
                    int i11 = this.F == null ? 1 : 0;
                    this.F = t02Var;
                    t(0, elapsedRealtime, t02Var, i11);
                }
                if (!a4 && !Objects.equals(this.G, t02Var)) {
                    int i12 = this.G == null ? 1 : 0;
                    this.G = t02Var;
                    t(2, elapsedRealtime, t02Var, i12);
                }
                r9 = null;
                if (a(this.x)) {
                    gg ggVar = this.x;
                    t02 t02Var2 = (t02) ggVar.c;
                    if (t02Var2.B != -1) {
                        int i13 = ggVar.b;
                        if (!Objects.equals(this.E, t02Var2)) {
                            int i14 = (this.E == null && i13 == 0) ? 1 : i13;
                            this.E = t02Var2;
                            t(1, elapsedRealtime, t02Var2, i14);
                        }
                        this.x = r9;
                    }
                }
                if (a(this.y)) {
                    gg ggVar2 = this.y;
                    t02 t02Var3 = (t02) ggVar2.c;
                    int i15 = ggVar2.b;
                    if (!Objects.equals(this.F, t02Var3)) {
                        int i16 = (this.F == null && i15 == 0) ? 1 : i15;
                        this.F = t02Var3;
                        t(0, elapsedRealtime, t02Var3, i16);
                    }
                    this.y = r9;
                }
                if (a(this.z)) {
                    gg ggVar3 = this.z;
                    t02 t02Var4 = (t02) ggVar3.c;
                    int i17 = ggVar3.b;
                    if (!Objects.equals(this.G, t02Var4)) {
                        int i18 = (this.G == null && i17 == 0) ? 1 : i17;
                        this.G = t02Var4;
                        t(2, elapsedRealtime, t02Var4, i18);
                    }
                    this.z = r9;
                }
                switch (z11.g(this.a).h()) {
                    case 0:
                        b12 = 0;
                        break;
                    case 1:
                        b12 = b;
                        break;
                    case 2:
                        b12 = 2;
                        break;
                    case 3:
                        b12 = b11;
                        break;
                    case 4:
                        b12 = 5;
                        break;
                    case 5:
                        b12 = b5;
                        break;
                    case 6:
                    case 8:
                    default:
                        b12 = 1;
                        break;
                    case 7:
                        b12 = 3;
                        break;
                    case 9:
                        b12 = b2;
                        break;
                    case 10:
                        b12 = b4;
                        break;
                }
                if (b12 != this.v) {
                    this.v = b12;
                    final NetworkEvent build3 = new NetworkEvent.Builder().setNetworkType(b12).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                    this.b.execute(new Runnable() { // from class: ke3
                        @Override // java.lang.Runnable
                        public final void run() {
                            pe3.this.f(build3);
                        }
                    });
                }
                if (xr1Var.g() != 2) {
                    this.H = false;
                }
                if (xr1Var.N() != null) {
                    this.J = false;
                    b13 = 10;
                } else {
                    b13 = 10;
                    if (ni3Var.g(10)) {
                        this.J = true;
                    }
                }
                int g = xr1Var.g();
                if (!this.H) {
                    b13 = 5;
                } else if (this.J) {
                    b13 = b6;
                } else if (g == b11) {
                    b13 = 11;
                } else if (g == 2) {
                    byte b14 = this.t;
                    if (b14 == 0 || b14 == 2 || b14 == 12) {
                        b13 = 2;
                    } else if (!xr1Var.k()) {
                        b13 = b4;
                    } else if (xr1Var.n0() == 0) {
                        b13 = b5;
                    }
                } else {
                    b13 = 3;
                    if (g != 3) {
                        z2 = true;
                        b13 = (g != 1 || this.t == 0) ? this.t : (byte) 12;
                        if (this.t != b13) {
                            this.t = b13;
                            this.N = z2;
                            final PlaybackStateEvent build4 = new PlaybackStateEvent.Builder().setState(this.t).setTimeSinceCreatedMillis(elapsedRealtime - this.e).build();
                            this.b.execute(new Runnable() { // from class: ne3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    pe3.this.l(build4);
                                }
                            });
                        }
                        if (ni3Var.g(1028)) {
                            md1 md1Var2 = this.c;
                            wc wcVar3 = (wc) ((SparseArray) ni3Var.c).get(1028);
                            wcVar3.getClass();
                            md1Var2.b(wcVar3);
                            return;
                        }
                        return;
                    }
                    if (!xr1Var.k()) {
                        b13 = b11;
                    } else if (xr1Var.n0() != 0) {
                        b13 = b;
                    }
                }
                z2 = true;
                if (this.t != b13) {
                }
                if (ni3Var.g(1028)) {
                }
            }
        }
        b11 = b3;
        r9 = null;
        if (a(this.x)) {
        }
        if (a(this.y)) {
        }
        if (a(this.z)) {
        }
        switch (z11.g(this.a).h()) {
        }
        if (b12 != this.v) {
        }
        if (xr1Var.g() != 2) {
        }
        if (xr1Var.N() != null) {
        }
        int g2 = xr1Var.g();
        if (!this.H) {
        }
        z2 = true;
        if (this.t != b13) {
        }
        if (ni3Var.g(1028)) {
        }
    }

    public final /* synthetic */ void j(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override // xc
    public final void k(wc wcVar, int i, long j) {
        uk3 uk3Var = wcVar.d;
        if (uk3Var != null) {
            String d = this.c.d(wcVar.b, uk3Var);
            HashMap hashMap = this.n;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.l;
            Long l2 = (Long) hashMap2.get(d);
            hashMap.put(d, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            hashMap2.put(d, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    public final /* synthetic */ void l(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override // xc
    public final void m(uv6 uv6Var) {
        gg ggVar = this.x;
        if (ggVar != null) {
            t02 t02Var = (t02) ggVar.c;
            if (t02Var.B == -1) {
                s02 a = t02Var.a();
                a.z = uv6Var.a;
                a.A = uv6Var.b;
                this.x = new gg(new t02(a), ggVar.b, (String) ggVar.d);
            }
        }
    }

    public final /* synthetic */ void n(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void o(kg6 kg6Var, uk3 uk3Var) {
        int b;
        PlaybackMetrics.Builder builder = this.r;
        if (uk3Var == null || (b = kg6Var.b(uk3Var.a)) == -1) {
            return;
        }
        hg6 hg6Var = this.h;
        int i = 0;
        kg6Var.f(b, hg6Var, false);
        int i2 = hg6Var.c;
        jg6 jg6Var = this.f;
        kg6Var.n(i2, jg6Var);
        ud3 ud3Var = jg6Var.b.b;
        if (ud3Var != null) {
            int M = et6.M(ud3Var.a, ud3Var.b);
            i = M != 0 ? M != 1 ? M != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (jg6Var.l != -9223372036854775807L && !jg6Var.j && !jg6Var.h && !jg6Var.a()) {
            builder.setMediaDurationMillis(et6.i0(jg6Var.l));
        }
        builder.setPlaybackType(jg6Var.a() ? 2 : 1);
        this.N = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xc
    public final void onPositionDiscontinuity(wc wcVar, yx4 yx4Var, yx4 yx4Var2, int i) {
        if (i == 1) {
            this.H = true;
        }
        this.s = (byte) (i);
    }

    @Override // xc
    public final void onRenderedFirstFrame(wc wcVar, Object obj, long j) {
    }

    @Override // xc
    public final void onSeekStarted(wc wcVar) {
    }

    public final void p(wc wcVar, String str) {
        uk3 uk3Var = wcVar.d;
        if (uk3Var == null || !uk3Var.c()) {
            c();
            this.p = str;
            this.r = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            o(wcVar.b, uk3Var);
        }
    }

    @Override // xc
    public final void q(wc wcVar, de3 de3Var) {
        uk3 uk3Var = wcVar.d;
        if (uk3Var != null) {
            t02 t02Var = de3Var.c;
            t02Var.getClass();
            int i = de3Var.d;
            kg6 kg6Var = wcVar.b;
            uk3Var.getClass();
            gg ggVar = new gg(t02Var, i, this.c.d(kg6Var, uk3Var));
            int i2 = de3Var.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.y = ggVar;
                    return;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    this.z = ggVar;
                    return;
                }
            }
            this.x = ggVar;
        }
    }

    @Override // xc
    public final void r(hx4 hx4Var) {
        this.w = hx4Var;
    }

    public final void s(wc wcVar, String str) {
        uk3 uk3Var = wcVar.d;
        if ((uk3Var == null || !uk3Var.c()) && str.equals(this.p)) {
            c();
        }
        this.l.remove(str);
        this.n.remove(str);
    }

    public final void t(int i, long j, t02 t02Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (t02Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = t02Var.s;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = t02Var.t;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = t02Var.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = t02Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = t02Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = t02Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = t02Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = t02Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = t02Var.d;
            if (str4 != null) {
                String str5 = et6.a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = t02Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.N = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() { // from class: je3
            @Override // java.lang.Runnable
            public final void run() {
                pe3.this.n(build);
            }
        });
    }
}
