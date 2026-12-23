package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Objects;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class if2 extends j83 {
    public static final AtomicInteger Y = new AtomicInteger();
    public final boolean E;
    public final boolean F;
    public final qg6 G;
    public final hc1 H;
    public final List I;
    public final bl1 J;
    public final li2 K;
    public final sr4 L;
    public final boolean M;
    public final boolean N;
    public n50 O;
    public jg2 P;
    public int Q;
    public boolean R;
    public volatile boolean S;
    public boolean T;
    public gb5 U;
    public boolean V;
    public long W;
    public boolean X;
    public final int r;
    public final int s;
    public final Uri t;
    public final boolean v;
    public final int w;
    public final s81 x;
    public final y81 y;
    public final n50 z;

    public if2(hc1 hc1Var, s81 s81Var, y81 y81Var, t02 t02Var, boolean z, s81 s81Var2, y81 y81Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, qg6 qg6Var, bl1 bl1Var, n50 n50Var, li2 li2Var, sr4 sr4Var, boolean z6, boolean z7, ey4 ey4Var, String str) {
        super(s81Var, y81Var, t02Var, i, obj, j, j2, j3, str);
        this.M = z;
        this.w = i2;
        this.W = z3 ? j2 - j : -9223372036854775807L;
        this.s = i3;
        this.y = y81Var2;
        this.x = s81Var2;
        this.R = y81Var2 != null;
        this.N = z2;
        this.t = uri;
        this.E = z5;
        this.G = qg6Var;
        this.F = z4;
        this.H = hc1Var;
        this.I = list;
        this.J = bl1Var;
        this.z = n50Var;
        this.K = li2Var;
        this.L = sr4Var;
        this.X = z6;
        this.v = z7;
        qj2 qj2Var = sj2.b;
        this.U = gb5.e;
        this.r = Y.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (qv7.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public final void c(s81 dataSource, y81 spec, boolean encrypted) {
        int loaded = this.Q;
        y81 request;
        boolean skipLoaded;
        if (encrypted) {
            skipLoaded = loaded != 0;
            request = spec;
        } else {
            request = spec.b(loaded);
            skipLoaded = false;
        }
        try {
            bc1 input = g(dataSource, request);
            if (skipLoaded) {
                input.e(this.Q, false);
            }
            try {
                try {
                    while (!this.S && ((xs1) this.O.b).read(input, n50.f) == 0) {
                    }
                } catch (EOFException error) {
                    if ((this.d.f & 16384) != 0) {
                        ((xs1) this.O.b).seek(0L, 0L);
                    } else {
                        long length = spec.f;
                        if (length != -1 && input.d >= spec.e + length) {
                            throw wr4.a(null, error);
                        }
                        throw error;
                    }
                }
            } finally {
                this.Q = (int) (input.d - spec.e);
            }
        } catch (Exception ignored) {
        } finally {
            q38.a(dataSource);
        }
    }

    public final int e(int i) {
        wy8.p(!this.X);
        gb5 gb5Var = this.U;
        if (i >= gb5Var.d) {
            return 0;
        }
        return ((Integer) gb5Var.get(i)).intValue();
    }

    public final boolean f() {
        return this.W != -9223372036854775807L;
    }

    public final bc1 g(s81 dataSource, y81 spec) throws IOException {
        long startTime = this.h;
        qg6 adjuster = this.G;
        long length = dataSource.open(spec);
        try {
            adjuster.h(startTime, this.E);
        } catch (InterruptedException error) {
            throw new InterruptedIOException();
        } catch (TimeoutException error) {
            throw new IOException(error);
        }
        bc1 input = new bc1(dataSource, spec.e, length);
        if (this.O == null) {
            sr4 scratch = this.L;
            input.f = 0;
            long timestamp = -9223372036854775807L;
            boolean headerAvailable = true;
            try {
                scratch.K(10);
                input.f(scratch.a, 0, 10, false);
            } catch (EOFException ignored) {
                headerAvailable = false;
            }
            if (headerAvailable && scratch.D() == 4801587) {
                scratch.O(3);
                int tagSize = scratch.z();
                int required = tagSize + 10;
                byte[] original = scratch.a;
                if (required > original.length) {
                    scratch.K(required);
                    System.arraycopy(original, 0, scratch.a, 0, 10);
                }
                input.f(scratch.a, 10, tagSize, false);
                tu3 metadata = this.K.c(tagSize, scratch.a);
                if (metadata != null) {
                    r05 timestampFrame = null;
                    for (su3 entry : metadata.a) {
                        if (r05.class.isAssignableFrom(entry.getClass())) {
                            r05 frame = (r05) r05.class.cast(entry);
                            if (frame.b.equals("com.apple.streaming.transportStreamTimestamp")) {
                                timestampFrame = frame;
                                break;
                            }
                        }
                    }
                    if (timestampFrame != null) {
                        System.arraycopy(timestampFrame.c, 0, scratch.a, 0, 8);
                        scratch.N(0);
                        scratch.M(8);
                        timestamp = scratch.u() & 8589934591L;
                    }
                }
            }
            input.f = 0;
            n50 extractor;
            n50 previous = this.z;
            if (previous != null) {
                qg6 previousAdjuster = (qg6) previous.d;
                xs1 original = (xs1) previous.b;
                xs1 underlying = original.getUnderlyingImplementation();
                wy8.p(!(underlying instanceof zn6 || underlying instanceof k32));
                boolean unwrapped = original.getUnderlyingImplementation() == original;
                Class<?> type = original.getClass();
                if (!unwrapped) {
                    le6.f(e19.a("Can't recreate wrapped extractors. Outer type: %s", type));
                    return null;
                }
                xs1 recreated;
                if (original instanceof r57) {
                    recreated = new r57(((t02) previous.c).d, previousAdjuster, (do9) previous.e, previous.a);
                } else if (original instanceof f7) {
                    recreated = new f7(0);
                } else if (original instanceof b3) {
                    recreated = new b3();
                } else if (original instanceof d3) {
                    recreated = new d3();
                } else if (original instanceof ww3) {
                    recreated = new ww3(0);
                } else {
                    le6.f("Unexpected extractor type for recreation: ".concat(original.getClass().getSimpleName()));
                    return null;
                }
                extractor = new n50(recreated, (t02) previous.c, previousAdjuster, (do9) previous.e, previous.a);
            } else {
                Uri uri = spec.a;
                Map responseHeaders = dataSource.getResponseHeaders();
                hc1 factory = this.H;
                factory.getClass();
                t02 format = this.d;
                int formatType = kn8.a(format.t);
                List contentTypes = (List) responseHeaders.get("Content-Type");
                int headerType = kn8.a(contentTypes == null || contentTypes.isEmpty() ? null : (String) contentTypes.get(0));
                int uriType = kn8.b(uri);
                ArrayList candidates = new ArrayList(7);
                hc1.c(formatType, candidates);
                hc1.c(headerType, candidates);
                hc1.c(uriType, candidates);
                for (int index = 0; index < 7; index++) {
                    hc1.c(hc1.d[index], candidates);
                }
                input.f = 0;
                xs1 fallback = null;
                extractor = null;
                for (int index = 0; index < candidates.size(); index++) {
                    int candidateType = ((Integer) candidates.get(index)).intValue();
                    xs1 candidate;
                    switch (candidateType) {
                        case 0:
                            candidate = new b3();
                            break;
                        case 1:
                            candidate = new d3();
                            break;
                        case 2:
                            candidate = new f7(0);
                            break;
                        case 7:
                            candidate = new ww3(0, 0L);
                            break;
                        case 8: {
                            List captions = this.I;
                            ua6 parser = ua6.B;
                            ua6 configuredParser = (do9) factory.c;
                            boolean parseSubtitles = factory.a;
                            byte mode = factory.b;
                            int flags;
                            if (parseSubtitles) {
                                parser = configuredParser;
                                flags = 4;
                            } else {
                                flags = 36;
                            }
                            flags |= k32.a(mode);
                            if (captions == null) {
                                qj2 unused = sj2.b;
                                captions = gb5.e;
                            }
                            candidate = new k32(parser, flags, adjuster, captions, null);
                            break;
                        }
                        case 11: {
                            List captions = this.I;
                            ua6 parser = ua6.B;
                            ua6 configuredParser = (do9) factory.c;
                            boolean parseSubtitles = factory.a;
                            int flags;
                            if (captions != null) {
                                flags = 48;
                            } else {
                                s02 caption = new s02();
                                caption.s = ev3.n("application/cea-608");
                                captions = Collections.singletonList(new t02(caption));
                                flags = 16;
                            }
                            String codecs = format.l;
                            if (!TextUtils.isEmpty(codecs)) {
                                if (ev3.b(codecs, "audio/mp4a-latm") == null) {
                                    flags |= 2;
                                }
                                if (ev3.b(codecs, "video/avc") == null) {
                                    flags |= 4;
                                }
                            }
                            if (parseSubtitles) {
                                parser = configuredParser;
                            }
                            candidate = new zn6(2, parseSubtitles ? 0 : 1, parser, adjuster, new i8(flags, captions));
                            break;
                        }
                        case 13:
                            candidate = new r57(format.d, adjuster, (do9) factory.c, factory.a);
                            break;
                        default:
                            candidate = null;
                            break;
                    }
                    candidate.getClass();
                    boolean recognized;
                    try {
                        recognized = candidate.sniff(input);
                    } catch (EOFException ignored) {
                        recognized = false;
                    } finally {
                        input.f = 0;
                    }
                    if (recognized) {
                        extractor = new n50(candidate, format, adjuster, (do9) factory.c, factory.a);
                        break;
                    }
                    if (fallback == null && (candidateType == formatType || candidateType == headerType
                            || candidateType == uriType || candidateType == 11)) {
                        fallback = candidate;
                    }
                }
                if (extractor == null) {
                    fallback.getClass();
                    extractor = new n50(fallback, format, adjuster, (do9) factory.c, factory.a);
                }
            }
            this.O = extractor;
            xs1 underlying = ((xs1) extractor.b).getUnderlyingImplementation();
            long offset = 0L;
            if (underlying instanceof f7 || underlying instanceof b3 || underlying instanceof d3 || underlying instanceof ww3) {
                offset = timestamp != -9223372036854775807L ? adjuster.b(timestamp) : startTime;
            }
            jg2 wrapper = this.P;
            if (wrapper.i0 != offset) {
                wrapper.i0 = offset;
                for (ig2 sampleQueue : wrapper.H) {
                    if (sampleQueue.I != offset) {
                        sampleQueue.I = offset;
                        sampleQueue.C = true;
                    }
                }
            }
            this.P.J.clear();
            ((xs1) this.O.b).init(this.P);
        }
        jg2 wrapper = this.P;
        bl1 previousDrm = wrapper.j0;
        bl1 drm = this.J;
        if (!Objects.equals(previousDrm, drm)) {
            wrapper.j0 = drm;
            for (int index = 0; index < wrapper.H.length; index++) {
                if (wrapper.a0[index]) {
                    ig2 sampleQueue = wrapper.H[index];
                    sampleQueue.L = drm;
                    sampleQueue.C = true;
                }
            }
        }
        return input;
    }

    @Override // qy2
    public final void j() {
        this.S = true;
    }

    @Override // qy2
    public final void load() {
        n50 n50Var;
        this.P.getClass();
        if (this.O == null && (n50Var = this.z) != null) {
            xs1 underlyingImplementation = ((xs1) n50Var.b).getUnderlyingImplementation();
            if ((underlyingImplementation instanceof zn6) || (underlyingImplementation instanceof k32)) {
                this.O = this.z;
                this.R = false;
            }
        }
        y81 y81Var = this.y;
        s81 s81Var = this.x;
        if (this.R) {
            s81Var.getClass();
            y81Var.getClass();
            c(s81Var, y81Var, this.N);
            this.Q = 0;
            this.R = false;
        }
        if (this.S) {
            return;
        }
        if (!this.F) {
            c(this.n, this.b, this.M);
        }
        this.T = !this.S;
    }
}
