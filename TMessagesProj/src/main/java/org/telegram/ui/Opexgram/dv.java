package org.telegram.ui.Opexgram;
import java.util.Objects;

public abstract class dv implements cc5, ec5 {
    private qu0 clock;
    private fc5 configuration;
    private int index;
    private long lastResetPositionUs;
    private uk3 mediaPeriodId;
    private ey4 playerId;
    private dc5 rendererCapabilitiesListener;
    private int state;
    private ij5 stream;
    private t02[] streamFormats;
    private boolean streamIsFinal;
    private long streamOffsetUs;
    private boolean throwRendererExceptionIsExecuting;
    private final int trackType;
    private final Object lock = new Object();
    private final v02 formatHolder = new v02();
    private long readingPositionUs = Long.MIN_VALUE;
    private kg6 timeline = kg6.a;
    private long streamEndPositionUs = -9223372036854775807L;

    public dv(int i) {
        this.trackType = i;
    }

    public final void c() {
        uk3 uk3Var;
        if (this.timeline.p() || (uk3Var = this.mediaPeriodId) == null) {
            this.streamEndPositionUs = -9223372036854775807L;
            return;
        }
        int b = this.timeline.b(uk3Var.a);
        if (b == -1) {
            this.streamEndPositionUs = -9223372036854775807L;
            return;
        }
        this.streamEndPositionUs = this.timeline.f(b, new hg6(), false).d;
        int i = uk3Var.b;
        if (i != -1) {
            this.streamEndPositionUs = t6.c.a(i).e[uk3Var.c];
            return;
        }
        int i2 = uk3Var.e;
        if (i2 != -1) {
            t6.c.a(i2).getClass();
            this.streamEndPositionUs = 0L;
        }
    }

    @Override // ec5
    public final void clearListener() {
        synchronized (this.lock) {
            this.rendererCapabilitiesListener = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gr1 createRendererException(Throwable th, t02 t02Var, boolean z, int i) {
        int i2 = 0;
        if (t02Var != null && !this.throwRendererExceptionIsExecuting) {
            this.throwRendererExceptionIsExecuting = true;
            try { if (false) OpexgramThrow.declare(gr1.class);
                i2 = supportsFormat(t02Var) & 7;
            } catch (gr1 unused) {
            } finally {
                this.throwRendererExceptionIsExecuting = false;
            }
            return new gr1(1, th, i, getName(), getIndex(), t02Var, t02Var != null ? 4 : i2, this.mediaPeriodId, z);
        }
        i2 = 4;
        return new gr1(1, th, i, getName(), getIndex(), t02Var, t02Var != null ? 4 : i2, this.mediaPeriodId, z);
    }

    @Override // cc5
    public final void disable() {
        wy8.p(this.state == 1);
        v02 v02Var = this.formatHolder;
        v02Var.a = null;
        v02Var.b = null;
        this.state = 0;
        this.stream = null;
        this.streamFormats = null;
        this.streamIsFinal = false;
        onDisabled();
        this.mediaPeriodId = null;
        this.streamEndPositionUs = -9223372036854775807L;
    }

    @Override // cc5
    public final void enable(fc5 fc5Var, t02[] t02VarArr, ij5 ij5Var, long j, boolean z, boolean z2, long j2, long j3, uk3 uk3Var) throws gr1 {
        wy8.p(this.state == 0);
        this.configuration = fc5Var;
        this.mediaPeriodId = uk3Var;
        this.state = 1;
        onEnabled(z, z2);
        replaceStream(t02VarArr, ij5Var, j2, j3, uk3Var);
        this.streamIsFinal = false;
        this.lastResetPositionUs = j2;
        this.readingPositionUs = j2;
        onPositionReset(j2, z, true);
    }

    @Override // cc5
    public void enableMayRenderStartOfStream() {
    }

    public final qu0 getClock() {
        qu0 qu0Var = this.clock;
        qu0Var.getClass();
        return qu0Var;
    }

    public final fc5 getConfiguration() {
        fc5 fc5Var = this.configuration;
        fc5Var.getClass();
        return fc5Var;
    }

    @Override // cc5
    public long getDurationToProgressUs(long j, long j2) {
        if (getState() == 1) {
            return (isReady() || isEnded()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public final v02 getFormatHolder() {
        v02 v02Var = this.formatHolder;
        v02Var.a = null;
        v02Var.b = null;
        return v02Var;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getLastResetPositionUs() {
        return this.lastResetPositionUs;
    }

    @Override // cc5
    public l83 getMediaClock() {
        return null;
    }

    public final uk3 getMediaPeriodId() {
        return this.mediaPeriodId;
    }

    public final ey4 getPlayerId() {
        ey4 ey4Var = this.playerId;
        ey4Var.getClass();
        return ey4Var;
    }

    @Override // cc5
    public final long getReadingPositionUs() {
        return this.readingPositionUs;
    }

    @Override // cc5
    public final int getState() {
        return this.state;
    }

    @Override // cc5
    public final ij5 getStream() {
        return this.stream;
    }

    public final long getStreamEndPositionUs() {
        return this.streamEndPositionUs;
    }

    public final t02[] getStreamFormats() {
        t02[] t02VarArr = this.streamFormats;
        t02VarArr.getClass();
        return t02VarArr;
    }

    public final long getStreamOffsetUs() {
        return this.streamOffsetUs;
    }

    public final kg6 getTimeline() {
        return this.timeline;
    }

    @Override // cc5, ec5
    public final int getTrackType() {
        return this.trackType;
    }

    @Override // cc5
    public final boolean hasReadStreamToEnd() {
        return this.readingPositionUs == Long.MIN_VALUE;
    }

    @Override // cc5
    public final void init(int i, ey4 ey4Var, qu0 qu0Var) {
        this.index = i;
        this.playerId = ey4Var;
        this.clock = qu0Var;
        onInit();
    }

    @Override // cc5
    public final boolean isCurrentStreamFinal() {
        return this.streamIsFinal;
    }

    @Override // cc5
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    public final boolean isSourceReady() {
        if (hasReadStreamToEnd()) {
            return this.streamIsFinal;
        }
        ij5 ij5Var = this.stream;
        ij5Var.getClass();
        return ij5Var.isReady();
    }

    @Override // cc5
    public final void maybeThrowStreamError() {
        try {
        ij5 ij5Var = this.stream;
        ij5Var.getClass();
        ij5Var.b();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public abstract void onDisabled();

    public abstract void onPositionReset(long j, boolean z, boolean z2) throws gr1;

    public final void onRendererCapabilitiesChanged() {
        dc5 dc5Var;
        synchronized (this.lock) {
            dc5Var = this.rendererCapabilitiesListener;
        }
        if (dc5Var != null) {
            ((oe1) dc5Var).g.getClass();
        }
    }

    public final int readSource(v02 v02Var, la1 la1Var, int i) {
        boolean z = (i & 1) != 0;
        ij5 ij5Var = this.stream;
        ij5Var.getClass();
        int n = ij5Var.n(v02Var, la1Var, i);
        if (n == -4) {
            if (la1Var.isEndOfStream()) {
                if (!z) {
                    this.readingPositionUs = Long.MIN_VALUE;
                }
                return this.streamIsFinal ? -4 : -3;
            }
            long j = la1Var.e + this.streamOffsetUs;
            la1Var.e = j;
            if (!z) {
                this.readingPositionUs = Math.max(this.readingPositionUs, j);
                return n;
            }
        } else if (n == -5) {
            t02 t02Var = v02Var.b;
            t02Var.getClass();
            long j2 = t02Var.y;
            if (j2 != Long.MAX_VALUE) {
                s02 a = t02Var.a();
                a.x = j2 + this.streamOffsetUs;
                v02Var.b = new t02(a);
            }
        }
        return n;
    }

    @Override // cc5
    public final void release() {
        wy8.p(this.state == 0);
        onRelease();
    }

    @Override // cc5
    public final void replaceStream(t02[] t02VarArr, ij5 ij5Var, long j, long j2, uk3 uk3Var) {
        wy8.p(!this.streamIsFinal);
        this.stream = ij5Var;
        this.mediaPeriodId = uk3Var;
        c();
        if (this.readingPositionUs == Long.MIN_VALUE) {
            this.readingPositionUs = j;
        }
        this.streamFormats = t02VarArr;
        this.streamOffsetUs = j2;
        onStreamChanged(t02VarArr, j, j2, uk3Var);
    }

    @Override // cc5
    public final void reset() {
        wy8.p(this.state == 0);
        v02 v02Var = this.formatHolder;
        v02Var.a = null;
        v02Var.b = null;
        onReset();
    }

    @Override // cc5
    public final void resetPosition(long j, boolean z) throws gr1 {
        this.streamIsFinal = false;
        this.lastResetPositionUs = j;
        this.readingPositionUs = j;
        if (!z) {
            z = skipSource(j) != 0;
        }
        onPositionReset(j, false, z);
    }

    @Override // cc5
    public final void setCurrentStreamFinal() {
        this.streamIsFinal = true;
    }

    @Override // ec5
    public final void setListener(dc5 dc5Var) {
        synchronized (this.lock) {
            this.rendererCapabilitiesListener = dc5Var;
        }
    }

    @Override // cc5
    public void setPlaybackSpeed(float f, float f2) {
    }

    @Override // cc5
    public final void setTimeline(kg6 kg6Var) {
        if (Objects.equals(this.timeline, kg6Var)) {
            return;
        }
        this.timeline = kg6Var;
        c();
        onTimelineChanged(this.timeline);
    }

    public int skipSource(long j) {
        ij5 ij5Var = this.stream;
        ij5Var.getClass();
        return ij5Var.m(j - this.streamOffsetUs);
    }

    @Override // cc5
    public final void start() {
        wy8.p(this.state == 1);
        this.state = 2;
        onStarted();
    }

    @Override // cc5
    public final void stop() {
        wy8.p(this.state == 2);
        this.state = 1;
        onStopped();
    }

    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }

    @Override // cc5
    public boolean supportsResetPositionWithoutKeyFrameReset(long j) {
        return false;
    }

    @Override // cc5
    public final ec5 getCapabilities() {
        return this;
    }

    public void onInit() {
    }

    public void onRelease() {
    }

    public void onReset() {
    }

    public void onStarted() {
    }

    public void onStopped() {
    }

    public void onTimelineChanged(kg6 kg6Var) {
    }

    @Override // hy4
    public void handleMessage(int i, Object obj) {
    }

    public void onEnabled(boolean z, boolean z2) {
    }

    public final gr1 createRendererException(Throwable th, t02 t02Var, int i) {
        return createRendererException(th, t02Var, false, i);
    }

    public void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
    }
}
