package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

public final class dd1 {
    public static final gb5 q;
    public final jg6 a;
    public final hg6 b;
    public final fu c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final wj2 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        qj2 qj2Var = sj2.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        mx8.a(6, objArr);
        q = sj2.o(6, objArr);
    }

    public dd1(fu fuVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a(i5, 0, "bufferForPlaybackMs", "0");
        a(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(i, i5, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i3, i, "maxBufferMs", "minBufferMs");
        a(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = new jg6();
        this.b = new hg6();
        this.c = fuVar;
        this.d = et6.T(i);
        this.e = et6.T(i2);
        this.f = et6.T(i3);
        this.g = et6.T(i4);
        this.h = et6.T(i5);
        this.i = et6.T(i6);
        this.j = et6.T(i7);
        this.k = et6.T(i8);
        this.l = z;
        this.m = et6.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = wj2.a(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        wy8.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ey4 ey4Var) {
        int i;
        cd1 cd1Var = (cd1) this.o.get(ey4Var);
        cd1Var.getClass();
        synchronized (cd1Var) {
            i = cd1Var.d;
        }
        return i << 16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(iy2 iy2Var) {
        ey4 player = iy2Var.a;
        cd1 state = (cd1) this.o.get(player);
        state.getClass();
        int allocatedBytes = b(player);
        cd1 targetState = (cd1) this.o.get(player);
        targetState.getClass();
        boolean targetReached = allocatedBytes >= targetState.c;
        if (player.equals(ey4.c)) {
            return !targetReached;
        }
        kg6 timeline = iy2Var.b;
        ud3 media = timeline.m(timeline.g(iy2Var.c.a, this.b).c, this.a, 0L).b.b;
        boolean local = false;
        if (media != null) {
            String scheme = media.a.getScheme();
            local = TextUtils.isEmpty(scheme) || q.contains(scheme);
        }
        long minBuffer = local ? this.e : this.d;
        long maxBuffer = local ? this.g : this.f;
        if (iy2Var.e > 1.0f) {
            minBuffer = Math.min(et6.D(iy2Var.e, minBuffer), maxBuffer);
        }
        minBuffer = Math.max(minBuffer, 500000L);
        if (iy2Var.d < minBuffer) {
            boolean prioritizeTime = local && this.l;
            Runtime runtime = Runtime.getRuntime();
            long maxMemory = runtime.maxMemory();
            boolean enoughMemory = true;
            if (runtime.totalMemory() >= maxMemory) {
                long freeMemory = runtime.freeMemory();
                int allocatorBytes;
                synchronized (this.c) {
                    allocatorBytes = this.c.c << 16;
                }
                enoughMemory = freeMemory + allocatorBytes >= maxMemory / 25;
            }
            state.b = (prioritizeTime && enoughMemory) || !targetReached;
            if (!state.b && prioritizeTime && !enoughMemory) {
                ak7.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!state.b && iy2Var.d < 500000L) {
                ak7.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (iy2Var.d >= maxBuffer || targetReached) {
            state.b = false;
        }
        return state.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        fu fuVar = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (fuVar) {
                fuVar.D(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((cd1) it.next()).c;
            }
            fuVar.D(i);
        }
    }
}
