package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class jg2 implements ny2, ry2, ar5, zs1, fj5 {
    public static final Set l0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final Map F;
    public bt0 G;
    public ig2[] H;
    public int[] I;
    public final HashSet J;
    public final SparseIntArray K;
    public hg2 L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public t02 R;
    public t02 S;
    public boolean T;
    public cm6 U;
    public Set V;
    public int[] W;
    public int X;
    public boolean Y;
    public boolean[] Z;
    public final String a;
    public boolean[] a0;
    public final byte b;
    public long b0;
    public final zd7 c;
    public long c0;
    public final gf2 d;
    public boolean d0;
    public final di e;
    public boolean e0;
    public final t02 f;
    public boolean f0;
    public long g0;
    public final jl1 h;
    public boolean h0;
    public long i0;
    public bl1 j0;
    public if2 k0;
    public final gl1 l;
    public final kf9 n;
    public final di p;
    public final gg r;
    public final int s;
    public final zk t;
    public final ArrayList v;
    public final List w;
    public final gg2 x;
    public final gg2 y;
    public final Handler z;

    public jg2(String str, int i, zd7 zd7Var, gf2 gf2Var, Map map, di diVar, long j, t02 t02Var, jl1 jl1Var, gl1 gl1Var, kf9 kf9Var, gg ggVar, int i2, ob5 ob5Var) {
        this.a = str;
        this.b = (byte) i;
        this.c = zd7Var;
        this.d = gf2Var;
        this.F = map;
        this.e = diVar;
        this.f = t02Var;
        this.h = jl1Var;
        this.l = gl1Var;
        this.n = kf9Var;
        this.r = ggVar;
        this.s = i2;
        this.p = ob5Var != null ? new di((Object) ob5Var, (byte) 2) : new di("Loader:HlsSampleStreamWrapper");
        zk zkVar = new zk();
        zkVar.c = null;
        zkVar.b = false;
        zkVar.d = null;
        this.t = zkVar;
        this.I = new int[0];
        Set set = l0;
        this.J = new HashSet(set.size());
        this.K = new SparseIntArray(set.size());
        this.H = new ig2[0];
        this.a0 = new boolean[0];
        this.Z = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.v = arrayList;
        this.w = Collections.unmodifiableList(arrayList);
        this.E = new ArrayList();
        this.x = new gg2(this, (byte) 0);
        this.y = new gg2(this, (byte) 1);
        this.z = et6.q(null);
        this.b0 = j;
        this.c0 = j;
        this.g0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static wj1 n(int i, int i2) {
        ak7.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wj1();
    }

    public static t02 x(t02 t02Var, t02 t02Var2, boolean z) {
        String b;
        if (t02Var == null) {
            return t02Var2;
        }
        String str = t02Var.l;
        String str2 = t02Var2.t;
        int h = ev3.h(str2);
        if (et6.v(h, str) == 1) {
            b = et6.w(h, str);
            str2 = ev3.d(b);
        } else {
            b = ev3.b(str, str2);
        }
        t02Var2.o = t02Var.o;
        t02Var2.p = t02Var.p;
        t02Var2.q = t02Var.q;
        t02Var2.r = t02Var.r;
        s02 a = t02Var2.a();
        a.a = t02Var.a;
        a.b = t02Var.b;
        a.c = sj2.q(t02Var.c);
        a.d = t02Var.d;
        a.e = t02Var.e;
        a.f = t02Var.f;
        a.i = z ? t02Var.i : -1;
        a.j = z ? t02Var.j : -1;
        a.k = b;
        a.q = t02Var.q;
        a.o = t02Var.p;
        a.n = t02Var.o;
        a.p = t02Var.r;
        if (h == 2) {
            a.z = t02Var.A;
            a.A = t02Var.B;
            a.a(t02Var.F);
        }
        if (str2 != null) {
            a.s = ev3.n(str2);
        }
        int i = t02Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        tu3 tu3Var = t02Var.m;
        if (tu3Var != null) {
            tu3 tu3Var2 = t02Var2.m;
            if (tu3Var2 != null) {
                tu3Var = tu3Var2.b(tu3Var);
            }
            a.l = tu3Var;
        }
        return new t02(a);
    }

    public final boolean B() {
        return this.c0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.T && this.W == null && this.O) {
            int i2 = 0;
            for (ig2 ig2Var : this.H) {
                if (ig2Var.r() == null) {
                    return;
                }
            }
            cm6 cm6Var = this.U;
            if (cm6Var != null) {
                int i3 = cm6Var.a;
                int[] iArr = new int[i3];
                this.W = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ig2[] ig2VarArr = this.H;
                        if (i5 < ig2VarArr.length) {
                            t02 r = ig2VarArr[i5].r();
                            r.getClass();
                            t02 t02Var = this.U.a(i4).d[0];
                            String str = r.t;
                            String str2 = t02Var.t;
                            int h = ev3.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || r.T == t02Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ev3.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.W[i4] = i5;
                }
                ArrayList arrayList = this.E;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((fg2) obj).c();
                }
                return;
            }
            int length = this.H.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                t02 r2 = this.H[i6].r();
                r2.getClass();
                String str3 = r2.t;
                if (ev3.m(str3)) {
                    i9 = 2;
                } else if (!ev3.i(str3)) {
                    i9 = ev3.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            bm6 bm6Var = this.d.i;
            int i10 = bm6Var.a;
            this.X = -1;
            this.W = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.W[i11] = i11;
            }
            bm6[] bm6VarArr = new bm6[length];
            int i12 = 0;
            while (i12 < length) {
                t02 r3 = this.H[i12].r();
                r3.getClass();
                t02 t02Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    t02[] t02VarArr = new t02[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        t02 t02Var3 = bm6Var.d[i13];
                        if (i8 == 1 && t02Var2 != null) {
                            t02Var3 = t02Var3.d(t02Var2);
                        }
                        t02VarArr[i13] = i10 == 1 ? r3.d(t02Var3) : x(t02Var3, r3, true);
                    }
                    bm6VarArr[i12] = new bm6(str4, t02VarArr);
                    this.X = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ev3.i(r3.t)) {
                        t02Var2 = null;
                    }
                    StringBuilder l = yz4.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    s02 a = x(t02Var2, r3, false).a();
                    a.m = str4;
                    bm6VarArr[i12] = new bm6(sb, new t02(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.U = v(bm6VarArr);
            wy8.p(this.V == null);
            this.V = Collections.EMPTY_SET;
            this.P = true;
            this.c.t();
        }
    }

    public final void D() {
        try {
        this.p.b();
        gf2 gf2Var = this.d;
        rv rvVar = gf2Var.o;
        if (rvVar != null) {
            throw rvVar;
        }
        Uri uri = gf2Var.p;
        if (uri == null || !uri.equals(gf2Var.q)) {
            return;
        }
        gf2Var.g.k(gf2Var.p);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void E(bm6[] bm6VarArr, int... iArr) {
        this.U = v(bm6VarArr);
        this.V = new HashSet();
        for (int i : iArr) {
            this.V.add(this.U.a(i));
        }
        this.X = 0;
        this.z.post(new m72(this.c, (byte) 15));
        this.P = true;
    }

    public final void F() {
        for (ig2 ig2Var : this.H) {
            ig2Var.z(this.d0);
        }
        this.d0 = false;
    }

    public final boolean G(long j, boolean z) {
        if2 if2Var;
        int i;
        boolean C;
        this.b0 = j;
        if (B()) {
            this.c0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.v;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if2Var = (if2) arrayList.get(i2);
                if (if2Var.h == j) {
                    break;
                }
            }
        }
        if2Var = null;
        if (this.O && !z && !arrayList.isEmpty()) {
            int length = this.H.length;
            for (i = 0; i < length; i++) {
                ig2 ig2Var = this.H[i];
                if (if2Var != null) {
                    C = ig2Var.B(if2Var.e(i));
                } else {
                    long g = g();
                    C = ig2Var.C(j, g == Long.MIN_VALUE || j < g);
                }
                i = (C || (!this.a0[i] && this.Y)) ? i + 1 : 0;
            }
            return false;
        }
        this.c0 = j;
        this.f0 = false;
        arrayList.clear();
        di diVar = this.p;
        if (!diVar.L()) {
            diVar.d = null;
            F();
            return true;
        }
        if (this.O) {
            for (ig2 ig2Var2 : this.H) {
                ig2Var2.e();
            }
        }
        diVar.q();
        return true;
    }

    @Override // fj5
    public final void a() {
        this.z.post(this.x);
    }

    public final void b() {
        wy8.p(this.P);
        this.U.getClass();
        this.V.getClass();
    }

    @Override // ry2
    public final void c() {
        for (ig2 ig2Var : this.H) {
            ig2Var.z(true);
            dl1 dl1Var = ig2Var.h;
            if (dl1Var != null) {
                dl1Var.c(ig2Var.e);
                ig2Var.h = null;
                ig2Var.g = null;
            }
        }
    }

    @Override // zs1
    public final void endTracks() {
        this.h0 = true;
        this.z.post(this.y);
    }

    @Override // ny2
    public final void f(qy2 qy2Var, long j, long j2, boolean z) {
        bt0 bt0Var = (bt0) qy2Var;
        this.G = null;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.n.getClass();
        this.r.l(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        if (z) {
            return;
        }
        if (B() || this.Q == 0) {
            F();
        }
        if (this.Q > 0) {
            this.c.b(this);
        }
    }

    @Override // ar5
    public final long g() {
        if (B()) {
            return this.c0;
        }
        if (this.f0) {
            return Long.MIN_VALUE;
        }
        return z().l;
    }

    @Override // ar5
    public final boolean isLoading() {
        return this.p.L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ny2
    public final void j(qy2 qy2Var, long j, long j2) {
        bt0 bt0Var = (bt0) qy2Var;
        this.G = null;
        if (bt0Var instanceof cf2) {
            cf2 cf2Var = (cf2) bt0Var;
            byte[] bArr = cf2Var.p;
            gf2 gf2Var = this.d;
            gf2Var.n = bArr;
            w72 w72Var = gf2Var.k;
            Uri uri = cf2Var.b.a;
            byte[] bArr2 = cf2Var.s;
            bArr2.getClass();
            s32 s32Var = (s32) w72Var.b;
            uri.getClass();
        }
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        y56 y56Var = bt0Var.n;
        ly2Var.d = y56Var.c;
        ly2Var.e = y56Var.d;
        ly2Var.f = j2;
        ly2Var.g = y56Var.b;
        my2 my2Var = new my2(ly2Var);
        this.n.getClass();
        this.r.o(my2Var, bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l);
        if (this.P) {
            this.c.b(this);
            return;
        }
        yy2 yy2Var = new yy2();
        yy2Var.a = this.b0;
        s(new zy2(yy2Var));
    }

    public final boolean m(int i) {
        for (int index = i; index < this.v.size(); index++) {
            if (((if2) this.v.get(index)).X) {
                return false;
            }
        }
        if2 chunk = (if2) this.v.get(i);
        for (int index = 0; index < this.H.length; index++) {
            int firstSample = chunk.e(index);
            if (this.H[index].o() > firstSample) {
                return false;
            }
        }
        return true;
    }

    @Override // ny2
    public final void p(qy2 qy2Var, long j, long j2, int i) {
        bt0 bt0Var = (bt0) qy2Var;
        ly2 ly2Var = new ly2(bt0Var.a, bt0Var.b, j);
        if (i != 0) {
            y56 y56Var = bt0Var.n;
            ly2Var.d = y56Var.c;
            ly2Var.e = y56Var.d;
            ly2Var.f = j2;
            ly2Var.g = y56Var.b;
        }
        this.r.s(new my2(ly2Var), bt0Var.c, this.b, bt0Var.d, bt0Var.e, bt0Var.f, bt0Var.h, bt0Var.l, i);
    }

    @Override // ar5
    public final boolean s(zy2 position) {
        if (this.f0 || this.p.L() || this.p.H()) {
            return false;
        }
        di loader = this.p;
        long loadPosition;
        long bufferedPosition;
        List queue;
        if (B()) {
            queue = Collections.EMPTY_LIST;
            loadPosition = this.c0;
            for (ig2 sampleQueue : this.H) {
                sampleQueue.t = this.c0;
            }
            bufferedPosition = loadPosition;
        } else {
            if2 last = z();
            if (last.T && last.f()) {
                long duration = last.W;
                loadPosition = duration != -9223372036854775807L ? last.h + duration : -9223372036854775807L;
            } else {
                loadPosition = Math.max(this.b0, last.h);
            }
            bufferedPosition = this.b0;
            queue = this.w;
            if (this.O) {
                for (ig2 sampleQueue : this.H) {
                    bufferedPosition = Math.max(bufferedPosition, sampleQueue.m());
                }
            }
        }
        zk next = this.t;
        next.c = null;
        next.b = false;
        next.d = null;
        boolean allowEndOfStream = this.P || !queue.isEmpty();
        gf2 source = this.d;
        s32 keys = (s32) source.k.b;
        eg2[] variants = source.e;
        lc1 tracker = source.g;
        if2 previous = queue.isEmpty() ? null : (if2) is8.b(queue);
        int previousVariant = previous == null ? -1 : source.i.a(previous.d);
        long playbackPosition = position.a;
        long bufferedDuration = loadPosition - playbackPosition;
        long availableDuration = source.t != -9223372036854775807L ? source.t - playbackPosition : -9223372036854775807L;
        if (previous != null && !source.r) {
            long duration = previous.l - previous.h;
            bufferedDuration = Math.max(0L, bufferedDuration - duration);
            if (availableDuration != -9223372036854775807L) {
                availableDuration = Math.max(0L, availableDuration - duration);
            }
        }
        k83[] iterators = source.b(previous, loadPosition);
        boolean previousExcluded = previousVariant != -1
                && source.s.a(source.s.t(previousVariant), SystemClock.elapsedRealtime());
        source.s.b(playbackPosition, bufferedDuration, availableDuration, queue, iterators);
        int variant = source.s.l();
        boolean switching = previousVariant != variant;
        Uri playlistUri = variants[variant].b();
        hf2 steering = source.h;
        String pathway = steering != null && steering.k ? variants[variant].d : null;
        selection: {
            if (!tracker.h(playlistUri)) {
                next.d = playlistUri;
                source.q = playlistUri;
                break selection;
            }
            sf2 playlist = tracker.b(playlistUri, true);
            playlist.getClass();
            long start = playlist.h;
            source.r = playlist.c;
            source.t = playlist.o ? -9223372036854775807L : start + playlist.u - tracker.H;
            long playlistOffset = start - tracker.H;
            Pair selected = source.e(previous, switching, playlist, playlistOffset, loadPosition);
            long sequence = ((Long) selected.first).longValue();
            int part = ((Integer) selected.second).intValue();
            if (switching && !previousExcluded && previous != null) {
                ff2 candidate = null;
                if (sequence < playlist.k || ((candidate = gf2.f(playlist, sequence, part)) != null
                        && playlistOffset + candidate.a.e < bufferedPosition)) {
                    playlistUri = variants[previousVariant].b();
                    playlist = tracker.b(playlistUri, true);
                    playlist.getClass();
                    playlistOffset = playlist.h - tracker.H;
                    selected = source.e(previous, false, playlist, playlistOffset, loadPosition);
                    sequence = ((Long) selected.first).longValue();
                    part = ((Integer) selected.second).intValue();
                    variant = previousVariant;
                }
            }
            String baseUri = playlist.a;
            boolean independentSegments = playlist.c;
            long mediaSequence = playlist.k;
            sj2 segments = playlist.r;
            if (variant != previousVariant && previousVariant != -1) {
                Uri previousUri = variants[previousVariant].b();
                kc1 bundle = (kc1) tracker.d.get(previousUri);
                if (bundle != null) {
                    HashMap bundles = bundle.b;
                    wy8.p(bundles.containsKey(previousUri));
                    jc1 previousBundle = (jc1) bundles.get(previousUri);
                    previousBundle.getClass();
                    previousBundle.s = false;
                }
            }
            if (sequence < mediaSequence) {
                source.o = new rv();
                break selection;
            }
            ff2 selectedSegment = gf2.f(playlist, sequence, part);
            if (selectedSegment == null) {
                if (!playlist.o) {
                    next.d = playlistUri;
                    source.q = playlistUri;
                    break selection;
                }
                if (allowEndOfStream || segments.isEmpty()) {
                    next.b = true;
                    break selection;
                }
                selectedSegment = new ff2((qf2) is8.b(segments), mediaSequence + segments.size() - 1, -1);
            }
            boolean preload = selectedSegment.d;
            qf2 segment = selectedSegment.a;
            source.q = null;
            SystemClock.elapsedRealtime();
            pf2 initialization = segment.b;
            long relativeStart = segment.e;
            Uri initializationKeyUri = initialization == null || initialization.h == null
                    ? null : k39.d(baseUri, initialization.h);
            next.c = source.g(initializationKeyUri, true, variant);
            if (next.c != null) {
                break selection;
            }
            Uri mediaKeyUri = segment.h == null ? null : k39.d(baseUri, segment.h);
            next.c = source.g(mediaKeyUri, false, variant);
            if (next.c != null) {
                break selection;
            }
            boolean independent = segment instanceof nf2
                    ? ((nf2) segment).s || (selectedSegment.c == 0 && independentSegments)
                    : independentSegments;
            boolean splice;
            if (previous == null) {
                AtomicInteger unused = if2.Y;
                splice = false;
            } else if (playlistUri.equals(previous.t) && previous.T) {
                splice = false;
            } else {
                splice = !independent || playlistOffset + relativeStart < loadPosition;
            }
            if (splice && preload) {
                break selection;
            }
            hc1 extractorFactory = source.a;
            s81 dataSource = source.b;
            t02 format = source.f[variant];
            List captions = source.j;
            int reason = source.s.n();
            Object selectionData = source.s.q();
            boolean timestampMaster = source.m;
            j95 timestampProvider = source.d;
            byte[] mediaKey = mediaKeyUri == null ? null : (byte[]) keys.get(mediaKeyUri);
            byte[] initializationKey = initializationKeyUri == null ? null : (byte[]) keys.get(initializationKeyUri);
            ey4 playerId = source.l;
            AtomicInteger unused = if2.Y;
            Map headers = Collections.EMPTY_MAP;
            Uri mediaUri = k39.d(baseUri, segment.a);
            long offset = segment.n;
            long length = segment.p;
            int flags = preload ? 8 : 0;
            wy8.l(mediaUri, "The uri must be set.");
            y81 mediaSpec = new y81(mediaUri, 1, null, headers, offset, length, null, flags);
            boolean encrypted = mediaKey != null;
            byte[] iv = null;
            if (encrypted) {
                String value = segment.l;
                value.getClass();
                iv = if2.d(value);
            }
            s81 mediaSource;
            if (mediaKey != null) {
                iv.getClass();
                mediaSource = new h7(dataSource, mediaKey, iv);
            } else {
                mediaSource = dataSource;
            }
            initialization = segment.b;
            y81 initializationSpec;
            s81 initializationSource;
            boolean initializationEncrypted;
            if (initialization != null) {
                initializationEncrypted = initializationKey != null;
                byte[] initializationIv = null;
                if (initializationEncrypted) {
                    String value = initialization.l;
                    value.getClass();
                    initializationIv = if2.d(value);
                }
                Uri initializationUri = k39.d(baseUri, initialization.a);
                long initializationOffset = initialization.n;
                long initializationLength = initialization.p;
                wy8.l(initializationUri, "The uri must be set.");
                initializationSpec = new y81(initializationUri, 1, null, headers, initializationOffset, initializationLength, null, 0);
                if (initializationKey != null) {
                    initializationIv.getClass();
                    initializationSource = new h7(dataSource, initializationKey, initializationIv);
                } else {
                    initializationSource = dataSource;
                }
            } else {
                initializationSpec = null;
                initializationSource = null;
                initializationEncrypted = false;
            }
            long chunkStart = playlistOffset + relativeStart;
            long chunkEnd = chunkStart + segment.c;
            int discontinuity = playlist.j + segment.d;
            li2 id3Decoder;
            sr4 scratch;
            n50 extractor;
            if (previous != null) {
                y81 previousInitialization = previous.y;
                boolean sameInitialization = initializationSpec == previousInitialization
                        || (initializationSpec != null && previousInitialization != null
                        && initializationSpec.a.equals(previousInitialization.a)
                        && initializationSpec.e == previousInitialization.e);
                boolean samePlaylist = playlistUri.equals(previous.t) && previous.T;
                id3Decoder = previous.K;
                scratch = previous.L;
                extractor = sameInitialization && samePlaylist && !previous.V && previous.s == discontinuity ? previous.O : null;
            } else {
                id3Decoder = new li2(null);
                scratch = new sr4(10);
                extractor = null;
            }
            long chunkSequence = selectedSegment.b;
            int chunkPart = selectedSegment.c;
            boolean completeSegment = !preload;
            boolean gap = segment.r;
            SparseArray adjusters = (SparseArray) timestampProvider.b;
            qg6 adjuster = (qg6) adjusters.get(discontinuity);
            if (adjuster == null) {
                adjuster = new qg6(9223372036854775806L);
                adjusters.put(discontinuity, adjuster);
            }
            next.c = new if2(extractorFactory, mediaSource, mediaSpec, format, encrypted,
                    initializationSource, initializationSpec, initializationEncrypted, playlistUri,
                    captions, reason, selectionData, chunkStart, chunkEnd, chunkSequence, chunkPart,
                    completeSegment, discontinuity, gap, timestampMaster, adjuster, segment.f,
                    extractor, id3Decoder, scratch, splice, independent, playerId, pathway);
        }
        boolean endOfStream = next.b;
        bt0 chunk = (bt0) next.c;
        Uri refresh = (Uri) next.d;
        boolean beyondEnd = chunk != null && this.g0 != Long.MIN_VALUE && chunk.h >= this.g0;
        if (endOfStream || beyondEnd) {
            this.c0 = -9223372036854775807L;
            this.f0 = true;
            return true;
        }
        if (chunk == null) {
            if (refresh != null) {
                kc1 bundle = (kc1) ((jf2) this.c.a).b.d.get(refresh);
                if (bundle != null) {
                    bundle.e(refresh, true);
                }
            }
            return false;
        }
        if (chunk instanceof if2) {
            if2 media = (if2) chunk;
            ArrayList chunks = this.v;
            if (!chunks.isEmpty()) {
                if (!z().f()) {
                    y(chunks.size() - 1);
                }
                if (media.v && media.X) {
                    for (int index = chunks.size() - 1; index >= 0; index--) {
                        long start = ((if2) chunks.get(index)).h;
                        if (start < media.h) {
                            break;
                        }
                        if (start == media.h && m(index)) {
                            y(index);
                            media.X = false;
                            break;
                        }
                    }
                }
            }
            this.k0 = media;
            this.R = media.d;
            this.c0 = -9223372036854775807L;
            chunks.add(media);
            pj2 firstSamples = sj2.p();
            for (ig2 sampleQueue : this.H) {
                firstSamples.c(Integer.valueOf(sampleQueue.s()));
            }
            gb5 indices = firstSamples.f();
            media.P = this;
            media.U = indices;
            for (ig2 sampleQueue : this.H) {
                sampleQueue.getClass();
                sampleQueue.F = media.r;
                if (media.X) {
                    sampleQueue.J = true;
                }
            }
        }
        this.G = chunk;
        loader.W(chunk, this, this.n.m(chunk.c));
        return true;
    }

    @Override // ar5
    public final long t() {
        if (this.f0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.c0;
        }
        long j = this.b0;
        if2 z = z();
        if (!z.T) {
            ArrayList arrayList = this.v;
            z = arrayList.size() > 1 ? (if2) w80.i(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.l);
        }
        if (this.O) {
            for (ig2 ig2Var : this.H) {
                j = Math.max(j, ig2Var.l());
            }
        }
        return j;
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        boolean contains = l0.contains(Integer.valueOf(i2));
        HashSet seen = this.J;
        SparseIntArray indices = this.K;
        fm6 output = null;
        if (contains) {
            wy8.g(l0.contains(Integer.valueOf(i2)));
            int index = indices.get(i2, -1);
            if (index != -1) {
                if (seen.add(Integer.valueOf(i2))) {
                    this.I[index] = i;
                }
                output = this.I[index] == i ? this.H[index] : n(i, i2);
            }
        } else {
            for (int index = 0; index < this.H.length; index++) {
                if (this.I[index] == i) {
                    output = this.H[index];
                    break;
                }
            }
        }
        if (output == null) {
            if (this.h0) {
                return n(i, i2);
            }
            int length = this.H.length;
            boolean audioOrVideo = i2 == 1 || i2 == 2;
            ig2 queue = new ig2(this.e, this.h, this.l, this.F);
            queue.t = this.b0;
            if (audioOrVideo) {
                queue.L = this.j0;
                queue.C = true;
            }
            long offset = this.i0;
            if (queue.I != offset) {
                queue.I = offset;
                queue.C = true;
            }
            if (this.k0 != null) {
                queue.F = this.k0.r;
            }
            queue.f = this;
            int newLength = length + 1;
            this.I = Arrays.copyOf(this.I, newLength);
            this.I[length] = i;
            ig2[] previous = this.H;
            String unused = et6.a;
            ig2[] queues = Arrays.copyOf(previous, previous.length + 1);
            queues[previous.length] = queue;
            this.H = queues;
            this.a0 = Arrays.copyOf(this.a0, newLength);
            this.a0[length] = audioOrVideo;
            this.Y |= audioOrVideo;
            seen.add(Integer.valueOf(i2));
            indices.append(i2, length);
            if (A(i2) > A(this.M)) {
                this.N = length;
                this.M = i2;
            }
            this.Z = Arrays.copyOf(this.Z, newLength);
            output = queue;
        }
        if (i2 == 5) {
            if (this.L == null) {
                this.L = new hg2(output, this.s);
            }
            return this.L;
        }
        return output;
    }

    @Override // ar5
    public final void u(long j) {
        di diVar = this.p;
        if (diVar.H() || B()) {
            return;
        }
        boolean L = diVar.L();
        gf2 gf2Var = this.d;
        ArrayList arrayList = this.v;
        List list = this.w;
        if (L) {
            bt0 bt0Var = this.G;
            bt0Var.getClass();
            if (!(bt0Var instanceof if2) || m(arrayList.size() - 1)) {
                long j2 = this.g0;
                if (j2 == Long.MIN_VALUE || bt0Var.h < j2) {
                    if (!(gf2Var.o == null ? gf2Var.s.g(j, bt0Var, list) : false)) {
                        return;
                    }
                }
                diVar.q();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && gf2Var.c((if2) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (gf2Var.o != null || gf2Var.s.length() < 2) ? list.size() : gf2Var.s.k(j, list));
        boolean discardedForEndPosition = false;
        if (this.g0 != Long.MIN_VALUE) {
            while (min > 0 && ((if2) arrayList.get(min - 1)).h >= this.g0) {
                min--;
                discardedForEndPosition = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (discardedForEndPosition) {
            this.c0 = -9223372036854775807L;
            this.f0 = true;
        }
    }

    public final cm6 v(bm6[] bm6VarArr) {
        for (int i = 0; i < bm6VarArr.length; i++) {
            bm6 bm6Var = bm6VarArr[i];
            t02[] t02VarArr = new t02[bm6Var.a];
            for (int i2 = 0; i2 < bm6Var.a; i2++) {
                t02 t02Var = bm6Var.d[i2];
                int h = this.h.h(t02Var);
                s02 a = t02Var.a();
                a.W = h;
                t02VarArr[i2] = new t02(a);
            }
            bm6VarArr[i] = new bm6(bm6Var.b, t02VarArr);
        }
        return new cm6(bm6VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // ny2
    public final oy2 w(qy2 qy2Var, long j, long j2, IOException error, int errorCount) {
        bt0 chunk = (bt0) qy2Var;
        gf2 source = this.d;
        hf2 steering = source.h;
        boolean mediaChunk = chunk instanceof if2;
        if (mediaChunk && !((if2) chunk).f() && error instanceof dh2) {
            int responseCode = ((dh2) error).c;
            if (responseCode == 410 || responseCode == 404) {
                return di.l;
            }
        }
        long bytesLoaded = chunk.n.b;
        ly2 info = new ly2(chunk.a, chunk.b, j);
        info.d = chunk.n.c;
        info.e = chunk.n.d;
        info.f = j2;
        info.g = bytesLoaded;
        my2 event = new my2(info);
        et6.i0(chunk.h);
        et6.i0(chunk.l);
        i8 failure = new i8(error, errorCount, (byte) 7);
        jy2 options;
        if (chunk instanceof if2) {
            options = source.a(((if2) chunk).t);
        } else {
            long now = SystemClock.elapsedRealtime();
            int length = source.s.length();
            boolean steeringEnabled = steering != null && steering.k;
            options = new jy2(1, 0, length, source.d(now, steeringEnabled), steeringEnabled);
        }
        this.n.getClass();
        ky2 fallback = kf9.l(options, failure);
        boolean fallbackApplied = false;
        if (fallback != null) {
            byte type = fallback.a;
            if (steering == null || !steering.k) {
                steering = null;
            }
            long duration = fallback.b;
            if (type == 1) {
                if (steering != null) {
                    source.s.f();
                    fallbackApplied = steering.a(duration);
                } else if (chunk instanceof if2) {
                    Uri uri = ((if2) chunk).t;
                    kc1 bundle = (kc1) source.g.d.get(uri);
                    fallbackApplied = bundle != null && bundle.a(uri, duration, null);
                }
            } else if (type == 2) {
                int index = source.i.a(chunk.d);
                if (index != -1) {
                    index = source.s.t(index);
                    if (index != -1) {
                        fallbackApplied = source.s.o(index, duration);
                    }
                }
            } else {
                le6.f(rq5.o(type, "Invalid fallback selection type: "));
                return null;
            }
        }
        oy2 action;
        if (fallbackApplied) {
            if (mediaChunk && bytesLoaded == 0) {
                wy8.p(((if2) nv1.h(1, this.v)) == chunk);
                if (this.v.isEmpty()) {
                    this.c0 = this.b0;
                } else {
                    ((if2) is8.b(this.v)).V = true;
                }
            }
            action = di.n;
        } else {
            long retryDelay = kf9.n(failure);
            action = retryDelay != -9223372036854775807L ? new oy2(0, retryDelay) : di.p;
        }
        boolean retry = action.a();
        this.r.p(event, chunk.c, this.b, chunk.d, chunk.e, chunk.f, chunk.h, chunk.l, error, !retry);
        if (!retry) {
            this.G = null;
        }
        if (fallbackApplied) {
            if (!this.P) {
                yy2 position = new yy2();
                position.a = this.b0;
                s(new zy2(position));
                return action;
            }
            this.c.b(this);
        }
        return action;
    }

    public final void y(int i) {
        ArrayList arrayList;
        wy8.p(!this.p.L());
        while (true) {
            arrayList = this.v;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (m(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = z().l;
        if2 if2Var = (if2) arrayList.get(i);
        et6.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.H.length; i2++) {
            this.H[i2].h(if2Var.e(i2));
        }
        if (arrayList.isEmpty()) {
            this.c0 = Math.max(this.b0, if2Var.h);
        } else {
            ((if2) is8.b(arrayList)).V = true;
        }
        this.f0 = false;
        this.r.w(this.M, if2Var.h, j);
    }

    public final if2 z() {
        return (if2) w80.i(1, this.v);
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
    }
}
